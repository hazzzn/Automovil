public class TestAutomovil {
    public static void main(String[] args) {
        // 1. Mostrar la constante sin crear ningún objeto
        System.out.println("Año del primer automóvil de la historia: " + Automovil.ANIO_PRIMER_AUTOMOVIL);

        // 2. Crear un automóvil válido y mostrar su información
        Automovil coche = new Automovil("Toyota", "Corolla", 2022);
        coche.mostrarInformacion();

        // 3. Probar un año de 1850 y comprobar que se rechaza
        try {
            coche.setAnio(1850);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado al cambiar el año: " + e.getMessage());
        }

        // 4. Comprobar que el coche conserva su año válido original
        System.out.println("Estado final -> " + coche);
    }
}
