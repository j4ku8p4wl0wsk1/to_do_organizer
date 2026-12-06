package pl.app.todo.gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

// Importy Twoich klas logiki
import pl.app.todo.logic.MenedzerZadan;
import pl.app.todo.model.Zadanie;
import pl.app.todo.model.Kategoria;
import pl.app.todo.model.Priorytet;
import pl.app.todo.model.ElementHarmonogramu;

public class OknoGlowneFX extends Application {
    
    private MenedzerZadan menedzer;
    private TextArea obszarListy;

    // init() uruchamia się przed startem okna – to idealne miejsce na logikę
    @Override
    public void init() {
        menedzer = new MenedzerZadan();
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Menedżer Zadań - JavaFX");

        // 1. Panel górny (siatka na formularz)
        GridPane panelWprowadzania = new GridPane();
        panelWprowadzania.setPadding(new Insets(10));
        panelWprowadzania.setHgap(10); // Odstępy poziome
        panelWprowadzania.setVgap(10); // Odstępy pionowe

        Label lblTytul = new Label("Tytuł zadania:");
        TextField poleTytul = new TextField();
        
        Label lblKat = new Label("Kategoria (np. Dom):");
        TextField poleKategoria = new TextField();
        
        Button przyciskDodaj = new Button("Dodaj do Menedżera");

        panelWprowadzania.add(lblTytul, 0, 0);
        panelWprowadzania.add(poleTytul, 1, 0);
        panelWprowadzania.add(lblKat, 0, 1);
        panelWprowadzania.add(poleKategoria, 1, 1);
        panelWprowadzania.add(przyciskDodaj, 1, 2);

        // 2. Obszar wyświetlania listy na środku
        obszarListy = new TextArea();
        obszarListy.setEditable(false);
        obszarListy.setStyle("-fx-font-family: 'Monospaced';"); // Proste stylowanie CSS

        // 3. Akcja przycisku
        przyciskDodaj.setOnAction(event -> {
            String tytul = poleTytul.getText().trim();
            String kategoriaNazwa = poleKategoria.getText().trim();

            if (!tytul.isEmpty() && !kategoriaNazwa.isEmpty()) {
                Kategoria kat = new Kategoria(kategoriaNazwa);
                Zadanie noweZadanie = new Zadanie(tytul, kat, Priorytet.SREDNI);
                
                menedzer.dodajElement(noweZadanie);
                odswiezWidokListy();
                
                poleTytul.clear();
                poleKategoria.clear();
            } else {
                // Wyświetlanie okienka błędu w JavaFX
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Błąd walidacji");
                alert.setHeaderText(null);
                alert.setContentText("Wypełnij wszystkie pola!");
                alert.showAndWait();
            }
        });

        // 4. Składanie głównego okna (BorderPane pozwala układać elementy góra/dół/środek)
        BorderPane root = new BorderPane();
        root.setTop(panelWprowadzania);
        root.setCenter(obszarListy);
        BorderPane.setMargin(obszarListy, new Insets(10));

        // Tworzymy "Scenę" (zawartość) i umieszczamy na "Scenie głównej" (oknie)
        Scene scene = new Scene(root, 500, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void odswiezWidokListy() {
        obszarListy.clear();
        for (ElementHarmonogramu element : menedzer.pobierzWszystkie()) {
            obszarListy.appendText("[ID: " + element.getId() + "] " + element.getTytul() + "\n");
        }
    }

    public static void main(String[] args) {
        launch(args); // Metoda z JavaFX, która uruchamia całą aplikację
    }
}