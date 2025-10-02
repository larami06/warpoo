/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package warapplication;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;


/**
 *
 * @author alunolab12
 */
public class Oraculo {

    String nome;
    Guerreiro warrior;
    
    /* PARA O RELATÓRIO*/
    List<Integer> palpitesLevel1 = new ArrayList<>();
    int numeroCertoLevel1;
    
    List<String> respostasLevel21 = new ArrayList<>();
    List<String> respostasLevel22 = new ArrayList<>();
    List<String> respostasLevel23 = new ArrayList<>();

    int vidasPerdidas = 0;
    
    public void registrarVidaPerdida() {
        vidasPerdidas++;
    }
    
    public void registrarPalpite(int palpite) {
        palpitesLevel1.add(palpite);
    }

    public void setNumeroCertoLevel1(int numero) {
        this.numeroCertoLevel1 = numero;
    }

    public void registrarRespostaLevel21(String respostas) {
        respostasLevel21.add(respostas);
    }
    
    public void registarRespostaLevel22(String respostas) {
        respostasLevel22.add(respostas);
    }
    
     public void registarRespostaLevel23(String respostas) {
        respostasLevel23.add(respostas);
     }
    /* ---  ---*/

     
    public void tocarSom(String nomeArquivo) {
        try {
            // getResource retorna URL do arquivo dentro do classpath
            java.net.URL url = getClass().getResource("/sons/" + nomeArquivo);

            if (url == null) {
                System.out.println("Arquivo não encontrado no classpath: " + nomeArquivo);
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(url);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

            System.out.println("Som iniciado: " + nomeArquivo);

        } catch (Exception e) {
            System.out.println("Erro ao tocar som: " + e.getMessage());
            e.printStackTrace();
        }
    }


     
    public Oraculo(String nome, Guerreiro warrior) {
        this.nome = nome;
        this.warrior = warrior;
    }
    
    public String definirNome(String nome) {
        nome = InOut.leString("");
        return nome;
    }
    
    public String prologoIntroducao() {
        System.out.println("Olá " + warrior.nome);
        System.out.println("Você possui " + warrior.QtdVidas + " vidas");
        
        tocarSom("intro.wav");
        
        return "Bem vindo ao jogo!";
    }
    
    String prologoPerdedor() {
       String mensagemPerdeu = "O Guerreiro " + warrior.nome + " perdeu o jogo." ;
       tocarSom("gameover.wav");
       return mensagemPerdeu;
    }
    
    String prologoVencedor() {
       String mensagemVenceu = "O Guerreiro " + warrior.nome + " venceu o jogo!" ;
       tocarSom("win.wav");
       return mensagemVenceu;
    }
    
    boolean loadLevel01() {
    // Gera o número apenas uma vez
    if (numeroCertoLevel1 == 0) {
        Random rand = new Random();
        numeroCertoLevel1 = rand.nextInt(100) + 1;
    }

    while (true) {
        // Se acabou as vidas, pedir misericórdia
        if (warrior.QtdVidas <= 0) {
            String suplica = InOut.leString("Suas vidas acabaram! Digite sua súplica de misericórdia: ");
            if (decidirVidaExtra(suplica)) {
                System.out.println("Vida extra concedida! Continue tentando...");
            } else {
                System.out.println("Você não recebeu vida extra.");
                return false;
            }
        }

        int palpite = InOut.leInt("Adivinhe um número de 1 a 100: ");
        registrarPalpite(palpite);

        if (palpite == numeroCertoLevel1) {
            InOut.MsgDeAviso("Você passou de nível!", "Parabéns, você acertou o número.");
            return true;
        } else if (palpite > numeroCertoLevel1) {
            InOut.MsgDeAviso("Você perdeu uma vida!", "Dica do oráculo: O segredo é menor do que o palpite.");
            registrarVidaPerdida();
            warrior.QtdVidas--;
        } else {
            InOut.MsgDeAviso("Você perdeu uma vida!", "Dica do oráculo: O segredo é maior do que o palpite.");
            registrarVidaPerdida();
            warrior.QtdVidas--;
        }
    }
}

  
    boolean loadLevel02(){
        while (true) {
        String buraco = InOut.leString("O que é, o que é: quanto mais você tira, maior fica? ");
        registrarRespostaLevel21(buraco);

        if (buraco.equalsIgnoreCase("buraco")) break;

        warrior.QtdVidas--;
        registrarVidaPerdida();
        System.out.println("\nResposta incorreta! Você perdeu uma vida.");
        System.out.println("Vidas restantes:" +  warrior.QtdVidas);

        if (warrior.QtdVidas == 0) {
            String suplica = InOut.leString("Suas vidas acabaram! Digite sua súplica de misericórdia: ");
            if (!decidirVidaExtra(suplica)) return false;
        }
    }

        // Pergunta 2
        while (true) {
            String mapa = InOut.leString("Tenho cidades, mas não casas. Tenho florestas, mas não árvores. Tenho rios, mas não água. ");
            registarRespostaLevel22(mapa);

            if (mapa.equalsIgnoreCase("mapa")) break;

            warrior.QtdVidas--;
            registrarVidaPerdida();
            System.out.println("\nResposta incorreta! Você perdeu uma vida.");
            System.out.println("Vidas restantes:" +  warrior.QtdVidas);

            if (warrior.QtdVidas == 0) {
                String suplica = InOut.leString("\nSuas vidas acabaram! Digite sua súplica de misericórdia: ");
                if (!decidirVidaExtra(suplica)) return false;
            }
        }

        // Pergunta 3
        while (true) {
            String futuro = InOut.leString("Todos correm atrás de mim; quando me alcançam, já não sou mais eu. O que sou? ");
            registarRespostaLevel23(futuro);

            if (futuro.equalsIgnoreCase("futuro")) break;

            warrior.QtdVidas--;
            registrarVidaPerdida();
            System.out.println("\nResposta incorreta! Você perdeu uma vida.");
            System.out.println("Vidas restantes:" +  warrior.QtdVidas);

            if (warrior.QtdVidas == 0) {
                String suplica = InOut.leString("Suas vidas acabaram! Digite sua súplica de misericórdia: ");
                if (!decidirVidaExtra(suplica)) return false;
            }
        }

        return true; // passou todas as perguntas
    }

    boolean decidirVidaExtra(String frase){
        String[] palavras = frase.split("\\s+");
        
        if (palavras.length > 5) {
            System.out.println("\nO oráculo " + nome + " aceitou o seu Pedido de Misericórdia! Vida extra concedida.");
             warrior.QtdVidas++;
            return true;
        } else {
            System.out.println("\nO oráculo " + nome + " negou o seu Pedido de Misericórdia! Não há vida extra.");
            return false;
        }
    }
    public String RelatorioFimGame() {
        String relatorio = "\n===== RELATÓRIO FINAL DO GAME =====\n";

        relatorio += "Vidas perdidas: " + vidasPerdidas + "\n";

        relatorio += "\n--- Level 01 ---\n";
        relatorio += "Número correto: " + numeroCertoLevel1 + "\n";
        relatorio += "Palpites do guerreiro " + warrior.nome + ":" + palpitesLevel1 + "\n";

        relatorio += "--- Level 02 ---\n";
        relatorio += "1ª Resposta correta: buraco\n";
        relatorio += "Palpites do guerreiro " + warrior.nome + ":" + respostasLevel21 + "\n";
        
        
        relatorio += "2ª Resposta correta: mapa\n";
        relatorio += "Palpites do guerreiro " + warrior.nome + ":" + respostasLevel22 + "\n";

        relatorio += "3ª Resposta correta: futuro\n";
        relatorio += "Palpites do guerreiro " + warrior.nome + ":" + respostasLevel23 + "\n";
        
        return relatorio;
}
}

    

    


