package com.example.prestamokitslimpieza.repository;

import com.example.prestamokitslimpieza.model.PrestamoKitLimpieza;

import java.util.ArrayList;
import java.util.List;

public class PrestamoKitLimpiezaRepository {

    private final List<PrestamoKitLimpieza> registros = new ArrayList<>();

    public List<PrestamoKitLimpieza> obtenerTodos() {
        return registros;
    }

    public void guardar(PrestamoKitLimpieza registro) {
        registros.add(registro);
    }

    public PrestamoKitLimpieza buscarPorNombreSolicitante(String nombreSolicitante) {
        for (int i = 0; i < registros.size(); i++) {
            PrestamoKitLimpieza actual = registros.get(i);
            if (actual.getNombreSolicitante().equalsIgnoreCase(nombreSolicitante)) {
                return actual;
            }
        }
        return null;
    }

    public boolean eliminarPorNombreSolicitante(String nombreSolicitante) {
        for (int i = 0; i < registros.size(); i++) {
            PrestamoKitLimpieza actual = registros.get(i);
            if (actual.getNombreSolicitante().equalsIgnoreCase(nombreSolicitante)) {
                registros.remove(i);
                return true;
            }
        }
        return false;
    }
}
