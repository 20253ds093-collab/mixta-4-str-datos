public class Main {
    public static void main(String[] args) {
        // 1. contar
        System.out.println("EJERCICIO 1");
        SimpleList lista1 = new SimpleList();
        lista1.insertAtlast(7);
        lista1.insertAtlast(14);
        lista1.insertAtlast(21);
        lista1.insertAtlast(28);
        lista1.insertAtlast(35);

        lista1.showList();
        System.out.println("Total de nodos: " + lista1.contar());

        // 2. buscar
        System.out.println("EJERCICIO 2: BUSCAR");
        SimpleList lista2 = new SimpleList();
        lista2.insertAtStart(30);
        lista2.insertAtStart(20);
        lista2.insertAtStart(10);
        lista2.insertAtlast(40);

        lista2.showList();
        System.out.println("¿El 30 está? " + (lista2.buscar(30) ? "Sí está" : "No está"));
        System.out.println("¿El 99 está? " + (lista2.buscar(99) ? "Sí está" : "No está"));

        // 3. dato mayor
        System.out.println("EJERCICIO 3: MAYOR");
        SimpleList lista3 = new SimpleList();
        lista3.insertAtlast(25);
        lista3.insertAtlast(60);
        lista3.insertAtlast(15);
        lista3.insertAtlast(40);

        lista3.showList();
        System.out.println("El dato mayor es: " + lista3.mayor());
    }
}