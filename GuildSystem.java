import java.io.*;
import java.util.ArrayList;

public class GuildSystem {

    static final String FILE_NAME = "guild_data.dat";

    public static void main(String[] args) {

        ArrayList<Member> members = new ArrayList<>();
        members.add(new Member("M001", "Jerry lim"));
        members.add(new Member("M002", "Siti Rahayu"));
        members.add(new Member("M003", "Budi Santoso"));

        try (FileOutputStream fos = new FileOutputStream(FILE_NAME);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(members);
            System.out.println("Data guild berhasil disave ke " + FILE_NAME);

        } catch (IOException e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }

        try (FileInputStream fis = new FileInputStream(FILE_NAME);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            // Downcasting ArrayList: hasil readObject() bertipe Object,
            // maka kita cast secara eksplisit menjadi ArrayList<Member>
            @SuppressWarnings("unchecked")
            ArrayList<Member> loadedMembers = (ArrayList<Member>) ois.readObject(); // Downcasting ArrayList

            System.out.println("\nDaftar Member Guild (dari hasil Load):");
            System.out.println("==========================================");

            for (Member m : loadedMembers) {
                System.out.println("ID: " + m.id + " | Nama: " + m.nama);
            }

            System.out.println("==========================================");
            System.out.println("Total member dimuat: " + loadedMembers.size());

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Gagal memuat data: " + e.getMessage());
        }
    }
}
