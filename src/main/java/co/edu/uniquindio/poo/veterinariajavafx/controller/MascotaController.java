package co.edu.uniquindio.poo.veterinariajavafx.controller;

import co.edu.uniquindio.poo.veterinariajavafx.model.*;

import java.util.LinkedList;

public class MascotaController {

    private Veterinaria veterinaria;

    public MascotaController(Veterinaria veterinaria) {
        this.veterinaria = veterinaria;
    }

    public boolean agregarMascota(Mascota mascota) {
        return veterinaria.agregarMascota(mascota);
    }

    public boolean eliminarMascota(String id) {
        return veterinaria.eliminarMascota(id);
    }

    public boolean actualizarMascota(String id, Mascota nuevaMascota) {
        return veterinaria.actualizarMascota(id, nuevaMascota);
    }

    public LinkedList<Mascota> obtenerMascotas() {
        return veterinaria.getMascotas();
    }

    public void mostrarMascotasPorTipo() {
        for (Mascota m : veterinaria.getMascotas()) {
            if (m instanceof Perro) System.out.println("Perro: " + m.getNombre());
            else if (m instanceof Gato) System.out.println("Gato: " + m.getNombre());
            else if (m instanceof Ave) System.out.println("Ave: " + m.getNombre());
            else if (m instanceof Reptil) System.out.println("Reptil: " + m.getNombre());
        }
    }
}