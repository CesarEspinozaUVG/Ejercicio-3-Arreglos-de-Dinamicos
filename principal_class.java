/**
 * Clase Principal - Interfaz de usuario para el sistema de gimnasio
 * Autor: [Tu nombre]
 * Fecha de creación: [Fecha actual]
 * Descripción: Clase principal que maneja toda la interacción con el usuario
 * a través de menús de consola. Permite registrar miembros, entrenadores,
 * rutinas y generar reportes del sistema.
 */

import java.util.Scanner;
import java.util.ArrayList;

public class Principal {
    private GymSystem gym;      // Instancia del sistema de gimnasio
    private Scanner scanner;    // Scanner para entrada del usuario

    /**
     * Constructor que inicializa el sistema y el scanner
     */
    public Principal() {
        this.gym = new GymSystem();
        this.scanner = new Scanner(System.in);
        initializeTestData(); // Agregar datos de prueba
    }

    /**
     * Método main que inicia la aplicación
     * @param args Argumentos de línea de comandos
     */
    public static void main(String[] args) {
        Principal app = new Principal();
        app.showMainMenu();
    }

    /**
     * Inicializa datos de prueba para demostrar el funcionamiento
     */
    private void initializeTestData() {
        // Agregar entrenadores de prueba
        gym.addTrainer(new Trainer("T001", "Carlos Mendoza", "carlos@gym.com", "555-0001", "Musculación"));
        gym.addTrainer(new Trainer("T002", "Maria Rodriguez", "maria@gym.com", "555-0002", "Cardio"));
        gym.addTrainer(new Trainer("T003", "Juan Pérez", "juan@gym.com", "555-0003", "Funcional"));

        // Agregar rutinas de prueba
        Routine routine1 = new Routine("R001", "Fuerza Superior", "Rutina para desarrollar músculos del tren superior", "Intermedio", 60);
        routine1.addExercise("Press de banca");
        routine1.addExercise("Dominadas");
        routine1.addExercise("Press militar");
        gym.addRoutine(routine1);

        Routine routine2 = new Routine("R002", "Cardio Intensivo", "Rutina cardiovascular de alta intensidad", "Avanzado", 45);
        routine2.addExercise("Burpees");
        routine2.addExercise("Mountain climbers");
        routine2.addExercise("Jumping jacks");
        gym.addRoutine(routine2);

        Routine routine3 = new Routine("R003", "Principiantes", "Rutina básica para nuevos miembros", "Principiante", 30);
        routine3.addExercise("Sentadillas");
        routine3.addExercise("Flexiones");
        routine3.addExercise("Caminata en cinta");
        gym.addRoutine(routine3);

        // Agregar miembros de prueba
        gym.addMember(new Member("M001", "Ana García", "ana@email.com", "555-1001", "Mensual"));
        gym.addMember(new Member("M002", "Pedro López", "pedro@email.com", "555-1002", "Anual"));
        gym.addMember(new Member("M003", "Sofia Martínez", "sofia@email.com", "555-1003", "Trimestral"));

        // Realizar asignaciones de prueba
        gym.assignTrainerToMember("T001", "M001");
        gym.assignTrainerToMember("T001", "M002");
        gym.assignTrainerToMember("T002", "M003");
        
        gym.assignRoutineToMember("R001", "M001");
        gym.assignRoutineToMember("R001", "M002");
        gym.assignRoutineToMember("R002", "M003");
        gym.assignRoutineToMember("R003", "M001");
    }

    /**
     * Muestra el menú principal del sistema
     */
    private void showMainMenu() {
        int option = 0;
        
        do {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("    SISTEMA DE GESTIÓN DE GIMNASIO");
            System.out.println("=".repeat(50));
            System.out.println("1. Gestión de Miembros");
            System.out.println("2. Gestión de Entrenadores");
            System.out.println("3. Gestión de Rutinas");
            System.out.println("4. Asignaciones");
            System.out.println("5. Reportes");
            System.out.println("0. Salir");
            System.out.println("=".repeat(50));
            System.out.print("Seleccione una opción: ");
            
            try {
                option = Integer.parseInt(scanner.nextLine());
                
                switch (option) {
                    case 1:
                        showMemberMenu();
                        break;
                    case 2:
                        showTrainerMenu();