/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aula1;

import java.util.Scanner;

/**
 *
 * @author daniel.wrtavares
 */
public class exemlo2 {
    public static void main(String[] args) {
        System.out.println("---Calculo da comissão");
        
        Scanner sc = new Scanner (System.in);
        
        float com = 0.05f;
        
        System.out.println("Digite o ID do vendedor: ");
        int id = sc.nextInt();
        
        System.out.println("Digite o codigo da peça: ");
        int codigoP = sc.nextInt();
        
        System.out.println("Quantidade vendida: ");
        int qt = sc.nextInt();
        
        System.out.println("qual o preço unit: ");
        float preco = sc.nextFloat();
        
        float total = qt * preco;
        
        float totalCom = total * com;
        
        System.out.println("ID; " + id);
        System.out.println("Total: " + total);
        System.out.println("Comissão: " + totalCom);
                
        
        
        
        
        
    }
    
}
