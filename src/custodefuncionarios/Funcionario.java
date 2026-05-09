
package custodefuncionarios;


public class Funcionario {
    private double salarioBase;
    private double encargos;
    private double beneficios;
    private double descontos;
    

    public Funcionario() {
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double getEncargos() {
        return encargos;
    }

    public void setEncargos(double encargos) {
        this.encargos = encargos;
    }

    public double getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(double beneficios) {
        this.beneficios = beneficios;
    }

    public double getDescontos() {
        return descontos;
    }

    public void setDescontos(double descontos) {
        this.descontos = descontos;
    }
    
     public double calcularCustoBruto() {
        return salarioBase + encargos + beneficios;
    }
     
     public double calcularCustoFinal() {
        return calcularCustoBruto() - descontos;
    }
    
}