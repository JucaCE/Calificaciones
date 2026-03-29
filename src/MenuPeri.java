
import java.util.Scanner;


/**
 *
 * @author Juan Carlos Camarena Elizalde
 */
public class MenuPeri {
    public static void main(String[] args) {
        MenuPeri figura = new MenuPeri();
        int opcion;
        MenuPeri miArea = new MenuPeri();
        System.out.println("Calculo de Perimetro de figuras geometricas regulares\n\n"
        +"Proporciona la opcion deseada: \n\n"
                +"1. Cuadarado. \n"
                +"2. Rectangulo. \n"
                +"3. Circulo. \n"
                +"4. Triangulo. \n");
        
        Scanner teclado = new Scanner(System.in);
        opcion = teclado.nextInt();
        
        switch(opcion){
            case 1: miArea.Cuadrado();
            break;
            
            case 2: miArea.Rectangulo();
            break;
            
            case 3: miArea.Circulo();
            break;
            
            case 4: miArea.Triangulo();
            break;
            
            default:
                System.err.println("Operador inexistente.");                
        }
        
    }

       public void Cuadrado(){
        Scanner teclado = new Scanner(System.in);
        double lado, peri;
        System.out.print("Proporciona el lado del cuadrado: ");
        lado = teclado.nextDouble();
        peri = lado+lado+lado+lado;
        System.out.println("El perimetro del cuadrado de largo " +
                lado+" es: " + peri);
    } // fin método Cuadrado
    
    public void Rectangulo(){
        Scanner teclado = new Scanner(System.in);
        double lado1,lado2, peri;
        System.out.print("Proporciona el largo del rectángulo: ");
        lado1 = teclado.nextDouble();
        System.out.print("Proporciona el ancho del rectángulo: ");
        lado2 = teclado.nextDouble();
        peri = lado1+lado1+lado2+lado2;
        System.out.println("El perimetro del rectángulo de largo " +
                lado1 + " y ancho "+ lado2+" es: " + peri);
    } // fin método Rectangulo   

    public void Triangulo(){
        Scanner teclado= new Scanner(System.in);
        double lado1, lado2, lado3, peri;
        System.out.println("proporciona el valor de lado1: ");
       lado1= teclado.nextDouble();
        System.out.println("proporciona el valor de lado2: ");
       lado2= teclado.nextDouble();
        System.out.println("proporciona el valor de lado3: ");
       lado3= teclado.nextDouble();
        peri = lado1+lado2+lado3;
        System.out.println("El perimetro del triangulo de lados "+lado1+", "+lado2+" y "+lado3+" es: "+peri);
    }
    public void Circulo(){
        Scanner teclado= new Scanner(System.in);
        double radio;
        System.out.print("Proporciona el radio de tu circulo: ");
        radio = teclado.nextDouble();
        double peri = 2 * 3.1416 * radio;
        System.out.println("Perimetro: " + peri);
        }
}

