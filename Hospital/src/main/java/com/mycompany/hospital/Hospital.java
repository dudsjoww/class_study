

package com.mycompany.hospital;


public class Hospital {

    public static void main(String[] args) {
        Medico med = new Medico();
        med.setNome("FRANCISCO");
        med.setEndereço("Bezerra de menezes 623");
        med.setBairro("PASSO DA AREIA");
        med.setCidade("Porto alegre");
        med.setEstado("SC");
        med.setCpf("600.414.370-71");
        med.setCRM("25998-000");
        med.setEmail("teste@gmail.com");
        med.setTelefone("51999935258");
        med.setSalario("7521.33");
        med.setEspecialidade("odontologia");
        med.mostraDados();
        med.validaCPF("600.414.370-71");
        med.validaEmail("teste@gmail.com");
        med.validaEstado("SC");
        
        System.out.println("                                          ");
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
        System.out.println("                                          ");
        
        Paciente pac = new Paciente();
        pac.setNome("Joao");
        pac.setEndereço("jose de alencar 255");
        pac.setBairro("BOM FIM");
        pac.setCidade("porto alegre");
        pac.setEstado("Rs");
        pac.setCpf("946.819.380-25");
        pac.setEmail("teste02@gmail.com");
        pac.setTelefone("5195959595");
        pac.setDataNascimento("25/01/2001");
        pac.setFreqCardiaca(95);
        pac.setPressao("12/6");
        pac.setPeso((float) 78.5);
        pac.mostraDados();
        pac.validaCPF("946.819.380-25");
        pac.validaEmail("teste02@gmail.com");
        pac.validaEstado("RS");
        
        System.out.println("                                          ");
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
        System.out.println("                                          ");
        
        Funcionario fun = new Funcionario();
        fun.setNome("Victor");
        fun.setEndereço("americo silveira 364");
        fun.setBairro("Lindoia");
        fun.setCidade("porto alegre");
        fun.setEstado("Rs");
        fun.setCpf("181.329.270-10");
        fun.setEmail("teste03@gmail.com");
        fun.setTelefone("51984476236");
        fun.setCargo("faxineiro");
        fun.setCarteriaTrabalho("18446-023");
        fun.setDataAdimassao("31/03/2023");
        fun.setSalario((float) 1950.35);
        fun.mostraDados();
        fun.validaCPF("181.329.270-10");
        fun.validaEmail("teste03@gmail.com");
        fun.validaEstado("RS");
        
        
        
       //PRA DAR UM EXEMPLO DE ERRO CASO A VALIDAÇAO DO EMAIL,CPF E ESTADO DESSEM ERRADO
       //Medico medi = new Medico();
       //medi.setNome("USUARIO TESTE ERRO");
       //medi.setEndereço("TESTE ERRO");
       //medi.setBairro("TESTE ERRO");
       //medi.setCidade("TESTE ERRO");
       //medi.setEstado("PR");
       //medi.setCpf("222.222.222-22");
       //medi.setCRM("25998-000");
       //medi.setEmail("testegmail.com");
       //medi.setTelefone("51999935258");
       //medi.setSalario("8000.00");
       //medi.setEspecialidade("PSIQUIATRIA");
       //medi.mostraDados();
       //medi.validaCPF("222.222.222-22");
       //medi.validaEmail("testegmail.com");
       //medi.validaEstado("PR");
    }
}
