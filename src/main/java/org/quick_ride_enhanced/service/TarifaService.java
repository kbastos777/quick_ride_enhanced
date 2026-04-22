package org.quick_ride_enhanced.service;

import org.springframework.stereotype.Service;

@Service
public class TarifaService {

    private static final float TARIFA_BASE = 500;
    private static final float COSTO_POR_KM = 250;

    public float calcularTarifa(float distanciaKm){
        return TARIFA_BASE + (distanciaKm * COSTO_POR_KM);
    }
}

