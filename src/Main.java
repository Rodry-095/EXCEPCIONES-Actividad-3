public class Main {

    public static void main() {

        // PARTE A: conversión implícita

        byte b = 10;
        short s = b;
        int i = s;
        long l = i;
        float f = l;
        double d = f;

        System.out.println("---Conversión implícita---");
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);

        //PARTE B: casting explícito

        double numero = 45.89;
        float flotante = (float) numero;
        int entero = (int) numero;
        short corto = (short) numero;
        byte pequeño = (byte) numero;

        System.out.println("\n---Casting explícito---");
        System.out.println("double: " + numero);
        System.out.println("float: " + flotante);
        System.out.println("int: " + entero);
        System.out.println("short: " + corto);
        System.out.println("byte: " + pequeño);

        //PARTE C: conversión con Strings

        String textoInt = "2024";
        String textoDouble = "98.6";
        String textoBoolean = "false";

        int numeroInt = Integer.parseInt(textoInt);
        double numeroDouble = Double.parseDouble(textoDouble);
        boolean valorBoolean = Boolean.parseBoolean(textoBoolean);

        System.out.println("\n---String a tipos de datos---");
        System.out.println(numeroInt);
        System.out.println(numeroDouble);
        System.out.println(valorBoolean);

        String str1 = String.valueOf(numeroInt);
        String str2 = Double.toString(numeroDouble);
        String str3 = Boolean.toString(valorBoolean);

        System.out.println("\n---Tipos de datos a String---");
        System.out.println(str1);
        System.out.println(str2);
        System.out.println(str3);

        //PARTE D: casting de objetos

        Animal animal = new Perro();
        if (animal instanceof Perro) {
            Perro perro = (Perro) animal;
            perro.ladrar();

        }
    }
}
