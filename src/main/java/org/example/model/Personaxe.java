package org.example.model;




public class Personaxe {

    private Long idpersonaxe;

    private String nome;

    private String stand;

    private Saga saga;

    public Personaxe(String nome, String stand) {
        this.nome = nome;
        this.stand = stand;
    }

    public Long getIdpersonaxe() {
        return idpersonaxe;
    }

    public void setIdpersonaxe(Long idpersonaxe) {
        this.idpersonaxe = idpersonaxe;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getStand() {
        return stand;
    }

    public void setStand(String stand) {
        this.stand = stand;
    }

    public Saga getSaga() {
        return saga;
    }

    public void setSaga(Saga saga) {
        this.saga = saga;
    }
}
