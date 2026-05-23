/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package beans;

/**
 *
 * @author Rafael
 */
public class Pokemon {
    
    private String nome;
    private double altura;
    private double peso;
    private int forca;
    private double poder;
    
    public void cadastrar(String nome, double altura, double peso, int forca) {
        this.nome = nome;
        this.altura = altura;
        this.peso = peso;
        this.forca = forca;
    }
    
    public double calcularPoder() {
        //Poder = ((Altura x Peso) / 2) x Força
        double poder;
        poder = ((this.altura * this.peso) / 2) * this.forca;
        this.poder = poder;
        return poder;
    }
    
    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return the altura
     */
    public double getAltura() {
        return altura;
    }

    /**
     * @param altura the altura to set
     */
    public void setAltura(double altura) {
        this.altura = altura;
    }

    /**
     * @return the peso
     */
    public double getPeso() {
        return peso;
    }

    /**
     * @param peso the peso to set
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    /**
     * @return the forca
     */
    public int getForca() {
        return forca;
    }

    /**
     * @param forca the forca to set
     */
    public void setForca(int forca) {
        this.forca = forca;
    }

    /**
     * @return the poder
     */
    public double getPoder() {
        return poder;
    }

    /**
     * @param poder the poder to set
     */
    public void setPoder(double poder) {
        this.poder = poder;
    }
    
}
