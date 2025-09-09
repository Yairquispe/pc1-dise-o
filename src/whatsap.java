/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yairq
 */
public class whatsap implements canal {
    @Override
    public void enviar(mensaje mensaje) {
        System.out.println("Enviando por WhatsApp: " + mensaje.getContenido());
    }
}
