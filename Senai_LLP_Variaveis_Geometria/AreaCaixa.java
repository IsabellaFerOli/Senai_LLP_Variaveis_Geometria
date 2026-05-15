import java.util.Scanner;

public class AreaCaixa; {
public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

double comprimento;
double altura;
double largura;
double area;

System.out.print("Digite o valor de comprimento");
comprimento = sc.nextDouble();
System.out.print("Digite o valor de largura");
largura = sc.nextDouble();
System.out.print("Digite o valor de altura");
altura = sc.nextDouble();

area = 2 * ((comprimento*largura) + (comprimento*altura) + (largura*altura));

System.out.println("A área da Caixa é: " + area);

}

}

