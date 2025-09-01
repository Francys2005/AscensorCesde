package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Sistema de control de ascenso de personas");
        Scanner leerTeclado= new Scanner(System.in);
        //Recibir el peso de 5 usuarios (pesoUsuario)
        Integer pesoUsuario;
        System.out.println("Cual es el peso de los 5 usuarios?");
        pesoUsuario=leerTeclado.nextInt();

        //Recibir la altura sumada de los 5 usuarios (alturaUsuario)
        Integer alturaUsuario;
        System.out.println("Cual es la altura sumada de los 5?");
        alturaUsuario=leerTeclado.nextInt();

        //si el peso sobre pasa los 150 kilos el ascensor nos arranca de los contrario arrancar

        if (pesoUsuario<150){
            System.out.println("sigue tu destino, gracias");
        }else{
            System.out.println("lo siento, no puede seguir");
        }

    }
}