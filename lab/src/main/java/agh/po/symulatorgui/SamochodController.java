package agh.po.symulatorgui;

import agh.po.symulator.Samochod;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import agh.po.symulator.Komponent;
import javafx.scene.control.Alert;import agh.po.symulator.Pozycja;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

public class SamochodController
{
    private Samochod samochod;
    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    @FXML private TextField modelTextField;
    @FXML private TextField nrRejestTextField;
    @FXML private TextField wagaTextField;
    @FXML private TextField predkoscTextField;
    @FXML private TextField stanTextField;
    @FXML private Button wlaczButton;
    @FXML private Button wylaczButton;

    @FXML private TextField skrzyniaNazwaTextField;
    @FXML private TextField skrzyniaCenaTextField;
    @FXML private TextField skrzyniaWagaTextField;
    @FXML private TextField biegTextField;
    @FXML private Button zwiekszBiegButton;
    @FXML private Button zmniejszBiegButton;

    @FXML private TextField silnikNazwaTextField;
    @FXML private TextField silnikCenaTextField;
    @FXML private TextField silnikWagaTextField;
    @FXML private TextField obrotyTextField;
    @FXML private Button dodajGazuButton;
    @FXML private Button ZmniejszGazButton;

    @FXML private TextField sprzegloNazwaTextField;
    @FXML private TextField sprzegloCenaTextField;
    @FXML private TextField sprzegloWagaTextField;
    @FXML private TextField sprzegloStanTextField;
    @FXML private Button wcisnijButton;
    @FXML private Button zwolnijButton;

    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button dodajNowyButton;
    @FXML private Button usunButton;
    @FXML private Pane mapaPane;
    @FXML private ImageView carImageView;
    @FXML
    // FXML samochod
    private void onWlaczButton()
    {
        System.out.println("wlacz");
        samochod.wlacz();
        refresh(); 
    }
    @FXML
    private void onWylaczButton()
    {
        System.out.println("wylacz");
        samochod.wylacz();
        refresh(); 
    }
    // FXML skrzynia
    @FXML
    private void onZwiekszBiegButton()
    {
        System.out.println("zwieksz bieg");
        try
        {
            samochod.getSkrzynia().zwiekszBieg();
        }
        catch (Exception e)
        {
            pokazBlad(e.getMessage());
        }
        refresh(); 
    }
    @FXML
    private void onZmniejszBiegButton()
    {
        System.out.println("zmniejsz bieg");
        try
        {
            samochod.getSkrzynia().zmniejszBieg();
        }
        catch (Exception e)
        {
            pokazBlad(e.getMessage());
        }
        refresh(); 
    }
    // FXML silnik
    @FXML
    private void onDodajGazuButton()
    {
        System.out.println("dodaj gazu");
        samochod.getSilnik().zwiekszObroty500();
        refresh(); 
    }

    @FXML
    private void onZmniejszGazButton()
    {
        System.out.println("Zmniejsz gaz");
        samochod.getSilnik().zmniejszObroty500();
        refresh(); 
    }
    // FXML sprzeglo
    @FXML
    private void onWcisnijButton()
    {
        System.out.println("wcisnij sprzeglo");
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        refresh(); 
    }

    @FXML
    private void onZwolnijButton()
    {
        System.out.println("zwolnij sprzeglo");
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        refresh(); 
    }

    @FXML
    private void onUsunButton()
    {
        if (samochod == null)          // nie ma czego usuwac
        {
            return;
        }

        samochody.remove(samochod);

        if (samochody.isEmpty())       // usunelismy ostatni
        {
            samochod = null;
        }
        else
        {
            carComboBox.getSelectionModel().selectFirst();
            samochod = carComboBox.getSelectionModel().getSelectedItem();
        }
        refresh();
    }
    private void pokazKomponent(Komponent k, TextField nazwa, TextField cena, TextField waga)
    {
        nazwa.setText(k.getNazwa());
        cena.setText(String.valueOf(k.getCena()));
        waga.setText(String.valueOf(k.getWaga()));
    }
    private void pokazBlad(String wiadomosc)
    {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    private void refresh()
    {
        boolean brak = (samochod == null);

        for (Button b : List.of(wlaczButton, wylaczButton, zwiekszBiegButton, zmniejszBiegButton,
                dodajGazuButton, ZmniejszGazButton, wcisnijButton, zwolnijButton, usunButton))
        {
            b.setDisable(brak);
        }

        if (brak)
        {
            for (TextField t : List.of(modelTextField, nrRejestTextField, wagaTextField, predkoscTextField,
                    stanTextField, skrzyniaNazwaTextField, skrzyniaCenaTextField, skrzyniaWagaTextField,
                    biegTextField, silnikNazwaTextField, silnikCenaTextField, silnikWagaTextField,
                    obrotyTextField, sprzegloNazwaTextField, sprzegloCenaTextField, sprzegloWagaTextField,
                    sprzegloStanTextField))
            {
                t.setText("");
            }
            carImageView.setVisible(false);
            return;
        }
        carImageView.setVisible(true);
        modelTextField.setText(samochod.getModel());
        nrRejestTextField.setText(samochod.getNrRejest());
        wagaTextField.setText(String.valueOf(samochod.getWaga()));
        predkoscTextField.setText(String.valueOf(samochod.getAktPredkosc()));
        stanTextField.setText(samochod.isWlaczony() ? "Włączony" : "Wyłączony");

        pokazKomponent(samochod.getSkrzynia(), skrzyniaNazwaTextField, skrzyniaCenaTextField, skrzyniaWagaTextField);
        biegTextField.setText(String.valueOf(samochod.getSkrzynia().getAktBieg()));

        pokazKomponent(samochod.getSilnik(), silnikNazwaTextField, silnikCenaTextField, silnikWagaTextField);
        obrotyTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));

        pokazKomponent(samochod.getSkrzynia().getSprzeglo(), sprzegloNazwaTextField, sprzegloCenaTextField, sprzegloWagaTextField);
        sprzegloStanTextField.setText(samochod.getSkrzynia().getSprzeglo().isWcisniete() ? "Wciśnięte" : "Zwolnione");

        carImageView.setTranslateX(samochod.getAktPozycja().getX());
        carImageView.setTranslateY(samochod.getAktPozycja().getY());
    }
    @FXML
    public void initialize()
    {
        // samochodziki
        samochody.add(new Samochod("KR 12345", "Fiat", 120,
                new Silnik("V8", 200, 5000, 6000),
                new SkrzyniaBiegow("ZF", 50, 3000, 5, new Sprzeglo("Sachs", 10, 800)),
                new Pozycja(0, 0)));

        samochody.add(new Samochod("KR 67890", "Audi", 200,
                new Silnik("V6", 180, 8000, 7000),
                new SkrzyniaBiegow("Tiptronic", 60, 4000, 6, new Sprzeglo("Valeo", 12, 900)),
                new Pozycja(200, 100)));

        samochody.add(new Samochod("KR 55555", "BMW", 250,
                new Silnik("R6", 190, 9000, 7500),
                new SkrzyniaBiegow("Getrag", 55, 4500, 6, new Sprzeglo("LuK", 11, 850)),
                new Pozycja(400, 250)));

        // lista -> ComboBox, wybieramy pierwszy
        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();

        // wybor innego samochodu z listy -> zmieniamy aktywny i odswiezamy okno
        carComboBox.setOnAction(event ->
        {
            samochod = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });
        refresh();
    }
}