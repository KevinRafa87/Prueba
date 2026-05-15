package metodoCalculadora;
import java.util.Scanner;

public class Calculadora {
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Bienvenido a la calculadora");
		
		Scanner sc= new Scanner(System.in);
		
		String op;
		do {
		
			Menu(sc);
			System.out.println("Desea realizar otra operacion? (si/no)");
			 op=sc.next().toLowerCase();
		}while(op.equals("si"));

	}
	public static void Menu(Scanner sc) {

		Calculadora cal= new Calculadora();
		System.out.println("Menu");
		System.out.println("1. Suma");
		System.out.println("2. Resta");
		System.out.println("3. Multiplicacion");
		System.out.println("4. Division");
		System.out.println("5. Salir");
		System.out.println("Digitar el nombre de la oporacion del menú");
		String op=sc.next().toLowerCase();
		switch(op) {
		case "suma":
			System.out.println("Digitar el primer numero");
			double numero1=sc.nextDouble();
			System.out.println("Digitar el segundo numero");
			double numero2=sc.nextDouble();
			double resultadoSuma;
		    resultadoSuma=cal.Suma(numero1, numero2);
			System.out.println("El resultado de la suma es:"+resultadoSuma);
			break;
		case "resta":
			System.out.println("Digitar el primer numero");
			double num1=sc.nextDouble();
			System.out.println("Digitar el segundo numero");
			double num2=sc.nextDouble();
			double resultadoResta;
		    resultadoResta=cal.Resta(num1, num2);
			System.out.println("El resultado de la resta es:"+resultadoResta);
			break;
		case "multiplicacion":
			System.out.println("Digitar el primer numero");
			double nume1=sc.nextDouble();
			System.out.println("Digitar el segundo numero");
			double nume2=sc.nextDouble();
			cal.Multiplicacion(nume1, nume2);
			break;
		case "division":
			System.out.println("Digitar el primer numero");
			double numer1=sc.nextDouble();
			System.out.println("Digitar el segundo numero");
			double numer2=sc.nextDouble();
			cal.Dividir(numer1, numer2);
			break;
		default:
			System.out.println("Opcion no valida");
			break;
		}
		

		
	}
	public double Suma(double a, double b) {
		 double resultado= a+b;
		return resultado;
	}
	public double Resta(double a, double b) {
		double resultado= a-b;
		return resultado;
	}
	public void Multiplicacion(double a, double b ) {
		double resultado=a*b;
		System.out.println("El resultado de la multiplicacion es:"+resultado);
	}
	
	public void Dividir(double a, double b) {
	double resultado=0;
	if(b==0) {
		System.out.println("La division no se puede realizar");
	}else {
		resultado=a/b;
		System.out.println("La division es:"+ resultado);
	}
	
	}
}
