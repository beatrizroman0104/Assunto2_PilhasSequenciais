package Teste;

import Pilhas.PilhaInt;

public class MainTeste {
    public static void main(String[] args) {
        PilhaInt pilha = new PilhaInt();
        pilha.init();
        pilha.push(11);
        pilha.push(22);
        pilha.push(33);
        pilha.push(44);
        pilha.push(55);
        pilha.push(66);
        pilha.push(77);

        if(pilha.isEmpty()){
            System.out.println("Stack is empty");
        }else {
            System.out.println("valor retirado: " + pilha.pop());
        }


        /// Exercícios
        //1)
        System.out.println("topo: " + pilha.top());
//        ou

//        if(pilha.isEmpty()){
//            System.out.println("Stack is empty");
//        }else {
//            System.out.println("valor do dado que está no topo da pilha: " + pilha.top());
//        }


        //2)
        pilha.esvazia();


    }
}
