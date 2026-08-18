import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion = -1;
        while (opcion != 0) {

            System.out.println("Ej1");
            System.out.println("Ej2");
            System.out.println("Ej3");
            System.out.println("Ej4");
            System.out.println("Ej5");
            System.out.println("Ej6");
            System.out.println("Ej7");
            System.out.println("Ej8");
            System.out.println("Ej9");
            System.out.println("Ej10");
            System.out.println("Ej11");
            System.out.println("Ej12");
            System.out.println("Ej13");
            System.out.println("Ej14");
            System.out.println("Ej15");
            System.out.println("Ej16");
            System.out.println("Ej17");
            System.out.println("Ej18");
            System.out.println("Ej19");
            System.out.println("Ej20");
            



            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    Ej1();
                    break;

                case 2:
                    Ej2();
                    break;
                case 3:
                    int N;
                    System.out.println("Ingrese el valor de N");
                    N = entrada.nextInt();
                    int total = Ej3(N);
                    System.out.println(" " + total);

                    break;
                case 4:
                    int A = 3, B = 4, C = 5, D = 6;
                    Ej4(A, B, C, D);
                    break;
                case 5:
                    int K = 5;
                    Ej5(K);
                    break;
                case 6:
                    int J;
                    System.out.println("Ingrese el valor");
                    J = entrada.nextInt();
                    Ej6(J);
                    break;
                case 7:
                    System.out.println("Ingrese la palabra");
                    char caracter = entrada.next().charAt(0);
                    Ej7(caracter);
                    break;
                case 8:
                    int CE;
                    System.out.println("Ingrese el valor ");
                    CE = entrada.nextInt();
                    Ej8(CE);
                    break;
                case 9:
                    Ej9();
                    break;
                case 10:
                    int radio;
                    System.out.println("Ingrese el valor del radio de la circunferencia");
                    radio=entrada.nextInt();
                    Ej10(radio);
                    break;
                case 11:
                    double velocidadMS;
                    int velocidad;
                    System.out.println("Ingrese la velocidad expresada en KM/H");
                    velocidad=entrada.nextInt();
                    velocidadMS=Ej11(velocidad);
                    System.out.println("La velocidad expresada en M/S es:"+velocidadMS);
                    break;
                case 12:
                    double catetoOP;
                    double catetoAD;
                    System.out.println("Ingrese el valor del cateto Opuesto");
                    catetoOP=entrada.nextDouble();
                    System.out.println("Ingrese el valor del cateto Adyacente");
                    catetoAD=entrada.nextDouble();
                    double hipotenusa=Ej12(catetoOP,catetoAD);
                    break;
                case 13:
                    double radio13;
                    System.out.println("Ingrese el valor del radio de la esfera");
                    radio13=entrada.nextDouble();
                    double volumen=Ej13(radio13);
                    System.out.println("El volumen de la esfera es: "+volumen);
                    break;
                case 14:
                    int numero;
                    System.out.println("Ingrese un numero de tres cifras");
                    numero=entrada.nextInt();
                    Ej14(numero);
                    break;
                case 15:
                    System.out.println("Ingrese un numero de 5 cifras");
                    int numero2=entrada.nextInt();
                    Ej15(numero2);
                    break;
                case 16:
                    int horas;
                    int minutos;
                    int segundos;
                    System.out.println("Ingrese las horas");
                    horas=entrada.nextInt();
                    System.out.println("Ingrese los minutos");
                    minutos=entrada.nextInt();
                    System.out.println("Ingrese los segundos");
                    segundos=entrada.nextInt();
                    int flag=Ej16(horas,minutos,segundos);
                    if(flag==1)
                    {
                        System.out.println("La hora es valida");
                    }
                    else
                    {
                        System.out.println("La hora es incorrecta");
                    }
                    break;
                case 17:
                    double nuevoSalario;

                    String nombre;
                    int edad;
                    int salario;
                    System.out.println("Ingrese el nombre de la persona");
                    nombre=entrada.nextLine();
                    System.out.println("Ingrese la edad");
                    edad=entrada.nextInt();
                    System.out.println("Ingrese el salario");
                    salario=entrada.nextInt();
                    nuevoSalario=Ej17(nombre,edad,salario);
                    System.out.println("El salario final del empleado es: "+nuevoSalario);
                    break;
                case 18:
                    double altura;
                    double peso;
                    System.out.println("Ingrese su altura");
                    altura=entrada.nextDouble();
                    System.out.println("Ingrese su peso");
                    peso=entrada.nextDouble();
                    Ej18(altura,peso);
                    break;
                case 19:
                    int arreglo1[]={7,7,9};
                    Ej19(arreglo1);
                    break;
                case 20:
                    int natural=0;
                    int sumaNatural=0;
                    System.out.println("Ingrese un numero natural");
                    natural=entrada.nextInt();
                     sumaNatural=Ej20(natural);
                    System.out.println("La suma del numero: Es de :" +sumaNatural);
                    break;












            }
        }


    }

    static void Ej1() {
        int numN = 10;
        double numA = 5.6;
        char numC = 'a';

        System.out.println(" " + numN + " " + numA + " " + numC);
        System.out.println(" " + (numN + numA));
        System.out.println(" " + (numA - numN));
        System.out.println(" " + (numC - 0));
    }

    static void Ej2() {
        int numX = 5;
        int numY = 2;
        double numN = 2.1;
        double numM = 6.1;

        System.out.println(" " + (numM * numN));
        System.out.println(" " + (numM / numY));
        System.out.println(" " + (numY % numX));

    }

    static int Ej3(int N) {
        return N + (77 - 3) * 2;
    }

    static void Ej4(int A, int B, int C, int D) {
        int aux = B;

        B = C;
        C = A;
        A = D;
        D = aux;

        System.out.println(" " + A + " " + B + " " + C + " " + D);
    }

    static void Ej5(int K) {

        if (K % 2 == 0) {
            System.out.println("El numero es par");
        } else {
            System.out.println("El numero es impar");
        }


    }

    static void Ej6(int J) {
    if(J>0)
    {
        System.out.println("Es positivo");
    }
    else
        System.out.println("Es negativo");

    }
    static void Ej7(char caracter){
        String palabra;
        System.out.println(" "+(caracter-0));
    }
    static void Ej8(int CE)
    {
        if(CE>0)
        {
            System.out.println("Es positivo");
        }
        else
        {
            System.out.println("Es negativo");
        }
        if(CE % 2==0)
        {
            System.out.println("El numero es par");
        }
        else
            System.out.println("El numero es impar");
        if(CE % 5 ==0)
        {
            System.out.println("El numero es multiplo de 5");
        }
        if(CE % 10 == 0)
        {
            System.out.println("El numero es multiplo de 10");
        }
        if(CE >=100)
        {
            System.out.println("El numero es mayor que 100");
        }
        else
        {
            System.out.println("El numero es menor que 100");
        }
    }
    static void Ej9()
    {
        String nombre="Gonza";
        System.out.println("Buenos dias,"+nombre);
    }
    static void Ej10(int radio)
    {
        double area;
        double longitud;
        longitud = 2*Math.PI*radio;
        area = Math.PI*Math.pow(radio,2);
        System.out.println("La longitud de la circunferencia es: "+longitud);
        System.out.println("El area de la circunferencia es: "+area);

    }
    static double Ej11(int velocidad)
    {
        double velocidadMS=velocidad*1000/3600;
        return velocidadMS;

    }
    static double Ej12(double catetoOP, double catetoAD)
    {
        double hipotenusa=(Math.pow(catetoOP,2) + Math.pow(catetoAD,2));
        hipotenusa=Math.sqrt(hipotenusa);
        System.out.println("El valor de hipotenusa es: "+hipotenusa);
        return hipotenusa;
    }
    static double Ej13(double radio13)
    {
        double volumen=(4/3)*Math.PI*Math.pow(radio13,3);
        return volumen;
    }
    static void Ej14(int numero)
    {
        int primera = numero / 100;
        int segunda = (numero % 100) / 10;
        int tercera = numero % 10;

        System.out.println("Primera cifra: " + primera);
        System.out.println("Segunda cifra: " + segunda);
        System.out.println("Tercera cifra: " + tercera);


    }
    static void Ej15(int numero2)
    {
        int pos1 = numero2 / 10000;
        int pos3 = (numero2 % 1000) / 100;
        int pos5 = numero2 % 10;

        System.out.println("Cifra en posición 1: " + pos1);
        System.out.println("Cifra en posición 3: " + pos3);
        System.out.println("Cifra en posición 5: " + pos5);



    }
    static int Ej16(int horas,int minutos,int segundos)
    {
        int flag=0;
        if(horas >=0 && horas <=23 && minutos >=0 && minutos <=59 && segundos >=0 && segundos<=59)
        {
            flag=1;
        }
        return flag;

    }
    static double Ej17(String nombre,int edad,int salario)
    {
        double nuevoSalario=0;
        if(edad<16)
        {
            System.out.println("No tiene edad para trabajar");
        }
        if(edad>=19 && edad<=50)
        {
            nuevoSalario=salario*1.05;
        }
        if(edad>=51 && edad<=60)
        {
            nuevoSalario=salario*1.10;
        }
        if(edad>60)
        {
            nuevoSalario=salario*1.15;
        }
        return nuevoSalario;

    }
    static void Ej18(double altura, double peso)
    {
        double indiceMC;
        indiceMC=peso/(altura*altura);
        if(indiceMC<18.5)
        {
            System.out.println("Se encuentra por debajo del  rango saludable");
        }
        else if(indiceMC >=18.5 && indiceMC<=24.9)
        {
            System.out.println("Se encuentra en un rango saludable");
        }
        else if(indiceMC>=25.0 && indiceMC<=29.9)
        {
            System.out.println("Se encuentra por encima del rango saludable");
        }
        else
        {
            System.out.println("Obesidad");
        }

    }
    static void Ej19(int arreglo[])
    {
        double promedio=0;
        int suma=0;
        for(int i=0;i<arreglo.length;i++)
        {
            suma+=arreglo[i];
        }
        promedio=(double) suma / arreglo.length;

        System.out.println("El promedio del arreglo es"+promedio);

    }
    static int Ej20(int natural)
    {
        int suma=0;
        for(int i=1;i<=natural;i++)
        {
            suma+=i;
        }

        return suma;
    }
}
