public class Main {
    public static void main(String[] args) {

//ejercicio 1

        System.out.println("1. INVERTIR NÚMEROS CON LA PILA ");
        Pila pila1 = new Pila();
        pila1.push(1);
        pila1.push(2);
        pila1.push(3);
        pila1.push(4);

        System.out.print(pila1.pop() + " ");
        System.out.print(pila1.pop() + " ");
        System.out.print(pila1.pop() + " ");
        System.out.println(pila1.pop());

        // para separar
        System.out.println();
        System.out.println();
        System.out.println();




        //ejercicio 2
        System.out.println(" INVERTIR UNA PALABRA ");
        PilaChar pila2 = new PilaChar();
        pila2.push('J');
        pila2.push('A');
        pila2.push('V');
        pila2.push('A');

        String palabra = "";
        palabra += pila2.pop();
        palabra += pila2.pop();
        palabra += pila2.pop();
        palabra += pila2.pop();

        System.out.println(palabra);

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();

//ejerciicio 3
        System.out.println(" BOTÓN \"ATRÁS\" DEL NAVEGADOR");
        PilaString pila3 = new PilaString();
        pila3.push("Inicio");
        pila3.push("Google");
        pila3.push("YouTube");

        System.out.println("Sale: " + pila3.pop() + " y quedan en: " + pila3.peek());
        System.out.println("Sale: " + pila3.pop() + " y quedan en: " + pila3.peek());



        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();


//ejercicio 4
        System.out.println(" TURNOS EN VENTANILLA CON LA COLA");
        Cola cola1 = new Cola();
        cola1.enqueque("101");
        cola1.enqueque("102");
        cola1.enqueque("103");

        System.out.println("Se atendió el: " + cola1.dequeue());

        cola1.enqueque("104");

        System.out.println("Sigue el: " + cola1.getfirst());
        System.out.println("ultimo formado: " + cola1.peek());



        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();


//ejercicio 5
        System.out.println("COLA DE IMPRESIÓN");
        Cola cola2 = new Cola();
        cola2.enqueque("11");
        cola2.enqueque("12");
        cola2.enqueque("13");

        System.out.println("Sale: " + cola2.dequeue());
        System.out.println("Sale: " + cola2.dequeue());
        System.out.println("Sigue: " + cola2.peek());


        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();


}
}