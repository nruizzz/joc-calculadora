import java.util.Scanner; //YAAAAAA

public class condcalculadora {
    
public static void main(String[] args) {
        
try (Scanner llegir = new Scanner(System.in)) {

System.out.print("Posa el primer número: ");
double num1 = llegir.nextDouble();

System.out.print("Posa el segon número: ");
double num2 = llegir.nextDouble();

System.out.println("Quina operació vols que es realitzi: 1.suma, 2.resta, 3.multiplicacio o 4.divisio?: ");
int operacio = llegir.nextInt();


double resultat = 0;


switch (operacio) {
    case 1:
    resultat = num1 + num2;
    break;

    case 2:
    resultat = num1 - num2;
    break;

    case 3:
    resultat = num1 * num2;
    break;

    case 4:
    resultat = num1 / num2;
    break;

    default:
    System.out.println("Número invàlid");
    return; //Perque quan doni aquest error, s'aturi i no faci el càlcul.
}

    System.out.println("Resultat de la operació: " + resultat);

llegir.close();

}
}
}