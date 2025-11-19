public class Mensagem {
    interface Texto {

        String escrever(String a);

    }

    public static void main(String[] args) {

        Texto m = (a ) -> a;

        System.out.println("Alerta " + m.escrever("OLá, pessoal. Esse é a terceira página desse capítulo."));
    }
}
