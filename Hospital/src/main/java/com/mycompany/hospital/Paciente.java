
package com.mycompany.hospital;


public class Paciente extends Pessoa{
    private String Pressao;
    private float Peso;
    private int FreqCardiaca;
    private String dataNascimento;

    public Paciente() {
    }

    public Paciente(String Pressao, float Peso, int FreqCardiaca, String dataNascimento) {
        this.Pressao = Pressao;
        this.Peso = Peso;
        this.FreqCardiaca = FreqCardiaca;
        this.dataNascimento = dataNascimento;
    }

    public String getPressao() {
        return Pressao;
    }

    public void setPressao(String Pressao) {
        this.Pressao = Pressao;
    }

    public float isPeso() {
        return Peso;
    }

    public void setPeso(float Peso) {
        this.Peso = Peso;
    }

    public int getFreqCardiaca() {
        return FreqCardiaca;
    }

    public void setFreqCardiaca(int FreqCardiaca) {
        this.FreqCardiaca = FreqCardiaca;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
    public void mostraDados(){
        System.out.println("-=-=-=-=-=-=-=Dados do Paciente-=-=-=-=-=-=-=-");
        System.out.println("Pressão:"+this.Pressao);
        System.out.println("Peso:"+this.Peso);
        System.out.println("Frequencia cardiaca:"+this.FreqCardiaca);
        System.out.println("Data de nascimento:"+this.dataNascimento);
        System.out.println("Nome:"+this.getNome());
        System.out.println("Endereço:"+this.getEndereço());
        System.out.println("Bairro"+this.getBairro());
        System.out.println("Cidade:"+this.getCidade());
        System.out.println("Estado:"+this.getEstado());
        System.out.println("Cpf:"+this.getCpf());
        System.out.println("Telefone"+this.getTelefone());
        System.out.println("Email:"+this.getEmail());
                
    }
}
