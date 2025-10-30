/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.abstractarea;
import java.util.*;
/**
 *
 * @author skubjana
 */
public class AbstractArea {

    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        
        Square sq = new Square();
        Rectangle rc = new Rectangle();
        
        System.out.print("What is the Square length? > ");
        sq.setLength(scan.nextDouble());
        
        System.out.print("What is the length of the Rectangle? > ");
        rc.setLength(scan.nextDouble());
        
        System.out.print("What is the width of the Rectangle? > ");
        rc.setWidth(scan.nextDouble());
        
        System.out.println("Rectangle Area = " + rc.calculateArea());
   
        System.out.println("Square Area = " + sq.calculateArea());
        
    }
}
