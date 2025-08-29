/**
 * Clase GymSystem - Sistema principal de gestión del gimnasio
 * Autor: [Tu nombre]
 * Fecha de creación: [Fecha actual]
 * Descripción: Clase controladora que maneja todas las operaciones del gimnasio
 * usando arreglos dinámicos para almacenar miembros, entrenadores y rutinas.
 * Proporciona funcionalidades para generar reportes y gestionar las relaciones
 * entre los diferentes componentes del sistema.
 */

import java.util.ArrayList;

public class GymSystem {
    // Arreglos dinámicos para almacenar la información
    private ArrayList<Member> members;      // Lista de miembros del gimnasio
    private ArrayList<Trainer> trainers;    // Lista de entrenadores del gimnasio
    private ArrayList<Routine> routines;    // Lista de rutinas disponibles

    /**
     * Constructor que inicializa el sistema del gimnasio
     */
    public GymSystem() {
        this.members = new ArrayList<>();
        this.trainers = new ArrayList<>();
        this.routines = new ArrayList<>();
    }

    // ========== MÉTODOS PARA GESTIÓN DE MIEMBROS ==========
    
    /**
     * Agrega un nuevo miembro al sistema
     * @param member Miembro a agregar
     * @return true si se agregó exitosamente, false si ya existe
     */
    public boolean addMember(Member member) {
        if (findMember(member.getId()) == null) {
            members.add(member);
            return true;
        }
        return false; // Miembro ya existe
    }

    /**
     * Remueve un miembro del sistema
     * @param memberId ID del miembro a remover
     * @return true si se removió exitosamente, false si no se encontró
     */
    public boolean removeMember(String memberId) {
        Member member = findMember(memberId);
        if (member != null) {
            // Remover al miembro de su entrenador asignado
            if (member.getAssignedTrainerId() != null) {
                Trainer trainer = findTrainer(member.getAssignedTrainerId());
                if (trainer != null) {
                    trainer.removeMember(memberId);
                }
            }
            // Remover al miembro de todas las rutinas
            for (Routine routine : routines) {
                routine.removePractitioner(memberId);
            }
            members.remove(member);
            return true;
        }
        return false;
    }

    /**
     * Busca un miembro por su ID
     * @param memberId ID del miembro a buscar
     * @return Miembro encontrado o null si no existe
     */
    public Member findMember(String memberId) {
        for (Member member : members) {
            if (member.getId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }

    /**
     * Obtiene todos los miembros del sistema
     * @return Lista de todos los miembros
     */
    public ArrayList<Member> getAllMembers() {
        return new ArrayList<>(members); // Retorna copia para evitar modificaciones externas
    }

    // ========== MÉTODOS PARA GESTIÓN DE ENTRENADORES ==========

    /**
     * Agrega un nuevo entrenador al sistema
     * @param trainer Entrenador a agregar
     * @return true si se agregó exitosamente, false si ya existe
     */
    public boolean addTrainer(Trainer trainer) {
        if (findTrainer(trainer.getId()) == null) {
            trainers.add(trainer);
            return true;
        }
        return false; // Entrenador ya existe
    }

    /**
     * Remueve un entrenador del sistema
     * @param trainerId ID del entrenador a remover
     * @return true si se removió exitosamente, false si no se encontró
     */
    public boolean removeTrainer(String trainerId) {
        Trainer trainer = findTrainer(trainerId);
        if (trainer != null) {
            // Desasignar el entrenador de todos sus miembros
            for (String memberId : trainer.getAssignedMemberIds()) {
                Member member = findMember(memberId);
                if (member != null) {
                    member.setAssignedTrainer(null);
                }
            }
            trainers.remove(trainer);
            return true;
        }
        return false;
    }

    /**
     * Busca un entrenador por su ID
     * @param trainerId ID del entrenador a buscar
     * @return Entrenador encontrado o null si no existe
     */
    public Trainer findTrainer(String trainerId) {
        for (Trainer trainer : trainers) {
            if (trainer.getId().equals(trainerId)) {
                return trainer;
            }
        }
        return null;
    }

    /**
     * Obtiene todos los entrenadores del sistema
     * @return Lista de todos los entrenadores
     */
    public ArrayList<Trainer> getAllTrainers() {
        return new ArrayList<>(trainers); // Retorna copia para evitar modificaciones externas
    }

    // ========== MÉTODOS PARA GESTIÓN DE RUTINAS ==========

    /**
     * Agrega una nueva rutina al sistema
     * @param routine Rutina a agregar
     * @return true si se agregó exitosamente, false si ya existe
     */
    public boolean addRoutine(Routine routine) {
        if (findRoutine(routine.getId()) == null) {
            routines.add(routine);
            return true;
        }
        return false; // Rutina ya existe
    }

    /**
     * Remueve una rutina del sistema
     * @param routineId ID de la rutina a remover
     * @return true si se removió exitosamente, false si no se encontró
     */
    public boolean removeRoutine(String routineId) {
        Routine routine = findRoutine(routineId);
        if (routine != null) {
            routines.remove(routine);
            return true;
        }
        return false;
    }

    /**
     * Busca una rutina por su ID
     * @param routineId ID de la rutina a buscar
     * @return Rutina encontrada o null si no existe
     */
    public Routine findRoutine(String routineId) {
        for (Routine routine : routines) {
            if (routine.getId().equals(routineId)) {
                return routine;
            }
        }
        return null;
    }

    /**
     * Obtiene todas las rutinas del sistema
     * @return Lista de todas las rutinas
     */
    public ArrayList<Routine> getAllRoutines() {
        return new ArrayList<>(routines); // Retorna copia para evitar modificaciones externas
    }

    // ========== MÉTODOS PARA ASIGNACIONES ==========

    /**
     * Asigna un entrenador a un miembro
     * @param trainerId ID del entrenador
     * @param memberId ID del miembro
     * @return true si la asignación fue exitosa, false en caso contrario
     */
    public boolean assignTrainerToMember(String trainerId, String memberId) {
        Trainer trainer = findTrainer(trainerId);
        Member member = findMember(memberId);
        
        if (trainer != null && member != null) {
            // Si el miembro ya tenía un entrenador, removerlo de la lista del entrenador anterior
            if (member.getAssignedTrainerId() != null) {
                Trainer oldTrainer = findTrainer(member.getAssignedTrainerId());
                if (oldTrainer != null) {
                    oldTrainer.removeMember(memberId);
                }
            }
            
            // Asignar el nuevo entrenador
            member.setAssignedTrainer(trainerId);
            trainer.assignMember(memberId);
            return true;
        }
        return false;
    }

    /**
     * Asigna una rutina a un miembro
     * @param routineId ID de la rutina
     * @param memberId ID del miembro
     * @return true si la asignación fue exitosa, false en caso contrario
     */
    public boolean assignRoutineToMember(String routineId, String memberId) {
        Routine routine = findRoutine(routineId);
        Member member = findMember(memberId);
        
        if (routine != null && member != null && routine.isActive()) {
            routine.addPractitioner(memberId);
            return true;
        }
        return false;
    }

    // ========== MÉTODOS PARA REPORTES ==========

    /**
     * Encuentra la rutina con mayor cantidad de practicantes
     * @return Rutina más popular o null si no hay rutinas
     */
    public Routine getMostPopularRoutine() {
        if (routines.isEmpty()) return null;
        
        Routine mostPopular = routines.get(0);
        for (Routine routine : routines) {
            if (routine.getTotalPractitioners() > mostPopular.getTotalPractitioners()) {
                mostPopular = routine;
            }
        }
        return mostPopular;
    }

    /**
     * Cuenta el número total de rutinas activas
     * @return Número de rutinas activas
     */
    public int getTotalActiveRoutines() {
        int count = 0;
        for (Routine routine : routines) {
            if (routine.isActive()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Encuentra el entrenador con más estudiantes asignados
     * @return Entrenador con más estudiantes o null si no hay entrenadores
     */
    public Trainer getTrainerWithMostStudents() {
        if (trainers.isEmpty()) return null;
        
        Trainer topTrainer = trainers.get(0);
        for (Trainer trainer : trainers) {
            if (trainer.getTotalAssignedMembers() > topTrainer.getTotalAssignedMembers()) {
                topTrainer = trainer;
            }
        }
        return topTrainer;
    }

    /**
     * Genera reporte de membresías
     * @return String con información de membresías
     */
    public String generateMembershipReport() {
        StringBuilder report = new StringBuilder();
        report.append("=== REPORTE DE MEMBRESÍAS ===\n");
        report.append("Total de miembros: ").append(members.size()).append("\n");
        
        int activeMembers = 0;
        for (Member member : members) {
            if (member.isActive()) activeMembers++;
        }
        
        report.append("Miembros activos: ").append(activeMembers).append("\n");
        report.append("Miembros inactivos: ").append(members.size() - activeMembers).append("\n\n");
        
        for (Member member : members) {
            report.append(member.toString()).append("\n");
        }
        
        return report.toString();
    }

    /**
     * Genera reporte de rutinas
     * @return String con información de rutinas
     */
    public String generateRoutineReport() {
        StringBuilder report = new StringBuilder();
        report.append("=== REPORTE DE RUTINAS ===\n");
        report.append("Total de rutinas: ").append(routines.size()).append("\n");
        report.append("Rutinas activas: ").append(getTotalActiveRoutines()).append("\n\n");
        
        Routine mostPopular = getMostPopularRoutine();
        if (mostPopular != null) {
            report.append("Rutina más popular: ").append(mostPopular.getName())
                  .append(" (").append(mostPopular.getTotalPractitioners())
                  .append(" practicantes)\n\n");
        }
        
        for (Routine routine : routines) {
            report.append(routine.toString()).append("\n");
        }
        
        return report.toString();
    }

    /**
     * Genera reporte de entrenadores
     * @return String con información de entrenadores
     */
    public String generateTrainerReport() {
        StringBuilder report = new StringBuilder();
        report.append("=== REPORTE DE ENTRENADORES ===\n");
        report.append("Total de entrenadores: ").append(trainers.size()).append("\n");
        
        Trainer topTrainer = getTrainerWithMostStudents();
        if (topTrainer != null) {
            report.append("Entrenador con más estudiantes: ").append(topTrainer.getName())
                  .append(" (").append(topTrainer.getTotalAssignedMembers())
                  .append(" estudiantes)\n\n");
        }
        
        for (Trainer trainer : trainers) {
            report.append(trainer.toString()).append("\n");
        }
        
        return report.toString();
    }
}