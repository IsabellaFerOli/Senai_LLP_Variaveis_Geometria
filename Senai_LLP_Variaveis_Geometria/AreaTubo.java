import java.util.Scanner;

public class AreaTubo {
public static void main(String[] args){

Scanner sc = new Scanner(System.in);

double raio;
double altura;
double areaT;
double areaL;
double areaB;

System.out.print("Digite o valor de raio");
raio = sc.nextDouble();
System.out.print("Digite o valor de altura");
altura = sc.nextDouble();

areaL = 2 * Math.PI * raio * altura;
areaB = Math.PI * Math.poe(raio, 2);

areaT = areaL + 2 * areaB;

System.out.println("A area do cilindro é: " + areaT);

}

}