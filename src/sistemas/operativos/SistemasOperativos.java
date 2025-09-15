/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemas.operativos;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class SistemasOperativos {

    //Se declaran variables
    static int tam, cont, opt; //tam almacena el tamaño de la lista, cont es para saber cuantos hay y opt guarda la opcion del menu
    //Lista es donde se guaradarn
    static String[] lista;

    public SistemasOperativos(int tam) {
        this.tam = tam;
        //Inicia el tamaño que se ha elegido
        lista = new String[tam];
        //Empieza en 0, porque esta vacia
        cont = 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //Pide el tamaño
        System.out.println("Ingresa el tamano: ");
        int t = sc.nextInt();
        String p = "";

        //Se crea un objeto con el tamaño dado
        SistemasOperativos so = new SistemasOperativos(t);

        do {
            //Opciones del menu
            System.out.println("1 - Agregar");
            System.out.println("2 - Eliminar");
            System.out.println("3 - Editar");
            System.out.println("4 - Mostrar");
            System.out.println("5 - Salir");
            System.out.print("Opcion: ");

            opt = sc.nextInt();

            switch (opt) {
                //Para el caso de agregar
                case 1:
                    //Si la lista esta llena no se agregan mas
                    if (cont >= tam) {
                        System.out.println("La lista esta llena, no se pueden agregar mas elementos.");
                    } else {
                        //Y si no esta llena se agrega la palabra
                        System.out.print("Valor: ");
                        p = sc.next();
                        agregar(p);
                    }
                    break;

                //Para el caso de eliminar
                case 2:
                    //Elimina el primero de la lista
                    eliminar();
                    break;

                //Para el caso de editar
                case 3:
                    //Verifica si hay elementos para editar
                    if (cont == 0) {
                        System.out.println("No hay elementos para editar");
                    } else {
                        //Si si hay elementos para editar, pregunta que posicion se quiere editar
                        System.out.print("Posicion a editar (0-" + (cont - 1) + "): ");
                        int pos = sc.nextInt();
                        //Si no esta esa posicion
                        if (pos < 0 || pos >= cont) {
                            System.out.println("Posicion invalida");
                        } else {
                            //Pide nuevo valor y lo reemplaza
                            System.out.print("Nuevo valor: ");
                            p = sc.next();
                            editar(pos, p);
                        }
                    }
                    break;

                 //Para el caso de mostrar
                case 4:
                    //Muestra los elementos ingresos
                    mostrar();
                    break;

                case 5:
                    //Sale del programa
                    System.out.println("Es todo, adios, saliendo");
                    break;

                default:
                    System.out.println("Opcion invalida.");
                    break;
            }
        } while (opt != 5);
    }

    public static void agregar(String p) {
        //Inserta el valor p en la posicion cont
        lista[cont] = p;
        System.out.println("Dato agregado: " + p + " en pos: " + cont);
        //Incrementa el contador
        cont++;
    }

    public static void eliminar() {
        //Si esta vacia dice que no hay elementos para eliminar
        if (cont == 0) {
            System.out.println("No hay elementos para eliminar");
            return;
        }
        //Si si hay elimina el primer elemento ingresado
        System.out.println("Dato eliminado: " + lista[0]);
        // Recorrer los elementos una posicion hacia arriba
        for (int i = 0; i < cont - 1; i++) {
            lista[i] = lista[i + 1];
        }
        //Reduce contador
        cont--;
    }

    public static void editar(int pos, String p) {
        //Reemplaza el valor en la posicion pos con el nuevo valor p
        lista[pos] = p;
        System.out.println("Dato editado en posicion " + pos + ": " + p);
    }

    public static void mostrar() {
        //Si no hay elementos dice que esta vacia
        if (cont == 0) {
            System.out.println("La lista  esta vacia");
            return;
        }
        //Si si hay muestra los elementos
        System.out.println("\nElementos en la lista: ");
        for (int i = 0; i < cont; i++) {
            System.out.println(i + " -> " + lista[i]);
        }
    }
}

