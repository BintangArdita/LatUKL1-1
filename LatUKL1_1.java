import java.util.Scanner;

public class LatUKL1_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan berat paket ");
        double berat = input.nextDouble();
        System.out.println("Masukkan jarak tempuh KM");
        double jarak = input.nextDouble();
        System.out.println("Masukkan lebar paket CM");
        double lebar = input.nextDouble();
        System.out.println("Masukkan panjang paket CM");
        double panjang = input.nextDouble();
        System.out.println("Masukkan tinggi paket CM");
        double tinggi = input.nextDouble();

        double volume = lebar*panjang*tinggi;

        double biayaperKG;
        if (jarak < 10){
         biayaperKG = 4250;
        } else {
         biayaperKG = 6000;
        
    
        }

        double total = berat*biayaperKG;

        if (volume > 100) {
            total += 50000;
        } else {
            biayaperKG = 0;
        }
        System.out.println("===BIAYA PENGIRIMAN===");
        System.out.println("Berat "+berat+"KG");
        System.out.println("Jarak "+jarak+"KM");
        System.out.println("Lebar paket "+lebar+"CM");
        System.out.println("Panjang paket "+panjang+"CM");
        System.out.println("Tinggi paket "+tinggi+"CM");
        System.out.println("total "+total);

    }
    
}
