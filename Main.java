import java.util.Scanner;

class Mahasiswa {
    String nim, nama;
    int nilai;
    String grade;
    boolean lulus;


    void hitungGrade() {
        if (nilai >= 80 && nilai <= 100) {
            grade = "A"; lulus = true;
        } else if (nilai >= 70) {
            grade = "B"; lulus = true;
        } else if (nilai >= 60) {
            grade = "C"; lulus = true;
        } else if (nilai >= 50) {
            grade = "D"; lulus = false;
        } else if (nilai >= 0) {
            grade = "E"; lulus = false;
        } else {
            grade = "Invalid";
        }
    }


    void tampil() {
        System.out.println("NIM : " + nim);
        System.out.println("Nama : " + nama);
        System.out.println("Nilai : " + nilai);
        System.out.println("Grade : " + grade);
        System.out.println("=====================================");
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int n = 4; 
        Mahasiswa[] mhs = new Mahasiswa[n];

        int total = 0;
        int lulus = 0, tidakLulus = 0;
        int countA = 0, countB = 0, countC = 0, countD = 0, countE = 0;

        String namaLulus = "", namaTidakLulus = "";
        String namaA = "", namaB = "", namaC = "", namaD = "", namaE = "";

        for (int i = 0; i < n; i++) {
            mhs[i] = new Mahasiswa();

            System.out.print("Masukkan NIM: ");
            mhs[i].nim = sc.nextLine();

            System.out.print("Masukkan Nama: ");
            mhs[i].nama = sc.nextLine();

            System.out.print("Masukkan Nilai: ");
            mhs[i].nilai = sc.nextInt();
            sc.nextLine();

            if (mhs[i].nilai < 0 || mhs[i].nilai > 100) {
                System.out.println("Input nilai anda salah");
                i--; 
                continue;
            }

            mhs[i].hitungGrade();
            total += mhs[i].nilai;

            if (mhs[i].lulus) {
                lulus++;
                namaLulus += mhs[i].nama + ", ";
            } else {
                tidakLulus++;
                namaTidakLulus += mhs[i].nama + ", ";
            }

            switch (mhs[i].grade) {
                case "A": countA++; namaA += mhs[i].nama + ", "; break;
                case "B": countB++; namaB += mhs[i].nama + ", "; break;
                case "C": countC++; namaC += mhs[i].nama + ", "; break;
                case "D": countD++; namaD += mhs[i].nama + ", "; break;
                case "E": countE++; namaE += mhs[i].nama + ", "; break;
            }
        }

        System.out.println("\n=== DATA MAHASISWA ===");
        for (int i = 0; i < n; i++) {
            mhs[i].tampil();
        }

        double rata = (double) total / n;

        System.out.println("Jumlah Mahasiswa : " + n);
        System.out.println("Jumlah Mahasiswa yg Lulus : " + lulus + " yaitu " + namaLulus);
        System.out.println("Jumlah Mahasiswa yg Tidak Lulus : " + tidakLulus + " yaitu " + namaTidakLulus);
        System.out.println("Jumlah Mahasiswa dengan Nilai A = " + countA + " yaitu " + namaA);
        System.out.println("Jumlah Mahasiswa dengan Nilai B = " + countB + " yaitu " + namaB);
        System.out.println("Jumlah Mahasiswa dengan Nilai C = " + countC + " yaitu " + namaC);
        System.out.println("Jumlah Mahasiswa dengan Nilai D = " + countD + " yaitu " + namaD);
        System.out.println("Jumlah Mahasiswa dengan Nilai E = " + countE + " yaitu " + namaE);
        System.out.println("Rata-rata nilai mahasiswa adalah : " + rata);
    }
}
