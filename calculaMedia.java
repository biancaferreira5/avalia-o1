import Java.utill.Scanner;

public class calculaMedia {
    public static void main(String[] args) {
        double[] notas = new double[8];
        Scanner entrada = new Scanner(System.in)

        for(int x=1,x<=8,x++){ 
            System.out.println("digite a nota "+x+":");
            notas[x]=entrada.nextdouble();
     }
     //calculo médias bimestrais 
     double bim1=(notas[1]+notas[2])/2;
     double bim2=(notas[3]+notas[4])/2;
     double bim3=(notas[5]+notas[6])/2;
     double bim4=(notas[7]+notas[8])/2;

     //Cálculos médias semestrais
     double sem1=(bim1+bim2)/2;
     double sem2=(bim3+bim4)/2;

     //Cálculo média final
     double mediaFinal=(sem1+sem2)/2;

     System.out.println("______________________________");
     System.out.println("1º bimestre: %.1f%n"+bim1);
     System.out.println("2º bimestre: %.1f%n"+bim2);
     System.out.println("3º bimestre: %.1f%n"+bim3);
     System.out.println("4º binestre: %.1f%n"+bim4);
     System.out.println("______________________________");
     System.out.println("1º semestre: %.1f%n"+sem1);
     System.out.println("2º semestre: %.1f%n"+sem2);
     System.out.println("______________________________");
     entrada.close();

      
     
     
     }
}
