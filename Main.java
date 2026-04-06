import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukan tipe kendaraan (mobil/motor): ");
        String tipe = scanner.nextLine().toLowerCase();

        kendaraan kendaraan;

        switch (tipe) {
            case "mobil":
                mobil mobil = new mobil();
                mobil.setTipe("Mobil");
                mobil.info();
                kendaraan = mobil;
                break;

            case "motor":
                motor motor = new motor();
                motor.setTipe("Motor");
                motor.info();
                kendaraan = motor;
                break;

            default:
                System.out.println("Tipe tidak valid!");
                return;
        }

        // Input merek dan model
        model model = new model();
        model.setTipe(kendaraan.tipe);

        System.out.print("Masukkan merek: ");
        String merek = scanner.nextLine();
        model.setMerek(merek);

        System.out.print("Masukkan model: ");
        String modelNama = scanner.nextLine();
        model.setModel(modelNama);

        System.out.println("\n=== Data Kendaraan ===");
        model.tampilkanTipe();
        model.tampilkanMerek();
        model.tampilkanModel();
    }
}