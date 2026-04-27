package com.mycompany.ice.task4;

import javax.swing.JOptionPane;

public class ICETASK4 {

    public static void main(String[] args) {
        // First num
        String num1 = JOptionPane.showInputDialog("Enter first num: ");
        String num2 = JOptionPane.showInputDialog("Enter second num: ");

        // convert strings to doubles
        double number1 = Double.parseDouble(num1);
        double number2 = Double.parseDouble(num2);

        //calculate the sum of the numbeers
        double sum = number1 + number2;
        
        //Display
        JOptionPane.showMessageDialog(null, "First Num: " + number1 + "\nSecond Num: " + number2 + "\nSum = " + sum);
        
        System.exit(0);
    }
}
