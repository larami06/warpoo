/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package warapplication;

import java.util.Random;


public class WarApplication {
    public static void main(String[] args) {
        Random random = new Random();
        int numeroVidas =  random.nextInt(12 - 9 + 1) + 9;
        
        InOut.MsgDeAviso("WarApp", "Iniciando jogo...");
        String nomeGuerreiro = InOut.leString("Digite o nome do Guerreiro: ");
        Bolsa minhaBolsa = new Bolsa(5);

        Guerreiro g = new Guerreiro(nomeGuerreiro, numeroVidas, minhaBolsa);

        String nomeOraculo = InOut.leString("Digite o nome do Oráculo: ");
        Oraculo oraculo = new Oraculo(nomeOraculo, g);

        Item[] itens = {
            new Item(1, "Espada", true),
            new Item(2, "Escudo", true),
            new Item(3, "Armadura", true),
            new Item(4, "Arco e Flechas", true),
            new Item(5, "Pocao de Cura", true)
        };
        System.out.println(oraculo.prologoIntroducao());
  
        int inventario = -1; // valor inicial qualquer, diferente de 0
        while (inventario != 0) {

            inventario = InOut.leInt("Escolha: \n=== INVENTÁRIO ===\n1 - Adicionar item à bolsa \n2 - Remover item da bolsa \n3 - Ver itens \n0 - Sair");

            if (inventario == 1 || inventario == 2) {
                System.out.println("\nEscolha o item: ");
                for (int i = 0; i < itens.length; i++) {
                    System.out.println(itens[i].IdItem + " - " + itens[i].TipoItem);
                }

                int escolha = InOut.leInt("Digite o número do item: ");
                if (escolha >= 1 && escolha <= itens.length) {
                    Item itemSelecionado = itens[escolha - 1];
                    if (inventario == 1) {
                        minhaBolsa.equipar(itemSelecionado);
                        InOut.MsgDeInformacao("Aviso", "Você adicionou um item à bolsa!");
                    } else {
                        minhaBolsa.desequipar(itemSelecionado);
                        InOut.MsgDeInformacao("Aviso", "Você removeu um item da bolsa!");
                    }
                } else {
                     InOut.MsgDeInformacao("Aviso", "Item inválido");
                }
            } else if (inventario == 3) {
                System.out.println("\n");
                minhaBolsa.imprimitItens();
            } else if (inventario == 0) {
                 InOut.MsgDeInformacao("Aviso", "Saindo do inventário...");
            } else {
                 InOut.MsgDeInformacao("Aviso", "Opção inválida.");
            }
        }
        boolean passouFase1 = false;


        while (!passouFase1 && g.QtdVidas > 0) {
            passouFase1 = oraculo.loadLevel01();
        }
        if (!passouFase1) {
            String suplica = g.vidaExtra();
            if (oraculo.decidirVidaExtra(suplica)) {
                System.out.println("O guerreiro reviveu com " + g.QtdVidas + " vida!");

                while (!passouFase1 && g.QtdVidas > 0) {
                    passouFase1 = oraculo.loadLevel01();
                }
            } else {
                System.out.println(oraculo.prologoPerdedor());
                return;
            }
        }
        if (passouFase1){
            boolean passouFase2 = oraculo.loadLevel02(); 

            if (passouFase2) {
                System.out.println(oraculo.prologoVencedor());
            } else {
                System.out.println(oraculo.prologoPerdedor());
            }
        }
        System.out.println(oraculo.RelatorioFimGame());
 
        }
       }
        
   
  
    
