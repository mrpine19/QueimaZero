package com.queimazero.queimazeroAPI.services;

import java.math.BigDecimal;

/**
* Esta é a implementação do Algoritmo de Distância de Haversina entre dois lugares
* R = raio da Terra (raio médio = 6.371 km)
Δlat = lat2− lat1
 Δlong = long2− long1
 a = sin²(Δlat/2) + cos(lat1).cos(lat2).sin²(Δlong/2)
c = 2.atan2(√a, √(1−a))
d = R.c
*
 */

public class GeoUtils {

    private static final int R = 6371;

    public double calcularDistanciaQueimada(BigDecimal latitude1, BigDecimal longitude1, BigDecimal latitude2, BigDecimal longitude2) {
        double lat1Radiano = converteRadiano(latitude1);
        double lon1Radiano = converteRadiano(longitude1);
        double lat2Radiano = converteRadiano(latitude2);
        double lon2Radiano = converteRadiano(longitude2);

        double disanciaLatitude = lat2Radiano - lat1Radiano;
        double disanciaLongitude = lon2Radiano - lon1Radiano;

        double a = Math.pow(Math.sin(disanciaLatitude / 2), 2) +
                Math.cos(lat1Radiano) * Math.cos(lat2Radiano) *
                        Math.pow(Math.sin(disanciaLongitude / 2), 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return R * c;
    }

    public static double converteRadiano(BigDecimal valor) {
        return valor.doubleValue() * Math.PI / 180;
    }
}