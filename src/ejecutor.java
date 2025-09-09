/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author yairq
 */
public class ejecutor {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        mensaje alerta = new alerta("Sistema caerá por mantenimiento");
        mensaje recordatorio = new recordatorio("Su cita es mañana a las 10:00 AM");
        mensaje promocion = new promo("Oferta especial", 20.0);
        
        // Crear canales
        canal email = new email();
        canal sms = new sms();
        canal push = new push();
        
        // Gestor de notificaciones
        gestor gestor = new gestor(email);
        
        // Envío de notificaciones
        gestor.enviarNotificacion(alerta);
        gestor.setCanal(sms);
        gestor.enviarNotificacion(recordatorio);
        gestor.setCanal(push);
        gestor.enviarNotificacion(promocion);
        
        // Ejemplo de nuevo canal (WhatsApp) - EXTENSIBILIDAD
        canal whatsapp = new whatsap();
        gestor.setCanal(whatsapp);
        gestor.enviarNotificacion(alerta);
    }
}    
    
