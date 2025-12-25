package model;
public class Medico extends Pessoa {

    private String especialidade;

    public Medico(String nome, String especialidade) {
        super(nome);
        this.especialidade = especialidade;
    }

    public void mostrarDados() {
        System.out.println("\nCadastro concluído!");
        System.out.println("Médico: " + nome);
        System.out.println("Especialidade: " + especialidade);
    }

    public String getEspecialidade() {
        return "";
    }
}
