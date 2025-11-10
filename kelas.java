
import java.util.Scanner;

class segitiga {

    int alas;
    int b;
    int c;
    int tinggi;
    int hasil;

    void setsegitiga (int a, int b, int c, int t, int h){
        this.alas = a;
        this.b = b;
        this.c = c;
        this.tinggi = t;
        this.hasil = h; 
    }
    int lssegitiga (){
        hasil = (tinggi * alas)/2;
        return hasil;
    }
    int klgsegitiga (){
        hasil = alas + b + c;
        return hasil;
    }
    
}
class persegi {
    
    int a;
    int b;
    int hasil;

    void setpersegi (int sisia, int sisib, int h1){
        this.a = sisia;
        this.b = sisib;
        this.hasil = h1;
    }
    int lspersegi (){
        hasil = a * b;
        return hasil;
    }
    int klgpersegi(){
        hasil = (a+b)*2;
        return hasil;
    }
}
class lingkaran {

    Double r;
    Double hasil;

    void setlingkaran (Double ru){
        r = ru;
    }

    Double lslingkaran (){
        this.hasil = 2*Math.PI*r;
        return hasil;
        
    }
    Double klglingkaran (){
        this.hasil = Math.PI * r * r;
        return hasil;
    }
}






public class kelas {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        segitiga nidSegitiga = new segitiga();

        System.out.println("Masukan alas segitiga");
        int a = input.nextInt();
        System.out.println("Masukan sisi b");
        int b = input.nextInt();
        System.out.println("Masukan sisi c");
        int c = input.nextInt();
        System.out.println("Masukan tinggi segitiga");
        int t = input.nextInt();

        int h = 0;
        
        nidSegitiga.setsegitiga(a, b, c, t, h);
    
        persegi nidPersegi = new persegi();

        System.out.println("Masukan sisi a");
        int sisia = input.nextInt();
        System.out.println("Masukan sisi b");
        int sisib = input.nextInt();

        int h1 = 0;
        nidPersegi.setpersegi(sisia, sisib, h1);

        lingkaran nidLingkaran = new lingkaran();

        System.out.println("Masukan jari-jari (r)");
        Double ru = input.nextDouble();

        nidLingkaran.setlingkaran(ru);


        int out1 = nidSegitiga.lssegitiga();
        System.out.println("\nSegitiga dengan alas "+a+ ", tingginya "+b+", sisi B nya "+c+", sisi C nya "+t);
        System.out.println("Luas segitiga nya adalah : "+out1);

        int out2 = nidSegitiga.klgsegitiga();
        System.out.println("keliling segitiga nya adalah : "+out2);

        int out3 = nidPersegi.lspersegi();
        System.out.println("\nPersegi dengan sisi A "+ sisia + " dan sisi B "+sisib);
        System.out.println("Luas persegi nya adalah : "+out3);

        int out4 = nidPersegi.klgpersegi();
        System.out.println("keliling persegi nya adalah : "+out4);
        
        Double out5 = nidLingkaran.lslingkaran(); 
        System.out.println("\nLingkaran dengan jari-jari "+ ru);
        System.out.printf("Luas lingkaran nya adalah : %.2f%n",out5);

        Double out6 = nidLingkaran.klglingkaran();
        System.out.printf("keliling lingkaran nya adalah : %.2f%n",out6);
    }
}
