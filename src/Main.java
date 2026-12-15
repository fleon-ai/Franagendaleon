import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] ids = new int[100];
        String[] noms = new String[100];

        boolean arturo = true;

        while (arturo) {
            System.out.println("Benvinguts a l'ordre del dia, trieu una opció:");
            System.out.println("1. Crea un contacte nou.");
            System.out.println("2. Cerca contactes existents.");
            System.out.println("3. Actualitza un contacte existent.");
            System.out.println("4. Suprimeix un contacte existent.");
            System.out.println("5. Sortir.");
            System.out.println(" ");
            System.out.println("Escogeix una opció");

            String opcion = sc.nextLine();

            if (opcion.equals("1")) {
                System.out.println("Nom del contacte?");
                String nom = sc.nextLine();

                // 1. Primera posició lliure (ids[i] == 0 vol dir buit)
                int posicio = -1;
                for (int i = 0; i < ids.length; i++) {
                    if (ids[i] == 0) {
                        posicio = i;
                        break;
                    }
                }

                if (posicio == -1) {
                    System.out.println("L'agenda està plena.");
                } else {
                    // 2. Següent ID lliure (el més petit que no s'està usant)
                    int nouId = 1;
                    boolean usat = true;
                    while (usat) {
                        usat = false;
                        for (int i = 0; i < ids.length; i++) {
                            if (ids[i] == nouId) {
                                usat = true;
                                nouId++;
                                break;
                            }
                        }
                    }

                    // 3. Guardar a la mateixa columna en els dos arrays
                    ids[posicio] = nouId;
                    noms[posicio] = nom;

                    // 4. Mostrar el contacte creat
                    System.out.println("Contacte creat: ID " + nouId + " - " + nom);
                }
            }
            else if (opcion.equals("2")) {
                System.out.println("Com vols mostrar els contactes?");
                System.out.println("a. Mostrar tots els contactes");
                System.out.println("b. Mostrar només un contacte");
                String opcio = sc.nextLine();

                if (opcio.equals("a")) {
                    boolean haycontactoseñores = false;
                    for (int i = 0; i < ids.length; i++) {
                        if (ids[i] != 0) {
                            System.out.println("ID " + ids[i] + "." + noms[i] + ".");
                            haycontactoseñores = true;
                        }
                    }
                    if (!haycontactoseñores) {
                        System.out.println("L'agenda esta buida.");
                    }
                }
                else if (opcio.equals("b")) {
                    System.out.println("Introdueix ID del contacte:");
                    int idBuscat = Integer.parseInt(sc.nextLine());

                    boolean trobat = false;
                    for (int i = 0; i < ids.length; i++) {
                        if (ids[i] == idBuscat) {
                            System.out.println("ID " + ids[i] + "." + noms[i] + ".");
                            trobat = true;
                            break;
                        }
                    }

                    if (!trobat) {
                        System.out.println("No existeix cap contacte amb aquest ID.");
                    }
                }
                else {
                    System.out.println("No s'ha entes la comanda");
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