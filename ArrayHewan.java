public class ArrayHewan {
    public static void main(String[] args) {
        String namaHewan []= {"Kucing", "Anjing", "Sapi", "Kambing", "Domba"}

        System.out.println("List Nama Hewan: ");
        for (int i = 0; i < namaHewan.length; i++) {
            if (namaHewan[i].length() > 4)
        System.out.println(i + 1) + ". " + namaHewan[i];}
    }
}
