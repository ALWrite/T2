public class GajiKaryawan {

    public static void main(String[] args) {

        // Input data karyawan dan jam lembur
        var golongan = "B";
        var jamLembur = 5;

        double gajiPokok = 0;
        double gajiLembur = 0;
        double totalGaji;

        // Menentukan gaji pokok berdasarkan golongan
        if (golongan == "A") {
            gajiPokok = 5_000_000;
        } else if (golongan == "B") {
            gajiPokok = 6_500_000;
        } else if (golongan == "C") {
            gajiPokok = 9_500_000;
        } else {
            System.out.println("Golongan tidak valid!");
            return;
        }

        // Menghitung gaji lembur berdasarkan jam lembur
        if (jamLembur == 1) {
            gajiLembur = 0.30 * gajiPokok;
        } else if (jamLembur == 2) {
            gajiLembur = 0.32 * gajiPokok;
        } else if (jamLembur == 3) {
            gajiLembur = 0.34 * gajiPokok;
        } else if (jamLembur == 4) {
            gajiLembur = 0.36 * gajiPokok;
        } else if (jamLembur >= 5) {
            gajiLembur = 0.38 * gajiPokok;
        } else {
            gajiLembur = 0;
        }

        // Menghitung total penghasilan
        totalGaji = gajiPokok + gajiLembur;

        // Output
        System.out.println("===== Total Gaji =====");
        System.out.println("Total Gaji     : Rp " + totalGaji);
    }
}
