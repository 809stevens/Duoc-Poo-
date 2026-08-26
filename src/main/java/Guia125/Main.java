package Guia125;

public class Main {
   public static void main(String[] args){
       Auto ferrari = new Auto("f12", "ferrari", "rojo", 2014, 1000f, "deportivo");

       ferrari.avanzar(40);
       ferrari.restroceder(50);
       ferrari.setAnio(2000);
       System.out.println(ferrari.getAnio());
       System.out.print(ferrari.toString());

   }


}
