import java.util.Scanner;

// receber um número e retornar se ele é par ou ímpar.


public class ParImpar{

    public static void main(String[] args){
    Scanner scan = new Scanner(System.in);

System.out.printf("Digite um número inteiro: ");
    int num1 = scan.nextInt();

    if(num1%2==0){
        System.out.print("O número é par!");
    }
    else{
        System.out.print("O número é ímpar!");
    }



}}