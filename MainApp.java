public class MainApp {

    public static void main(String[] args) {

        HeroDAO dao = new HeroDAO();

        // UPDATE
        dao.updateLevel(1, 100);

        // DELETE
        dao.hapusHero(2);

        // READ ulang
        dao.tampilkanHero();
    }
}