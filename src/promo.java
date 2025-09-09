/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yairq
 */

public class promo implements mensaje {
    private String contenido;
    private double descuento;
    
    public promo(String contenido, double descuento) {
        this.contenido = contenido;
        this.descuento = descuento;
    }
    
    @Override
    public String getContenido() {
        return "[PROMOCIÓN - " + descuento + "% DESCUENTO] " + contenido;
    }
    
    @Override
    public String getTipo() {
        return "Promoción";
    }
}