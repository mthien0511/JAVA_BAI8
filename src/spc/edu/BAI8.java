/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spc.edu;
import java.util.Scanner;
/**
 *
 * @author Administrator
 */
public class BAI8 {
    public static void main(String[] args) {
        
        try ( 
                Scanner scanner = new Scanner(System.in)) {
           
            System.out.print("Nhap ban kinh cua hinh tron: ");
            double banKinh = scanner.nextDouble();
            
          
            double dienTich = Math.PI * banKinh * banKinh;
            double chuVi = 2 * Math.PI * banKinh;
            
           
            System.out.println("Dien tich hinh tron la: " + dienTich);
            System.out.println("Chu vi hinh tron la: " + chuVi);
        }
    }
}
