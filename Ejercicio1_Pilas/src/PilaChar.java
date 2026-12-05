public class PilaChar {
    char[] datos = new char[5];
    int tope;

    public PilaChar() {
        tope = -1;
    }

    public void push(char dato) {
        if (tope == 4) {
            System.out.println("NO.NO,NO, ya se lleno");
            return;
        }
        this.tope += 1;
        this.datos[tope] = dato;
    }

    public char peek() {
        return datos[tope];
    }

    public char pop() {
        char valor = datos[tope];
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