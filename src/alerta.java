/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yairq
 */
public class alerta implements mensaje{
        private String contenido;
    
    public alerta(String contenido) {
        this.contenido = contenido;
    }
    
    @Override
    public String getContenido() {
        return "[ALERTA URGENTE] " + contenido;
    }
    
    @Override
    public String getTipo() {
        return "Alerta";
    }
}

