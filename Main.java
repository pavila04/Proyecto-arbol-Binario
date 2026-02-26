public class Main {
    public static void main(String[] args) {

        Arbolbinario arbol = new Arbolbinario();

        int[] valores = {50, 30, 70, 20, 40, 60, 80};

        for (int v : valores) {
            arbol.insertar(v);
        }

        System.out.println("Recorrido InOrden (ordenado):");
        arbol.inOrden();

        System.out.println("Recorrido PreOrden:");
        arbol.preOrden();

        System.out.println("Recorrido PostOrden:");
        arbol.postOrden();
    }
}