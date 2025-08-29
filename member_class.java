/**
 * Clase Member - Representa un miembro del gimnasio
 * Autor: [Tu nombre]
 * Fecha de creación: [Fecha actual]
 * Descripción: Maneja la información personal y de membresía de cada miembro
 * del gimnasio, incluyendo su relación con entrenadores.
 */

import java.util.Date;

public class Member {
    // Atributos privados
    private String id;              // Identificador único del miembro
    private String name;            // Nombre completo del miembro
    private String email;           // Correo electrónico del miembro
    private String phone;           // Número telefónico del miembro
    private String membershipType;  // Tipo de membresía (mensual, anual, etc.)
    private Date registrationDate;  // Fecha de registro en el gimnasio
    private boolean active;         // Estado activo/inactivo del miembro
    private String assignedTrainerId; // ID del entrenador asignado

    /**
     * Constructor para crear un nuevo miembro
     * @param id Identificador único del miembro
     * @param name Nombre completo del miembro
     * @param email Correo electrónico del miembro
     * @param phone Número telefónico del miembro
     * @param membershipType Tipo de membresía
     */
    public Member(String id, String name, String email, String phone, String membershipType) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.membershipType = membershipType;
        this.registrationDate = new Date(); // Fecha actual
        this.active = true; // Por defecto activo
        this.assignedTrainerId = null; // Sin entrenador inicialmente
    }

    // Métodos getter
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getMembershipType() { return membershipType; }
    public Date getRegistrationDate() { return registrationDate; }
    public boolean isActive() { return active; }
    public String getAssignedTrainerId() { return assignedTrainerId; }

    /**
     * Asigna un entrenador al miembro
     * @param trainerId ID del entrenador a asignar
     */
    public void setAssignedTrainer(String trainerId) {
        this.assignedTrainerId = trainerId;
    }

    /**
     * Cambia el estado activo/inactivo del miembro
     * @param active Nuevo estado del miembro
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Representación en cadena del miembro
     * @return Información formateada del miembro
     */
    @Override
    public String toString() {
        return String.format("Member{ID='%s', Name='%s', Email='%s', Phone='%s', " +
                           "Membership='%s', Active=%s, Trainer ID='%s'}", 
                           id, name, email, phone, membershipType, 
                           active ? "Sí" : "No", 
                           assignedTrainerId != null ? assignedTrainerId : "Sin asignar");
    }
}