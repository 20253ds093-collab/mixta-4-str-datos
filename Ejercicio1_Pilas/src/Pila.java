public class Pila {
    int[] datos = new int[5];
    int tope;

    public Pila() {
        tope = -1;
    }

    public void push(int dato) {
        if (tope == 4) {
            System.out.println("NO.NO,NO, ya se lleno");
            return;
        }
        this.tope += 1;
        this.datos[tope] = dato;
    }

    public int peek() {
        return datos[tope];
    }

    public int pop() {
        int valor = datos[tope];
        tope -= 1;
        return valor;
    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public boolean isFull() {
        return tope == 4;
    }
}