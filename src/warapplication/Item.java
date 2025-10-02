package warapplication;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author alunolab12
 */
public class Item {
    public Integer IdItem;
    public String TipoItem;
    public Boolean Equipado;

    public Item(Integer IdItem, String TipoItem, Boolean Equipado) {
        this.IdItem = IdItem;
        this.TipoItem = TipoItem;
        this.Equipado = false;
    }
    
    void imprimirDados() {
        System.out.println("ID do Item: " + IdItem);
        System.out.println("Tipo do Item: " + TipoItem);
        System.out.println("Equipado: " + Equipado);
}
    
}



