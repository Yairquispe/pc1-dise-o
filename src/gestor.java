/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yairq
 */
public class gestor {
    private canal canal;
    
    public gestor(canal canal) {
        this.canal = canal;
    }
    
    public void setCanal(canal canal) {
        this.canal = canal;
    }
    
    public void enviarNotificacion(mensaje mensaje) {
        canal.enviar(mensaje);
    }
}
