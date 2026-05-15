import java.util.Scanner;

public class AreaTriangulo{
public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

double base;
double altura;
double area;

System.out.print("Digite o valor da base");
base = sc.nextDouble();
System.out.print("Digite o valor de altura");
altura = sc.nextDouble();

area = (base * altura) / 2;

System.out.printf("A área do triangulo é: " + area);

}
}