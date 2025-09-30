
package com.mycompany.hospital;


public abstract class Pessoa implements iPessoa {
    private String Nome;
    private String Endereço;
    private String Bairro;
    private String Cidade;
    private String Estado;
    private String Cpf;
    private String Telefone;
    private String Email;

    public Pessoa(String Nome, String Endereço, String Bairro, String Cidade, String Estado, String Cpf, String Telefone, String Email) {
        this.Nome = Nome;
        this.Endereço = Endereço;
        this.Bairro = Bairro;
        this.Cidade = Cidade;
        this.Estado = Estado;
        this.Cpf = Cpf;
        this.Telefone = Telefone;
        this.Email = Email;
    }

    public Pessoa() {
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public String getEndereço() {
        return Endereço;
    }

    public void setEndereço(String Endereço) {
        this.Endereço = Endereço;
    }

    public String getBairro() {
        return Bairro;
    }

    public void setBairro(String Bairro) {
        this.Bairro = Bairro;
    }

    public String getCidade() {
        return Cidade;
    }

    public void setCidade(String Cidade) {
        this.Cidade = Cidade;
    }

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String Estado) {
        this.Estado = Estado;
    }

    public String getCpf() {
        return Cpf;
    }

    public void setCpf(String Cpf) {
        this.Cpf = Cpf;
    }

    public String getTelefone() {
        return Telefone;
    }

    public void setTelefone(String Telefone) {
        this.Telefone = Telefone;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }
    
    @Override
    public void validaEstado(String estado) {
        if (!estado.equals("RS") && !estado.equals("SC") && !estado.equals("PR")) {
            throw new IllegalArgumentException("Estado inválido! Apenas são aceitos estados da região Sul (RS, SC ou PR).");
        }
    }

    @Override
    public void validaEmail(String email) {
        if (!email.contains(".") || !email.contains("@")) {
            throw new IllegalArgumentException("Email inválido! O email deve conter '.' e '@'.");
        }
    }

    
    @Override
    public void validaCPF(String cpf) {
    // Remova os caracteres não numéricos do CPF
    cpf = cpf.replaceAll("[^0-9]", "");

    
    if (cpf.length() != 11) {
        throw new IllegalArgumentException("CPF inválido! O CPF deve conter 11 dígitos.");
    }

    
    boolean todosDigitosIguais = true;
    for (int i = 1; i < cpf.length(); i++) {
        if (cpf.charAt(i) != cpf.charAt(0)) {
            todosDigitosIguais = false;
            break;
        }
    }
    if (todosDigitosIguais) {
        throw new IllegalArgumentException("CPF inválido! O CPF não pode ter todos os dígitos iguais.");
    }

    
    int soma = 0;
    for (int i = 0; i < 9; i++) {
        int digito = Character.getNumericValue(cpf.charAt(i));
        soma += digito * (10 - i);
    }
    int resto = soma % 11;
    int primeiroDigitoVerificador;
    if (resto < 2) {
        primeiroDigitoVerificador = 0;
    } else {
        primeiroDigitoVerificador = 11 - resto;
    }

    
    if (primeiroDigitoVerificador != Character.getNumericValue(cpf.charAt(9))) {
        throw new IllegalArgumentException("CPF inválido! O primeiro dígito verificador não coincide.");
    }

    
    soma = 0;
    for (int i = 0; i < 10; i++) {
        int digito = Character.getNumericValue(cpf.charAt(i));
        soma += digito * (11 - i);
    }
    resto = soma % 11;
    int segundoDigitoVerificador;
    if (resto < 2) {
        segundoDigitoVerificador = 0;
    } else {
        segundoDigitoVerificador = 11 - resto;
    }

    
    if (segundoDigitoVerificador != Character.getNumericValue(cpf.charAt(10))) {
        throw new IllegalArgumentException("CPF inválido! O segundo dígito verificador não coincide.");
    }
}
    
    
    public void MostraDados(){
        System.out.println("-=-=-=-=-=-=-=DADOS DA PESSOA-=-=-=-=-=-=-=");
        System.out.println("Nome:"+this.Nome);
        System.out.println("Endereço:"+this.Endereço);
        System.out.println("Bairro:"+this.Bairro);
        System.out.println("Cidade:"+this.Cidade);
        System.out.println("Estado:"+this.Estado);
        System.out.println("Cpf:"+this.Cpf);
        System.out.println("Telefone"+this.Telefone);
        System.out.println("Email:"+this.Email);
        
    } 
}
