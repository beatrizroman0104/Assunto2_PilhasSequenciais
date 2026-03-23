package Pilhas;

public class PilhaInt {
    final int N = 6;
    int dados[] = new int[N];
    int topo;

    public void init(){
        topo = 0;
    }

    public boolean isEmpty(){
        return(topo == 0);
    }

    public boolean isFull(){
        return (topo == N);
    }

    public void push(int elem){
        if(isFull()) {
            System.out.println("Stack Overflow");
        }else {
            dados[topo] = elem;
            topo++;
        }
    }

    public int pop() {
            topo--;
            return dados[topo];

    }
    /// Exercícios
    //1)
    public int top(){
        return dados[topo-1];
    }

    //2)

    public void esvazia(){
        while (!isEmpty()){
            System.out.println("\t" + pop());
        }

    }

    //3)

    //4)

}
