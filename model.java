public class model extends merek {
    String namaModel;

    public void setModel(String namaModel) {
        this.namaModel = namaModel;
    }

    public void tampilkanModel() {
        System.out.println("Model: " + namaModel);
    }
}