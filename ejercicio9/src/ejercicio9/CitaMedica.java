/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio9;

/**
 *
 * @author user
 */
public class CitaMedica {
    private String fecha; 
    private String hora; 
    private Paciente paciente; // unidireccional 
    private Profesional profesional; // unidireccional 
    public CitaMedica(String fecha, String hora, Paciente paciente, Profesional profesional) { 
        this.fecha = fecha; 
        this.hora = hora; 
        this.paciente = paciente; 
        this.profesional = profesional; 
    } 
    public String toString() { 
        return "Cita[" + fecha + " " + hora + ", paciente=" + paciente + ", profesional=" + profesional + "]"; 
    }
}
