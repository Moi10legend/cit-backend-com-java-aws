import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int option = -1;
        while(option != 0){
            System.out.println("Escolha a opção para realizar o cálculo: ");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("0 - Sair");
            option = scanner.nextInt();
            scanner.nextLine();
            switch(option){
                case 1:
                    System.out.println("Digite os valores da operação entre vírgulas: ");
                    String textWithNumbers = scanner.nextLine();
                    double result = Calculadora.sum(textWithNumbers);
                    System.out.printf("O resultado da soma foi: %s \n\n", result);
                    break;
                case 2:
                    System.out.println("Digite os valores da operação entre vírgulas: ");
                    textWithNumbers = scanner.nextLine();
                    result = Calculadora.subtraction(textWithNumbers);
                    System.out.printf("O resultado da subtração foi: %s\n\n", result);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }

        scanner.close();
    }

    public static double subtraction(String textWithNumbers){
        double[] values = parseStringToDoubles(textWithNumbers);
        double finalValue = values[0];
        for(int i = 1; i < values.length; i++){
            finalValue -= values[i];
        }

        return finalValue;
    }

    public static double sum(String textWithNumbers){
        double[] values = parseStringToDoubles(textWithNumbers);
        double finalValue = values[0];
        for(int i = 1; i < values.length; i++){
            finalValue += values[i];
        }

        return finalValue;
    }


    public static double[] parseStringToDoubles(String textWithNumbers){
        String[] stringValues = textWithNumbers.split(",");
        double[] values = new double[stringValues.length];
        for(int i = 0; i < values.length; i++){
            values[i] = Double.parseDouble(stringValues[i]);
        }

        return values;
    }
}
