import java.util.Scanner; 

public class AreaPiramide {
public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

double areaBase;
double altura;
double areaTotal;
double lado;

System.out.print("Digite o valor do lado");
lado = sc.nextDouble();
System.out.print("Digite o valor da altura");
altura = sc.nextDouble();

areaBase = lado * lado;

areaTotal = (areaBase * altura) / 3;

}

}