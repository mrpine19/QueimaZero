package com.queimazero.queimazeroAPI.services;

import com.queimazero.queimazeroAPI.models.Agricultor;
import com.queimazero.queimazeroAPI.models.dto.PontoQueimadaDTO;
import com.queimazero.queimazeroAPI.repositories.AgricultorRepository;
import org.apache.juli.logging.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class AlertaService {

    @Autowired
    private AgricultorRepository agricultorRepository;

    @Autowired
    private TelegramService telegramService;

    private final GeoUtils geoUtils = new GeoUtils();

    public void verificarQueimadasEEnviarAlertas(PontoQueimadaDTO pontoQueimada) {

        // --- ETAPA 1: CALCULAR A "CAIXA" (BOUNDING BOX) ---
        // Definimos o raio de busca em quilômetros.
        double raioEmKm = 10.0;

        // Aproximações: 1 grau de latitude, aproximadamente 111.32 km.
        // 1 grau de longitude, aproximadamente 111.32 km * cos(latitude).
        BigDecimal latitudeQueimada = pontoQueimada.getLatitudeQueimada();
        BigDecimal longitudeQueimada = pontoQueimada.getLongitudeQueimada();

        double latOffset = raioEmKm / 111.32;
        double lonOffset = raioEmKm / (111.32 * Math.cos(GeoUtils.converteRadiano(latitudeQueimada))); // Usando o conversor de radianos do GeoUtils

        BigDecimal latMin = latitudeQueimada.subtract(BigDecimal.valueOf(latOffset));
        BigDecimal latMax = latitudeQueimada.add(BigDecimal.valueOf(latOffset));
        BigDecimal lonMin = longitudeQueimada.subtract(BigDecimal.valueOf(lonOffset));
        BigDecimal lonMax = longitudeQueimada.add(BigDecimal.valueOf(lonOffset));

        // --- ETAPA 2: PRIMEIRO FILTRO (BUSCAR NO BANCO OS AGRICULTORES NO QUADRADO) ---
        List<Agricultor> agricultoresDentroDoQuadrado = agricultorRepository
                .findByEnderecoAgricultor_LatitudeAgricultorBetweenAndEnderecoAgricultor_LongitudeAgricultorBetween(latMin, latMax, lonMin, lonMax);

        // Se não encontrar ninguém, não há mais nada a fazer.
        if (agricultoresDentroDoQuadrado.isEmpty()) {
            System.out.println("Nenhum agricultor encontrado na área de busca inicial para a queimada no município de " + pontoQueimada.getMunicipio());
            return;
        }

        // --- ETAPA 3: SEGUNDO FILTRO (VERIFICAR QUEM REALMENTE ESTÁ NO CÍRCULO) ---
        List<Agricultor> agricultoresProximos = new ArrayList<>();
        for (Agricultor agricultor : agricultoresDentroDoQuadrado) {

            double distancia = geoUtils.calcularDistanciaQueimada(
                    latitudeQueimada,
                    longitudeQueimada,
                    agricultor.getEnderecoAgricultor().getLatitudeAgricultor(),
                    agricultor.getEnderecoAgricultor().getLongitudeAgricultor()
            );

            // Se a distância precisa for menor ou igual ao nosso raio, adicionamos à lista final.
            if (distancia <= raioEmKm) {
                agricultoresProximos.add(agricultor);

                // --- ETAPA 4: ENVIAR O ALERTA PERSONALIZADO ---
                enviarAlertaParaAgricultor(agricultor, pontoQueimada, distancia);
            }
        }

        System.out.println("Alertas enviados para " + agricultoresProximos.size() + " agricultores.");
    }

    private void enviarAlertaParaAgricultor(Agricultor agricultor, PontoQueimadaDTO queimada, double distancia) {
        // Arredondando a distância para 1 casa decimal para a mensagem
        BigDecimal distanciaFormatada = BigDecimal.valueOf(distancia).setScale(1, RoundingMode.HALF_UP);

        String mensagem = String.format(
                "🚨 ALERTA QUEIMAZERO - %s/%s 🚨\n"
                        + "\n"
                        + "Atenção sr(a) %s\n"
                        + "\n"
                        + "⚠️ Foco de queimada detectado a aproximadamente %.1f km da sua localização!\n"
                        + "Município: %s\n"
                        + "Data/Hora do Foco: %s\n"
                        + "\n"
                        + "🔴 AÇÕES IMEDIATAS RECOMENDADAS:\n"
                        + "1️⃣ Isolamento: Verifique e reforce os aceiros (faixas sem vegetação) ao redor da sua propriedade.\n"
                        + "2️⃣ Proteção Pessoal: Tenha máscaras ou panos úmidos prontos para o caso da fumaça se aproximar.\n"
                        + "3️⃣ Emergências: Ligue para Bombeiros (193) ou Defesa Civil (199) se o fogo se aproximar.\n"
                        + "\n"
                        + "Fonte: INPE/QueimaZero",
                queimada.getMunicipio(),
                agricultor.getEnderecoAgricultor().getMunicipio().getUfMunicipio(),
                agricultor.getNomeAgricultor(),
                distanciaFormatada,
                queimada.getMunicipio(),
                queimada.getDataQueimada().format(DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm"))
        );

        // Envia a mensagem para o ID do Telegram do agricultor
        telegramService.enviarMensagem("5695097685", mensagem);

        System.out.println("--- ENVIANDO MENSAGEM PARA: " + agricultor.getNomeAgricultor() + " ---");
        System.out.println(mensagem);
        System.out.println("-------------------------------------------------");
    }
}