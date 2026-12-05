import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class session02_btvn4 {
    public static void main(String[] args) {
        // Tao may nhap
        Scanner sc = new Scanner(System.in);

        // Khai bao bien
        int age = 0;

        // Su dung vong lap do-while
        do{
            System.out.println("Nhap tuoi cua ban: ");

            // Kiem tra nguoi dung co nhap so nguyen ko
            if(sc.hasNextInt()){
                age = sc.nextInt();
                if(age <= 0){
                    System.out.println("vui long nhap vao mot so nguyen va lon hon 0");
                }
            }else{
                System.out.println("vui long nhap vao mot so nguyen va lon hon 0");
                sc.next();
            }
        }while (age <= 0);

        // Hien thi tuoi cua nguoi dung
        System.out.printf("Tuoi cua ban la %d%n", age);

        // Dong may nhap
        sc.close();

    }
}