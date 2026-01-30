/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package decorador;

import java.util.Scanner;

/**
 *
 * @author labesp
 */
public class Decorador {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	int opcion;
	boolean salir=true;
	Bebida cafe= new CafeSimple();
	do{
	    System.out.println("CAFETERIA ESPECITOS");
	    System.out.println("1.Cafe simple");
	    System.out.println("2.AÑADIR");
	    
	    int op= sc.nextInt();
	    switch(op){
		case 1:
		    Bebida Cafe= new CafeSimple();
		    System.out.println(Cafe.getDescripcion()+"$"+Cafe.getCosto());
		    boolean salir2= true;
		    do{
		    System.out.println("1.AGREGAR CREMA DE CANELA");
		    System.out.println("2.Agregar Azucar");
		    System.out.println("3.Agregar Leche");
		    System.out.println("4.Salir");
		    int op1= sc.nextInt();
		    
		    sc.nextLine();
		    switch(op1){
			case 1:
			    Cafe=new Leche(Cafe);
			    System.out.println(Cafe.getDescripcion()+"$"+Cafe.getCosto());
			    break; 
			case 2:
			    Cafe= new Azucar(Cafe);
			    System.out.println(Cafe.getDescripcion()+"$"+Cafe.getCosto());
			    break;
			case 3:
			    Cafe = new Crema(Cafe);
			    System.out.println(Cafe.getDescripcion()+"$"+Cafe.getCosto());
			    break;
			case 4:
			    salir2=false;
			    break;
			default:
			    System.out.println("Opcion invalida");
			}
		    }while(salir2);
		    break;
		case 2:
		    break;
	    }
	    
	    
		
	    
	    
	}while(salir); 
	sc.close();
    }
    
}
