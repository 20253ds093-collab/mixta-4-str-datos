public class PilaString {
    String[] datos = new String[5];
    int tope;

    public PilaString() {
        tope = -1;
    }

    public void push(String dato) {
        if (tope == 4) {
            System.out.println("NO.NO,NO, ya se lleno");
            return;
        }
        this.tope += 1;
        this.datos[tope] = dato;
    }

    public String peek() {
        return datos[tope];
    }

    public String pop() {
        String valor = datos[tope];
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