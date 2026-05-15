import java.util.Scanner;

public class Arearetangulo{

public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

double area;
double base;
double altura;


System.out.print("Digite o valor da base");
base = sc.nextDouble();
System.out.print("Digite o valor da altura");
altura = sc.nextDouble();

area = base * altura;

System.out.println("A área do retângulo é: " + area);

    }

}