import java.util.Scanner;

public class Robot {
    String nombre;
    Integer energia;
    Integer ataque;
    Integer reparaciones;
    
    public Robot(String nombre, Integer energia, Integer ataque) {
    this.nombre = nombre;
    this.energia = energia;
    this.ataque = ataque;
    this.reparaciones = 2;
    }

        
        void atacar (Robot otro){
            otro.energia = otro.energia - ataque;

            System.out.println(nombre + " ataco a " + otro.nombre + " y le quito " + ataque + "de daño y lo dejo a " + otro.energia + " de energia");
            
        }
    
        void reparar (){
            if (reparaciones > 0){
                energia = energia + 20;
                reparaciones = reparaciones - 1;
                System.out.println(nombre + " se reparo y ahora tiene " + energia + " de energia y le quedan " + reparaciones + " reparaciones");
            } else {
                System.out.println(nombre + " no tiene reparaciones disponibles");
            }
        }
        void mostrarEstado (){
            System.out.println("El robot " + nombre + " tiene " + energia + " de energia y " + reparaciones + " reparaciones disponibles");

        }
    
    







}
