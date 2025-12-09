import javax.swing.SwingWorker;

public class GlownyController {

    private UzytkownikModel model;
    private GlownyView view;

    public GlownyController(UzytkownikModel model, GlownyView view) {
        this.model = model;
        this.view = view;


        view.getLoginButton().addActionListener(e -> rozpocznijLogowanie());
    }

    public void rozpocznijLogowanie() {

        String login = view.getLoginField().getText();
        String haslo = new String(view.getHasloField().getPassword());



        new SwingWorker<Boolean, Void>() {

            @Override
            protected Boolean doInBackground() throws Exception {




                view.getLoginButton().setEnabled(false);
                view.ustawStatus("Trwa weryfikacja danych");




                return model.walidujLogowanie(login, haslo);
            }

            @Override
            protected void done() {

                try {
                    boolean poprawne = get();

                    if (poprawne){
                        view.ustawStatus("Logowanie poprawnie!");
                    }
                    else {
                        view.ustawStatus("Błędny login lub hasło!");
                    }

                }
                catch (Exception e){
                    view.ustawStatus("Błąd: " + e.getMessage());
                }

                // Ponowne włączenie przycisku
                view.getLoginButton().setEnabled(true);
            }


        }.execute();
    }


}


