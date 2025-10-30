/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.abstractarea;

/**
 *
 * @author skubjana
 */
public class Square extends GeometricFigure {

    @Override
    public double calculateArea() {
        
        return (super.getLength() * super.getLength());
    }
    
    
}
