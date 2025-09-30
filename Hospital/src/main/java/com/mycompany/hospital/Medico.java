
package com.mycompany.hospital;




public class Medico extends Pessoa{
    private String Especialidade;
    private String CRM;
    private String Salario;

    public Medico() {
    }

    public Medico(String Especialidade, String CRM, String Salario) {
        this.Especialidade = Especialidade;
        this.CRM = CRM;
        this.Salario = Salario;
    }

    public String getEspecialidade() {
        return Especialidade;
    }

    public void setEspecialidade(String Especialidade) {
        this.Especialidade = Especialidade;
    }

    public String getCRM() {
        return CRM;
    }

    public void setCRM(String CRM) {
        this.CRM = CRM;
    }

    public String isSalario() {
        return Salario;
    }

    public void setSalario(String Salario) {
        this.Salario = Salario;
    }
    public void mostraDados(){
        System.out.println("=-=-=-=-=-=Dados do Médico-=-=-=-=-=-");
        System.out.println("Especialidade:"+this.Especialidade);
        System.out.println("Crm:"+this.CRM);
        System.out.println("Salario:"+this.Salario);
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
