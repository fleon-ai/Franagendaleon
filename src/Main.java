import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean arturo = true;
        int[] ids = new int[100];
        String[] noms = new String[100];
        int contaornom = 0;
        int contaorid = 0;
        int numid = 1;

        while (arturo) {
            System.out.println("Benvinguts a l'ordre del dia, trieu una opció:");
            System.out.println("1. Crea un contacte nou.");
            System.out.println("2. Cerca contactes existents.");
            System.out.println("3. Actualitza un contacte existent.");
            System.out.println("4. Suprimeix un contacte existent.");
            System.out.println("5. Sortir.");
            System.out.println(" ");
            System.out.println("Escogeix una opció");

            String opcion = sc.next();

            if (opcion.equals("1")) {
                System.out.println("Quin es el nom del nou contacte?");
                String nom = sc.next();
                noms[contaornom] = nom;
                ids[contaorid] = numid;
                System.out.println("S'ha creat el contacte " + nom + " amb ID " + numid);
                numid++;
                contaornom++;
                contaorid++;
            }
            else if (opcion.equals("2")) {
                System.out.println("Com vols veure els contactes?");
                System.out.println("A. Tots els contactes de cop");
                System.out.println("B. Escogir un contacte per ID");
                String aob = sc.next();

                if (aob.equals("a")) {
                    for (int i = 0; i < ids.length; i++) {
                        if (ids[i] != 0) {
                            System.out.println("ID " + ids[i] + " - " + noms[i]);
                        }

                    }
                }
                else if (aob.equals("A")) {
                    for (int i = 0; i < ids.length; i++) {
                        if (ids[i] != 0) {
                            System.out.println("ID " + ids[i] + " - " + noms[i]);
                        }

                    }
                }
                else if (aob.equals("b")) {
                    System.out.println("Escriu la ID de l'usuari que vulguis cercar:");
                    int buscacionID = Integer.parseInt(sc.next());
                    boolean trobat = false;
                    for (int i = 0; i < ids.length; i++) {
                        if (ids[i] == buscacionID) {
                            System.out.println("ID " + ids[i] + " - " + noms[i]);
                            trobat = true;
                            break;
                        }
                    }

                }

            }
            else if (opcion.equals("3")) {
                System.out.println("Has escollit l’opció que permet actualitzar un contacte existent");
            }
            else if (opcion.equals("4")) {
                System.out.println("Has escollit l’opció que permet suprimir un contacte existent");
            }
            else if (opcion.equals("5")) {
                System.out.println("Has escollit l’opció que et fa sortir de l'agenda");
                break;
            }
            else {
                System.out.println("No s'ha entes la comanda");
            }
        }
    }
}