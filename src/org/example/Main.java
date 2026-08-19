package org.example;

public class Main {
    public static void main(String[] args) {

        SistemaBiblioteca sistema = new SistemaBiblioteca();

        // ===== HashMap — catálogo =====
        System.out.println("=== REGISTRO DE MATERIALES ===");

        Libro libro1 = new Libro("BK-001", "Clean Code", 2008, true, "Robert Martin", "978-0132350884");
        Libro libro2 = new Libro("BK-002", "Effective Java", 2018, false, "Joshua Bloch", "978-0134685991");
        Revista revista1 = new Revista("RV-001", "National Geographic", 2024, true, 305, "Ciencia");
        Revista revista2 = new Revista("RV-002", "Wired", 2024, true, 128, "Tecnología");

        sistema.registrarMaterial(libro1);
        sistema.registrarMaterial(libro2);
        sistema.registrarMaterial(revista1);
        sistema.registrarMaterial(revista2);

        System.out.println("\n=== CATÁLOGO COMPLETO ===");
        sistema.mostrarCatalogo();

        System.out.println("\n=== BÚSQUEDA POR CÓDIGO ===");
        Material encontrado = sistema.buscarMaterial("BK-001");
        System.out.println("Buscando BK-001: " + (encontrado != null ? encontrado.getTitulo() : "no encontrado"));

        Material noExiste = sistema.buscarMaterial("XX-999");
        System.out.println("Buscando XX-999: " + (noExiste != null ? noExiste.getTitulo() : "no encontrado (correcto, no explotó)"));

        // ===== ArrayList — lista de espera =====
        System.out.println("\n=== LISTA DE ESPERA para BK-002 (prestado) ===");
        sistema.agregarEspera("BK-002", "Maria");
        sistema.agregarEspera("BK-002", "Carlos");
        sistema.agregarEspera("BK-002", "Diana");

        System.out.println("Siguiente en espera: " + sistema.siguienteEnEspera("BK-002")); // debe ser Ana
        System.out.println("Siguiente en espera: " + sistema.siguienteEnEspera("BK-002")); // debe ser Carlos

        // ===== HashSet — membresías =====
        System.out.println("\n=== REGISTRO DE MIEMBROS ===");
        System.out.println("Registrar Ana: " + sistema.registrarMiembro("Maria"));       // true
        System.out.println("Registrar Carlos: " + sistema.registrarMiembro("Carlos")); // true
        System.out.println("Registrar Diana: " + sistema.registrarMiembro("Diana"));   // true
        System.out.println("Registrar Ana otra vez: " + sistema.registrarMiembro("Maria")); // false (ya existía)

        System.out.println("\n=== VERIFICACIÓN DE MEMBRESÍA ===");
        System.out.println("¿Ana tiene membresía?: " + sistema.tieneMembresia("Maria"));       // true
        System.out.println("¿Pedro tiene membresía?: " + sistema.tieneMembresia("Pedro"));   // false
    }
}