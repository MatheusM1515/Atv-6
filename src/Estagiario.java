public class Estagiario extends Funcionario{
    public Estagiario(String nome, double salarioBase){
        super(nome, salarioBase);

    }


    // quando nós declaramos um método abstrato na classe base, nós nos obrigamos a ter este mesmo método
    // na classe filha ou dá erro.
    @Override
    public double calcularSalario() {
        return this.salarioBase * 0.8;
    }
}
