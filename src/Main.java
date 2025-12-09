


public class Main {


    public static void main(String[] args) {
        UzytkownikModel model = new UzytkownikModel();

        GlownyView view = new GlownyView();

        GlownyController controller = new GlownyController(model, view);


        view.setVisible(true);
    }


}


