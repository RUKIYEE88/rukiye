package _06_AtmHesabi;

import java.util.Scanner;

public class AtmHesabi {
    public static void main(String[] args) {

        /*
          - Bakiye görüntüleme için ---> 1
          - para çekmek için --->2
          - farklı hesaba parayatırmak için ---> 3
          - uygulamadan çıkmak için ---> q tuşuna basınız...
         */

        String islemSecenekleri = "Bakiye görüntülemek için 1 i tuşlayınız" +
                "\nPara çekmek için 2 yi tuşlayınız" + "\npara yatırmak için 3 ü tuşlayınız" +
                "\nUygulamadan çıkmak için q tuşlayınız";

        int cekilenPara;
        int yatanPara;


        Scanner oku = new Scanner(System.in);

        double rukiyeBakiye = 4975;
        String kullaniciRukiye = "rukiyeba";
        String rukiyeSifre = "4567";

        double ayseBakiye = 3465;
        String kullaniciAyse = "ayseco";
        String ayseSifre = "9876";

        System.out.println("***  ATM ye Hoşgeldiniz  ***");
        System.out.println("Lütfen bilgilernizi giriniz");

        System.out.print("Kullanıcı adınız=");
        String kullaniciAdi = oku.nextLine();
        System.out.print("Şifreniz=");
        String sifre = oku.nextLine();


        if (kullaniciAdi.equals("rukiyeba") && sifre.equals("4567")) {
            System.out.println("Rukiye Bakaçhan hesabına giriş yapıldı");
            System.out.println();
            System.out.println(islemSecenekleri);
            System.out.print("lütfen bir seçim yapınız=");
            String secim= oku.nextLine();

            switch (secim) {
                case "1" :
                    System.out.println("Bakiyeniz=" + rukiyeBakiye);
                    break;
                case "2" :
                    System.out.print("çekmek istediğiniz tutar=");
                    cekilenPara = oku.nextInt();
                    if (rukiyeBakiye >= cekilenPara)
                        System.out.println("kalan bakiye=" + (rukiyeBakiye - cekilenPara));
                    else
                        System.out.println("Bakiyeniz yetersizdir");
                    break;

                case "3" :
                    System.out.print("yatırmak istediğiniz tutarı giriniz=");
                    yatanPara = oku.nextInt();
                    System.out.println("güncel bakiyeniz=" + rukiyeBakiye + yatanPara);
                    break;

                case "q":
                    System.out.println("ÇIKIŞ YAPTINIZ");
                    break;
            }

        } else if (kullaniciAdi.equals("ayseco") && sifre.equals("9876")) {
            System.out.println("Ayşe coşar hesabına giriş yapıldı");
            System.out.println(islemSecenekleri);
            System.out.print("lütfen bir seçim yapınız=");
            String secim= oku.nextLine();

            switch (secim) {
                case "1" :
                    System.out.println("Bakiyeniz=" + ayseBakiye);
                    break;
                case "2":
                    System.out.print("çekmek istediğiniz tutar=");
                    cekilenPara = oku.nextInt();
                    if (ayseBakiye >= cekilenPara)
                        System.out.println("kalan bakiye=" + (ayseBakiye - cekilenPara));
                    else
                        System.out.println("Bakiyeniz yetersizdir");
                    break;

                case "3":
                    System.out.print("yatırmak istediğiniz tutarı giriniz=");
                    yatanPara = oku.nextInt();
                    System.out.println("güncel bakiyeniz=" + ayseBakiye + yatanPara);
                    break;

                case "q":
                    System.out.println("ÇIKIŞ YAPTINIZ");
                    break;
            }


        } else
            System.out.println("Kullanıcı adınız veya şifreniz hatalıdır");

    }
}