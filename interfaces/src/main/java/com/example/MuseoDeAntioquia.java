package com.example;

public class MuseoDeAntioquia implements EspacioCultural {

    @Override
    public void mostrarHorario() {
        System.out.println("Lugar: Museo de Antioquia");
        System.out.println("Horario: 10:00 AM - 5:30 PM");
    }

    @Override
    public String obtenerRequisitoEntrada() {
        return "Boleta pagada (descuento con carné estudiantil)";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Admirando las esculturas de Botero...");
        System.out.println("-------------------------");
    }
}
