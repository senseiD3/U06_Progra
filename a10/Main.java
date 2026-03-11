package a10;

import a10.Maquinaria.Vagones;

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner sc =new Scanner(System.in);
        Vagones v1 = new Vagones(1, 2.8, 1.5, "Tal");
        
        System.out.println(v1);
    }
}
