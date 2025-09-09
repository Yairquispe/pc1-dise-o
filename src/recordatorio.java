/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yairq
 */
public class recordatorio implements mensaje {
    private String contenido;
    
    public recordatorio(String contenido) {
        this.contenido = contenido;
    }
    
    @Override
    public String getContenido() {
        return "[RECORDATORIO] " + contenido;
    }
    
    @Override
    public String getTipo() {
        return "Recordatorio";
    }
}