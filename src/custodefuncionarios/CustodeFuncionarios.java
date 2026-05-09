
package custodefuncionarios;

import javax.swing.JOptionPane;

public class CustodeFuncionarios {

    public static void main(String[] args) {
        
        
        Funcionario funcionario = new Funcionario();
        funcionario.setSalarioBase(Double.parseDouble(JOptionPane.showInputDialog("Salario Base do Funcionário:")));
        funcionario.setEncargos(Double.parseDouble(JOptionPane.showInputDialog("Encargos do Funcionário:")));
        funcionario.setBeneficios(Double.parseDouble(JOptionPane.showInputDialog("Beneficios do Funcionário:")));
        
        funcionario.setDescontos(Double.parseDouble(JOptionPane.showInputDialog("Descontos:")));
        
        double custob = funcionario.calcularCustoBruto();
        double custof = funcionario.calcularCustoFinal();
        
        JOptionPane.showMessageDialog(null, "Custo bruto é " +custob);
        JOptionPane.showMessageDialog(null, "Custo final do produto é " +custof);
        
        
        
    
    }
}