
package br.ulbra.Model;

import br.ulbra.Model.Usuario;

public class Jogo {

    private int id;
    public String titulo;
    public String genero;
    public String plataforma;
    private String desenvolvedora;
    private int faixaetaria;
    private String comentario;
    private Usuario usuario;

    public Jogo() {
    }

    public Jogo(int id, String titulo, String genero, String plataforma, String desenvolvedora, int faixaetaria, String comentario, Usuario usuario) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        this.desenvolvedora = desenvolvedora;
        this.faixaetaria = faixaetaria;
        this.comentario = comentario;
        this.usuario = usuario;
    }


    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public String getDesenvolvedora() {
        return desenvolvedora;
    }

    public int getFaixaetaria() {
        return faixaetaria;
    }

    public String getComentario() {
        return comentario;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public void setDesenvolvedora(String desenvolvedora) {
        this.desenvolvedora = desenvolvedora;
    }

    public void setFaixaetaria(int faixaetaria) {
        this.faixaetaria = faixaetaria;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    @Override
    public String toString() {
        return "Jogo{" + "id=" + id + ", titulo=" + titulo + ", genero=" + genero + ", plataforma=" + plataforma + ", desenvolvedora=" + desenvolvedora + ",faixaetaria="+ faixaetaria + "comentario=" + comentario + '}';
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}