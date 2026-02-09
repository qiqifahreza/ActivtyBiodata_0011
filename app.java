import java.util.Scanner;

public class app{

    public static void main(String[] args) {
        Scanner myOBJ = new Scanner(System.in);
        
        String nama, kota, provinsi, hobi;
        int umur, nim, alaspp, panjangpp, luaspp;

        System.out.println("Hello World");
        
        System.out.println("masukan nama: ");
        nama = myOBJ.nextLine();

        System.out.println("masukan kota: "); 
        kota = myOBJ.nextLine();

        System.out.println("masukan provinsi: ");
        provinsi = myOBJ.nextLine();

        System.out.println("masukan hobi: ");
        hobi = myOBJ.nextLine();
        
        System.out.println("masukkan umur: ");
        umur = myOBJ.nextInt();

        System.out.println("masukkan NIM: ");
        nim = myOBJ.nextInt();

        System.out.println("masukkan lebar persegi panjang: ");
        panjangpp = myOBJ.nextInt();

        System.out.println("masukkan alas persegi poanjang: ");
        alaspp = myOBJ.nextInt();

        luaspp = alaspp * panjangpp;

        System.out.println("Nama: "+nama);
        System.out.println("Kota: "+kota);
        System.out.println("Provinsi: "+provinsi);
        System.out.println("hobi: "+hobi);
        System.out.println("umur: "+umur );
        System.out.println("nim: "+nim);
        System.out.println("perhitungan luas persegi panjang dari:"+alaspp+panjangpp+"="+luaspp);

        myOBJ.close();
    }
}