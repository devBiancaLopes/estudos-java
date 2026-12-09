public class Aula3 {
    public static void main(String[] args) {

        //Exercício 1: números de 1 a 10
        System.out.println("Exercício 1");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        //Exercício 2: tabuada
        System.out.println("Exercício 2");
        int numero = 5;
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        //Exercício 3: soma de 1 a 100
        System.out.println("Exercício 3");
        int soma = 0;
        for (int i = 1; i <= 100; i++) {
            soma = soma + i;

        }
        System.out.println("Soma: " + soma);


        //Exercício 4: pares de 1 a 20
        System.out.println("Exercício 4");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}

