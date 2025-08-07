package tugas;
public class TabunganAyu {
    public static void main(String[] args) {
        int totalTabungan = 0;

        // Perulangan 30 hari
        for (int hari = 1; hari <= 30; hari++) {
            int tabunganHariIni = hari * 1000;
            totalTabungan += tabunganHariIni;

            // Tampilkan tabungan per hari
            System.out.println("Hari ke-" + hari + ": Rp" + tabunganHariIni);
        }

        // Tampilkan total setelah 30 hari
        System.out.println("\nTotal tabungan Ayu selama 30 hari: Rp" + totalTabungan);
    }
}