public class merek extends kendaraan {
    String namaMerek;

    public void setMerek(String namaMerek) {
        this.namaMerek = namaMerek;
    }

    public void tampilkanMerek() {
        System.out.println("Merek: " + namaMerek);
    }
}