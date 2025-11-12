public class Desenvolvedor extends Funcionario {

    private int quantidadeProjetos;

    public Desenvolvedor(String nome, double salarioBase){
       super(nome, salarioBase);
    }

    public void setQuantidadeProjetos(int quantidadeProjetos){
        this.quantidadeProjetos = quantidadeProjetos;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (quantidadeProjetos * 500);
    }
}
