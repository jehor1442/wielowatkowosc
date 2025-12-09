public class UzytkownikModel {

    public boolean walidujLogowanie(String user, String pass) {
        try {
            // Symulacja połączenia z bazą danych
            Thread.sleep(2500);
        } catch (InterruptedException e) {}

        // Symulacja poprawnych danych logowania
        return user.equals("admin") && pass.equals("haslo123");
    }

}





