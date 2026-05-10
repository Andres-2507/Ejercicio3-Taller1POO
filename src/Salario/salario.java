package Salario;


public class salario{
    public static int hallarSalarioBruto (int horas, int valHora){
        return horas * valHora;
    }
    public static double hallarRetencion (int salarioBruto){
        return (salarioBruto *12.5)/100; 
    }
    public static double hallarSalarioNeto (double retencion, int salarioBruto){
        return salarioBruto - retencion;
    }
    public static void main (String[] args){
        int horas = 48;
        int valHora = 5000;
        int salarioBruto = hallarSalarioBruto (horas, valHora);
        double retencion = hallarRetencion (salarioBruto);
        double salarioNeto = hallarSalarioNeto (retencion, salarioBruto);
        
        System.out.println("El salario bruto es: "+ salarioBruto);
        System.out.println("La retención del 12,5% es de: "+ retencion);
        System.out.println("El salario neto es: "+ salarioNeto);
    }
}