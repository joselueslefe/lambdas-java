public class Lambda {

        interface Somar {
            int soma(int a, int b);
        }

        public static void main(String[] args) {

            Somar s = (a, b) -> a + b;   // ← AQUI ESTÁ A SUA LAMBDA

            System.out.println("Soma: " + s.soma(2, 3));  // 5

            // não é fácil não viu kkkkkk
        }

}

