import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String nombreUsuario = "";
        int edad = 0;
        double saldoCuenta = 0;
        boolean esPremium;

        Scanner validarPerfilUsuario = new Scanner(System.in);

        System.out.println("Dame tu nombre: ");
        nombreUsuario = validarPerfilUsuario.nextLine();

        System.out.println("Dame tu edad: ");
        edad = validarPerfilUsuario.nextInt();
        validarPerfilUsuario.nextLine();

        System.out.println("Dame tu saldo: ");
        saldoCuenta = validarPerfilUsuario.nextDouble();
        validarPerfilUsuario.nextLine();

        System.out.println("Es premium?  true/false: ");
        esPremium = validarPerfilUsuario.nextBoolean();
        validarPerfilUsuario.nextLine();

        boolean accesoExclusivo = edad >= 18 && esPremium == true;
        System.out.println("Tiene acceso exclusivo?: " + accesoExclusivo);

        boolean calificaPromo = saldoCuenta > 1000 || edad < 25;
        System.out.println("Califica para la promo?: " + calificaPromo);

        boolean perfilIncompleto = saldoCuenta == 0 || (!nombreUsuario.equals("invitado"));
        System.out.println("Su perfil esta completo?: " + perfilIncompleto);

        boolean perfilActivoTotal = perfilIncompleto == true && (accesoExclusivo == true || calificaPromo == true);
        System.out.println("Tienes el perfil activo?:" + perfilActivoTotal);





    }
}