import java.util.Scanner;

public class AreaBola {
public static void main(String[] args){

Scanner sc = new Scanner(System.in);

double raio;
double area;

System.out.print("Digite o valor de raio");
raio = sc.nextDouble();

area = 4 * Math.PI * Math.pow(raio, 2);

}
    
}
