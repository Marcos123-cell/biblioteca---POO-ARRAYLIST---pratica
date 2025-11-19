package Dominio;

import java.util.ArrayList;

public class Biblioteca {
    private String nome;
    private ArrayList<String> livros = new ArrayList<>();

    public Biblioteca() {
    }

    public Biblioteca(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<String> getLivros() {
        return livros;
    }

    public void setLivros(ArrayList<String> livros) {
        this.livros = livros;
    }

    public void addLivro(String nomeLivro){
        livros.add(nomeLivro);
    }

    public void listarLivros(){
        System.out.println("\nLivros que você escolheu da biblioteca: ");

        for(String l : livros){
            System.out.println(l);
        }
    }


}
