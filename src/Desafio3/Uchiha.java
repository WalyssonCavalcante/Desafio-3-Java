package Desafio3;

public class Uchiha extends Ninja {
    String habilidadeEspecial;

    public void mostrarHabilidadeEspecial(){
        System.out.println(nome + " utilizou a habilidade " + habilidadeEspecial);
    }

    public void mostrarInformacoes(){
        System.out.println("Nome = " + nome);
        System.out.println("Idade = " + idade);
        System.out.println("Missão = " + missao);
        System.out.println("Nivel de Dificuldade = " + nivelDificuldade);
        System.out.println("Status da Missão = " + statusMissao);
        mostrarHabilidadeEspecial();
    };
}
