/**
 * @autor: Julian Andres Garcia Galeano
 * @fecha: 11/1072024
 * @descripcion: Juego numero secreto 
 */

 /*
Un mago junior ha elegido un número secreto. Lo ha escondido en una variable llamada numeroSecreto.
Quiere que todos los que ejecutan su programa jueguen el juego Adivina el número secreto, y adivina qué 
número ha elegido para ellos. ¡Quienes no adivinen el número quedarán atrapados en un ciclo sin fin para
siempre! Desafortunadamente, él no sabe cómo completar el pseudocódigo.
Tu tarea es ayudar al mago a completar el pseudocódigo en el editor de tal manera que el pseudocódigo:
Pedirá al usuario que ingrese un número entero.
Utilizará un ciclo while.
Comprobará si el número ingresado por el usuario es el mismo que el número escogido por le mago.
Si el número elegido pro el usuario es diferente al número secreto del mago, el usuario debería ver
el mensaje
"¡Ja, ja ja! ¡Estás atrapado en mi, ciclo!" y se le solicitará que ingrese un número nuevamente. 
Si el número ingresado por el usuario coincide con el número escogido por el mago, el número debe 
imprimirse en la pantalla, y el mago debe decir las siguientes palabras: "¡Bien hecho, muggle! Eres 
libre ahora"

Definir numerosecreto, num Como Entero;
Escribir "+=================================+;
Escribir "| ¡Bienvenido a mi juego, muggle! |" 
Escribir "|Introduce un número entero       |";
Escribir "| y adivina qué número he elegido |";
Escribir "| para ti.                        |";
Escribir "|Entonces,                        |" ;
Escribir "|¿Cuál es el número secreto?      |" ;
Escribir "+==================================+";
// Continuar con el pseudocódigo para ayudar
// a nuestro mago.
¡El mago está contando contigo! No lo decepciones
  */
import java.util.Random;
import java.util.Scanner;
public class NumeroSecreto {
    public static void main(String[] args) {
        int inumeroSecretoJAGG = (int) (Math.random() * 100);
        int inumeroUsuarioJAGG;
        Scanner scJAGG; 
        int vidas = 3;

        scJAGG = new Scanner(System.in);

        while(vidas > 0){
            System.out.println("+==================================+");
            System.out.println("| ¡Bienvenido a mi juego, muggle! |");
            System.out.println("|Introduce un número entero       |");
            System.out.println("| y adivina qué número he elegido |");
            System.out.println("| para ti.                        |");
            System.out.println("|Entonces,                        |");
            System.out.println("|¿Cuál es el número secreto?      |");
            System.out.println("+==================================+");
            System.out.println("Ingrese un numero del 1 - 10000");
            System.out.println("Introduce un número entero: ");
            inumeroUsuarioJAGG = scJAGG.nextInt();
            if (inumeroSecretoJAGG != inumeroUsuarioJAGG) {
                if (inumeroSecretoJAGG > inumeroUsuarioJAGG) {
                    System.out.println("El numero es mayor al que pusiste");
                }else{
                    System.out.println("El numero es menor al que pusiste");
                }
                vidas = vidas-1;
                System.out.printf("¡Ja, ja ja! ¡Estás atrapado en mi, ciclo!, te quedan %d vidas\n", vidas);
                System.out.println("Introduce un número entero: ");
                
            }if (inumeroSecretoJAGG == inumeroUsuarioJAGG){
                System.out.println("¡Bien hecho, muggle! Eres libre ahora");
                vidas = 0;
            }

        }

    }
}
