/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package warapplication;

/**
 *
 * @author alunolab12
 */
public class Guerreiro {
    String nome;
    Integer QtdVidas;
    Bolsa mybolsa; 

    public Guerreiro(String nome, Integer QtdVidas, Bolsa mybolsa) {
        this.nome = nome;
        this.QtdVidas = QtdVidas;
        this.mybolsa = mybolsa;
    }

    
    public String vidaExtra(){
            String suplica = InOut.leString("Todas suas vidas acabaram.\nDigite sua súplica de misericórdia:");
        return suplica;
       }
    
    
    }
     
   

