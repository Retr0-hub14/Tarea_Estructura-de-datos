package Tarea1;

import java.time.LocalDate;

public class Main {

    //Merge
    public static void mergeSort(Persona[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(Persona[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Persona[] L = new Persona[n1];
        Persona[] R = new Persona[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i].compareTo(R[j]) <= 0) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // busqueda binaria
    public static int binarySearch(Persona[] arr, LocalDate fecha) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            int cmp = arr[mid].getFechaNac().compareTo(fecha);

            if (cmp == 0) return mid;
            else if (cmp < 0) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    // Main
    public static void main(String[] args) {
        Persona[] personas = new Persona[10];

        personas[0] = new Persona("Ana", LocalDate.of(2001, 5, 12));
        personas[1] = new Persona("Luis", LocalDate.of(1998, 3, 23));
        personas[2] = new Persona("Carlos", LocalDate.of(2005, 11, 7));
        personas[3] = new Persona("Marta", LocalDate.of(2000, 1, 30));
        personas[4] = new Persona("Sofía", LocalDate.of(1997, 9, 19));
        personas[5] = new Persona("Jorge", LocalDate.of(2002, 6, 2));
        personas[6] = new Persona("Elena", LocalDate.of(2003, 8, 15));
        personas[7] = new Persona("Pedro", LocalDate.of(1999, 12, 1));
        personas[8] = new Persona("Lucía", LocalDate.of(2004, 4, 25));
        personas[9] = new Persona("Raúl", LocalDate.of(1996, 7, 10));

        // Ordenar con Merge Sort
        mergeSort(personas, 0, personas.length - 1);

        System.out.println("Personas ordenadas por fecha de nacimiento:");
        for (Persona p : personas) {
            System.out.println(p);
        }

        // Buscar con busqueda binaria
        LocalDate fechaBuscada = LocalDate.of(2000, 1, 30);
        int index = binarySearch(personas, fechaBuscada);

        if (index != -1) {
            System.out.println("\nEncontrado: " + personas[index]);
        } else {
            System.out.println("\nNo se encontró a la persona con fecha " + fechaBuscada);
        }
    }
}