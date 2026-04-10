/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculatordemo;

/**
 *
 * @author Student
 */
import javax.swing.JOptionPane;
public class CalculatorDemo {
       //variable Declaration
    public static void main(String[] args) {
        String Firstnumber;
        String Secondnumber;
        double sum,diff, mult;
        
        
        Firstnumber = JOptionPane.showInputDialog(
                null,
                "Enter Firstnumber:",
                "input num1",
                JOptionPane.INFORMATION_MESSAGE
        );
             double num1 = Double.parseDouble(Firstnumber);
        Secondnumber = JOptionPane.showInputDialog(
                null,
                "Enter Secondnumber:",
                "input num2",
                JOptionPane.INFORMATION_MESSAGE
        );
             double num2 = Double.parseDouble(Secondnumber);
                sum = num1 + num2;
        
        JOptionPane.showMessageDialog(null,"The sum of the two numbers is: "+ sum);
                diff = num1 - num2;
        JOptionPane.showMessageDialog(null,"The difference of the two numbers is: "+ diff);
                mult = num1*num2;
        JOptionPane.showMessageDialog(null,"The mulitiplication of the two numbers is: "+ mult);
        JOptionPane.showMessageDialog(null,"Done with the calculations!!!!");
    }
}
