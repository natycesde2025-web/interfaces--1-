package com.example;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Creamos un ArrayList que guarda objetos de tipo EspacioCultural.
        // Ojo: aunque las instancias son de clases distintas (JardinBotanico, etc.),
        // todas "caben" aquí porque las 3 implementan la interfaz EspacioCultural.
        ArrayList<EspacioCultural> lugares = new ArrayList<>();

        // Agregamos una instancia de cada lugar
        lugares.add(new JardinBotanico());
        lugares.add(new MuseoDeAntioquia());
        lugares.add(new ParqueExplora());

        // Recorremos la lista con for-each y mostramos la info de cada lugar
        for (EspacioCultural lugar : lugares) {
            lugar.mostrarHorario();
            System.out.println("Requisito: " + lugar.obtenerRequisitoEntrada());
            lugar.realizarActividadPrincipal();
        }
    }
}
