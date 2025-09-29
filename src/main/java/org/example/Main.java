package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Menbresia SMARTFIT 🏋🏻‍♀️");
        System.out.println("-------------------------");
        //Objetivo:crear un software que permita
        //el ingreso de un usuario con nombre y contraseña
        //que solo permita hasta 3 intentos
        //y si no  logra ingresar correctamente lo bloquee

        //1.simulando los datos de BD
        String nombreGuardadoBD="maye1023";
        String contraseñaGuardadaBD="cattaleya";

        //capturando los datos del usuario:


        //3.comparar si los datos coinciden o no

        //4.contador de opciones(intentos)
        Integer contador=0;
        while (contador<3){
            Scanner leerteclado=new Scanner(System.in);
            System.out.println("1.Digita tu usuario: 🫠");
            String nombreDigitado=leerteclado.nextLine();
            System.out.println("2. Digitu tu contraseña 🔒:");
            String contraseñaDigita=leerteclado.nextLine();
            if(nombreGuardadoBD.equals(nombreDigitado) && contraseñaGuardadaBD.equals(contraseñaDigita)){
                System.out.println("bienvenido");
                break;
            } else{
                System.out.println("lo sentimos no puedes entrar ");
                contador++;
            }

        }
    }
        }


