import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите возраст: ");
        String ageInput = scanner.nextLine();

        try {
            AgeValidator.checkAge(ageInput);
            System.out.println("Возраст принят!");
        } catch (InvalidAgeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

class InvalidAgeException extends Exception {

    public InvalidAgeException(String message) {
        super(message);
    }
}

class AgeValidator {

    public static void checkAge(String age)
            throws InvalidAgeException {

        if (age == null || age.isEmpty()) {
            throw new InvalidAgeException(
                    "Возраст не может быть пустым"
            );
        }

        if (!age.matches("\\d+")) {
            throw new InvalidAgeException(
                    "Возраст должен содержать только цифры"
            );
        }

        int value = Integer.parseInt(age);

        if (value < 1 || value > 120) {
            throw new InvalidAgeException(
                    "Возраст должен быть от 1 до 120"
            );
        }
    }
}