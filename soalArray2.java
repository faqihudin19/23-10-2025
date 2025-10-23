public class soalArray2 {
    public static void main(String[] args) {
        String mataPelajaran[] = new String[6];
        mataPelajaran[0] = "Matematika";
        mataPelajaran[1] = "Bahasa Indonesia";
        mataPelajaran[2] = "Bahasa Inggris";
        mataPelajaran[3] = "Ilmu Pengetahuan Alam";
        mataPelajaran[4] = "Ilmu Pengetahuan Sosial";
        mataPelajaran[5] = "Pendidikan Pancasila dan Kewarganegaraan";
        for (int i = 0; i < mataPelajaran.length; i++) {
            System.out.println("" + (i+1) + "." + mataPelajaran[i]);
        }
    }
}
