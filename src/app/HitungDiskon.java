package app;

public class HitungDiskon {
    public static double hitungHargaAkhir(double hargaAsli, double diskon, double kupon) {
        double totalDiskon = hargaAsli * (diskon / 100);
        double diskonKupon = hargaAsli * (kupon / 100);
        return hargaAsli - (totalDiskon + diskonKupon);
    }

    public static double hitungPenghematan(double hargaAsli, double hargaAkhir) {
        return hargaAsli - hargaAkhir;
    }
}