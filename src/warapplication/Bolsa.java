/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package warapplication;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author alunolab12
 */
public class Bolsa {
    private Map<Integer, Item> itens;
    private int capacidade;

    public Bolsa(int capacidade) {
        this.itens = new HashMap<>();
        this.capacidade = capacidade;      
    }
    
    public void equipar(Item item){
        if (itens.size() < capacidade  && !item.Equipado) {
            itens.put(item.IdItem, item);
            item.Equipado = true;
        }
    }
    
   public void desequipar(Item item) {
       if (itens.containsKey(item.IdItem)){
           item.Equipado = false;
           itens.remove(item.IdItem);
       }
   }
    
   public void imprimitItens(){
       for (Item item : itens.values()) {
           item.imprimirDados();
       }
   }
    
    
    
    

    
}
