import java.util.Scanner;

public class Main{

    private final static Scanner scanner = new Scanner(System.in);

    private final static petMachine petMachine = new petMachine();

    public static void main(String[] args){
        scanner.useDelimiter("\\n");
        var option = -1;

        do {
            System.out.println("===Escolha umda das opções.===");
            System.out.println("1- Dar banho em PET.");
            System.out.println("2- Abastecer máquina com água.");
            System.out.println("3. Abastecer a máquina com shampoo.");
            System.out.println("4- Verificar a água da máquina.");
            System.out.println("5- Verificar o shampoo da máquina.");
            System.out.println("6- Verificar se há pet banhando.");
            System.out.println("7- Colocar PET na máquina.");
            System.out.println("8. Retirar PET da máquina");
            System.out.println("9. Limpar a máquina.");
            System.out.println("0. Sair.");
            option = scanner.nextInt();

            switch (option){
                case 0 -> System.exit(0);
                case 1 -> petMachine.takeShower();
                case 2 -> setWater();
                case 3 -> setShampoo();
                case 4 -> VerifyWater();
                case 5 -> VerifyShampoo();
                case 6 -> checkIfHasPetInMachine();
                case 7 -> setPetInPetMachine();
                case 8 -> getPetFromMachine();
                case 9 -> petMachine.wash();
                default -> System.out.println("ERRO: Opção inválida.");
            }

        } while (option != 0);

    }

    private static void setWater(){
        System.out.println("Tentando colocar água na máquina.");
        petMachine.addWater();
    }

    private static void setShampoo(){
        System.out.println("Tentando colocar shampoo na máquina.");
        petMachine.addShampoo();
    }

    private static void VerifyWater() {
        var amout = petMachine.getWater();
        System.out.println("A máquina está no momento com " + amout + " litros de água" );
    }

    private static void VerifyShampoo() {
        var amout = petMachine.getShampoo();
        System.out.println("A máquina está no momento com " + amout + " litros de shampoo" );
    }

    private static void checkIfHasPetInMachine() {
        var hasPet = petMachine.hasPet();
        System.out.println(hasPet ? "Tem Pet na máquina." : "Não tem Pet na máquina.");
    }

    private static void setPetInPetMachine(){
        var name ="";
        while (name == null || name.isEmpty()) {
            System.out.println("Informe o nome do Pet:");
            name = scanner.next();
        }
        var pet = new pet(name);
        petMachine.setPet(pet);
    }

    private static void getPetFromMachine(){
        petMachine.removePet();
    }

}