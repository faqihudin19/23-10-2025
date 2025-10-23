public class soalArray3 {
    public static void main(String[] args) {
        String namaHewan[] = {"IKAN","KUCING","ANJING","BURUNG","ULAR","KELINCI"};
        for (int i = 0; i < namaHewan.length; i++) {
            if (namaHewan[i].length() <=4) {
                System.out.println(namaHewan[i]);
            }
        }
    }
}
