package com.example;

// Una interfaz es como un "contrato":
// cualquier clase que la implemente DEBE tener estos 3 métodos.
public interface EspacioCultural {

    // Imprime a qué hora abre y cierra el lugar
    void mostrarHorario();

    // Devuelve lo que necesitas para entrar (ej: "Entrada libre")
    String obtenerRequisitoEntrada();

    // Imprime qué actividad principal se hace en ese lugar
    void realizarActividadPrincipal();
}
