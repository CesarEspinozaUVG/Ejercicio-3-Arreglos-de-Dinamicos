/**
 * Clase Trainer - Representa un entrenador del gimnasio
 * Autor: [Tu nombre]
 * Fecha de creación: [Fecha actual]
 * Descripción: Maneja la información de los entrenadores y mantiene
 * un registro de los miembros asignados a cada entrenador.
 */

import java.util.ArrayList;

public class Trainer {
    // Atributos privados
    private String id;                      // Identificador único del entrenador
    private String name;                    // Nombre completo del entrenador
    private String email;                   // Correo electrónico del entrenador
    private String phone;                   // Número telefónico del entrenador
    private String specialization;          // Especialización del entrenador
    private ArrayList<String> assignedMemberIds; // Lista de IDs de miembros asignados

    /**
     * Constructor para crear un nuevo entrenador
     * @param id Identificador único del entrenador
     * @param name Nombre completo del entrenador
     * @param email Correo electrónico del entrenador
     * @param phone Número telefónico del entrenador
     * @param specialization Especialización del entrenador
     */
    public Trainer(String id, String name, String email, String phone, String specialization) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.specialization = specialization;
        this.assignedMemberIds = new ArrayList<>(); // Inicializar lista vacía
    }

    // Métodos getter
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getSpecialization() { return specialization; }
    public ArrayList<String> getAssignedMemberIds() { return assignedMemberIds; }

    /**
     * Asigna un miembro al entrenador
     * @param memberId ID del miembro a asignar
     */
    public void assignMember(String memberId) {
        if (!assignedMemberIds.contains(memberId)) {
            assignedMemberIds.add(memberId);
        }
    }

    /**
     * Remueve un miembro del entrenador
     * @param memberId ID del miembro a remover
     */
    public void removeMember(String memberId) {
        assignedMemberIds.remove(memberId);
    }

    /**
     * Obtiene el número total de miembros asignados
     * @return Cantidad de miembros asignados al entrenador
     */
    public int getTotalAssignedMembers() {
        return assignedMemberIds.size();
    }

    /**
     * Representación en cadena del entrenador
     * @return Información formateada del entrenador
     */
    @Override
    public String toString() {
        return String.format("Trainer{ID='%s', Name='%s', Email='%s', Phone='%s', " +
                           "Specialization='%s', Assigned Members=%d}", 
                           id, name, email, phone, specialization, 
                           getTotalAssignedMembers());
    }
}