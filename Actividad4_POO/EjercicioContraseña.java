package Actividad4_POO;

import java.util.Scanner;

// Excepción para requisitos de formato de contraseña
class ContrasenaInvalidaException extends Exception {
    public ContrasenaInvalidaException(String mensaje) {
        super(mensaje);
    }
}

// Excepción cuando la confirmación no coincide
class ConfirmacionNoCoincideException extends Exception {
    public ConfirmacionNoCoincideException(String mensaje) {
        super(mensaje);
    }
}

class ValidadorContrasena {

    public void validar(String pass1, String pass2)
            throws ContrasenaInvalidaException, ConfirmacionNoCoincideException {

        if (pass1 == null || pass2 == null) {
            throw new ContrasenaInvalidaException("La contraseña no puede ser nula.");
        }
        if (pass1.length() < 8) {
            throw new ContrasenaInvalidaException("La contraseña debe tener al menos 8 caracteres.");
        }
        if (pass1.contains(" ")) {
            throw new ContrasenaInvalidaException("La contraseña no debe contener espacios en blanco.");
        }

        boolean tieneMinuscula = false;
        boolean tieneMayuscula = false;
        boolean tieneNumero = false;
        boolean tieneEspecial = false;

        for (char c : pass1.toCharArray()) {
            if (Character.isLowerCase(c)) {
                tieneMinuscula = true;
            } else if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            } else if (Character.isDigit(c)) {
                tieneNumero = true;
            } else if (!Character.isWhitespace(c)) {
                tieneEspecial = true;
            }
        }

        if (!tieneMinuscula) {
            throw new ContrasenaInvalidaException("Debe incluir al menos una letra minúscula.");
        }
        if (!tieneMayuscula) {
            throw new ContrasenaInvalidaException("Debe incluir al menos una letra mayúscula.");
        }
        if (!tieneNumero) {
            throw new ContrasenaInvalidaException("Debe incluir al menos un número.");
        }
        if (!tieneEspecial) {
            throw new ContrasenaInvalidaException("Debe incluir al menos un carácter especial (ej. @, #, $, %, !).");
        }
        if (!pass1.equals(pass2)) {
            throw new ConfirmacionNoCoincideException("Las dos contraseñas ingresadas no son iguales.");
        }
    }
}

public class EjercicioContraseña {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ValidadorContrasena validador = new ValidadorContrasena();

        try {
            System.out.print("Ingrese la nueva contraseña: ");
            String pass1 = sc.nextLine();

            System.out.print("Confirme la nueva contraseña: ");
            String pass2 = sc.nextLine();

            validador.validar(pass1, pass2);
            System.out.println("Contraseña válida y confirmada correctamente.");

        } catch (ContrasenaInvalidaException | ConfirmacionNoCoincideException e) {
            System.out.println("Error de validación: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
