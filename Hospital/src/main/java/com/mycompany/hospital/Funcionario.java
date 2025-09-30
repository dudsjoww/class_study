
package com.mycompany.hospital;


public class Funcionario extends Pessoa{
    private String Cargo;
    private String CarteriaTrabalho;
    private float Salario;
    private String dataAdimassao;

    public Funcionario() {
    }

    public Funcionario(String Cargo, String CarteriaTrabalho, float Salario, String dataAdimassao) {
        this.Cargo = Cargo;
        this.CarteriaTrabalho = CarteriaTrabalho;
        this.Salario = Salario;
        this.dataAdimassao = dataAdimassao;
    }

    public String getCargo() {
        return Cargo;
    }

    public void setCargo(String Cargo) {
        this.Cargo = Cargo;
    }

    public String getCarteriaTrabalho() {
        return CarteriaTrabalho;
    }

    public void setCarteriaTrabalho(String CarteriaTrabalho) {
        this.CarteriaTrabalho = CarteriaTrabalho;
    }

    public float isSalario() {
        return Salario;
    }

    public void setSalario(float Salario) {
        this.Salario = Salario;
    }

    public String getDataAdimassao() {
        return dataAdimassao;
    }

    public void setDataAdimassao(String dataAdimassao) {
        this.dataAdimassao = dataAdimassao;
    }
     public void mostraDados(){
        System.out.println("=-=-=-=-=-=-=-=Dados do Funcionario=-=-=-=-=-=-=-");
        System.out.println("Cargo:"+this.Cargo);
        System.out.println("Carteira de trabalho:"+this.CarteriaTrabalho);
        System.out.println("Salario:"+this.Salario);
        System.out.println("Data de Admissao:"+this.dataAdimassao);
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
