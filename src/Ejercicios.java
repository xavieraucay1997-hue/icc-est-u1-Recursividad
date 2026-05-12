public class Ejercicios {
    public Ejercicios(){
    }

    public int sumaConsecutivosPasos (int num) {
        System.out.println("El numero es " + num); 

        // Caso base
        if(num == 1)
            return num; 

        int resultadoRecursivo = sumaConsecutivosPasos(num - 1);
        int resultadoOperacion = num + resultadoRecursivo; 

        System.out.println("resultadoOp " + num + " = " + num + " + sumaConsecutivosPasos(" + (num - 1) + ")");

        return resultadoOperacion; 
        //Parte recursiva
        //return num + sumaConsecutivosPasos(num - 1); 
    }

    public int getPotencia(int base, int exponente){
        if (exponente == 1)
            return base;
        return base * getPotencia(base, exponente - 1);
    }

    //suma numero por numero ej 456 suma 4 + 5 + 6 = 15
    public int sumaDigitos(int num){
        //Caso base
        if(num < 10)
            return num;
        //Caso recursivo

        return (num % 10) + sumaDigitos(num / 10); 
    }
    
}
