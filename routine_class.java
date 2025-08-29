/**
 * Clase Routine - Representa una rutina de ejercicios del gimnasio
 * Autor: [Tu nombre]
 * Fecha de creación: [Fecha actual]
 * Descripción: Maneja la información de las rutinas de ejercicio,
 * incluyendo los ejercicios que la componen y los miembros que la practican.
 */

import java.util.ArrayList;

public class Routine {
    // Atributos privados
    private String id;                      // Identificador único de la rutina
    private String name;                    // Nombre de la rutina
    private String description;             // Descripción detallada de la rutina
    private String difficulty;              // Nivel de dificultad (principiante, intermedio, avanzado)
    private int estimatedDuration;          // Duración estimada en minutos
    private ArrayList<String> exercises;    // Lista de ejercicios de la rutina
    private ArrayList<String> practitionerIds; // Lista de IDs de miembros que practican la rutina
    private boolean active;                 // Estado activo/inactivo de la rutina

    /**
     * Constructor para crear una nueva rutina
     * @param id Identificador único de la rutina
     * @param name Nombre de la rutina
     * @param description Descripción de la rutina
     * @param difficulty Nivel de dificultad
     * @param duration Duración estimada en minutos
     */
    public Routine(String id, String name, String description, String difficulty, int duration) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
        this.estimatedDuration = duration;
        this.exercises = new ArrayList<>(); // Inicializar lista vacía
        this.practitionerIds = new ArrayList<>(); // Inicializar lista vacía
        this.active = true; // Por defecto activa
    }

    // Métodos getter
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getDifficulty() { return difficulty; }
    public int getEstimatedDuration() { return estimatedDuration; }
    public ArrayList<String> getExercises() { return exercises; }
    public ArrayList<String> getPractitionerIds() { return practitionerIds; }
    public boolean isActive() { return active; }

    /**
     * Agrega un ejercicio a la rutina
     * @param exercise Nombre del ejercicio a agregar
     */
    public void addExercise(String exercise) {
        if (!exercises.contains(exercise)) {
            exercises.add(exercise);
        }
    }

    /**
     * Remueve un ejercicio de la rutina
     * @param exercise Nombre del ejercicio a remover
     */
    public void removeExercise(String exercise) {
        exercises.remove(exercise);
    }

    /**
     * Agrega un practicante a la rutina
     * @param memberId ID del miembro que practicará la rutina
     */
    public void addPractitioner(String memberId) {
        if (!practitionerIds.contains(memberId)) {
            practitionerIds.add(memberId);
        }
    }

    /**
     * Remueve un practicante de la rutina
     * @param memberId ID del miembro a remover
     */
    public void removePractitioner(String memberId) {
        practitionerIds.remove(memberId);
    }

    /**
     * Obtiene el número total de practicantes
     * @return Cantidad de miembros que practican la rutina
     */
    public int getTotalPractitioners() {
        return practitionerIds.size();
    }

    /**
     * Cambia el estado activo/inactivo de la rutina
     * @param active Nuevo estado de la rutina
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Representación en cadena de la rutina
     * @return Información formateada de la rutina
     */
    @Override
    public String toString() {
        return String.format("Routine{ID='%s', Name='%s', Description='%s', " +
                           "Difficulty='%s', Duration=%d min, Exercises=%d, " +
                           "Practitioners=%d, Active=%s}", 
                           id, name, description, difficulty, estimatedDuration,
                           exercises.size(), getTotalPractitioners(), 
                           active ? "Sí" : "No");
    }
}