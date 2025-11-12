public class Gerente extends Funcionario{

    private double bonus;

    public Gerente(String nome, double salarioBase){
        super(nome, salarioBase);
    }

    public void setBonus(double bonus){
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bonus;
    }
}
