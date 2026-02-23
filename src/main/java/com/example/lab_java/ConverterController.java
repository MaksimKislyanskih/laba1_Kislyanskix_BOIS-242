package com.example.lab_java;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;

public class ConverterController implements Initializable {

    @FXML
    private TextField pole;

    @FXML
    private ComboBox<String> otkyda;

    @FXML
    private ComboBox<String> kyda;

    @FXML
    private Label rez;

    @FXML
    private Button btn;

    private ConverterModel m;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        m = new ConverterModel();

        otkyda.getItems().add("px");
        otkyda.getItems().add("dpi");
        otkyda.getItems().add("cm");

        kyda.getItems().add("px");
        kyda.getItems().add("dpi");
        kyda.getItems().add("cm");

        otkyda.setValue("px");
        kyda.setValue("cm");
    }

    @FXML
    private void go() {
        try {
            String t = pole.getText();
            if (t.equals("")) {
                rez.setText("error");
                return;
            }

            double x = Double.parseDouble(t);
            String a = otkyda.getValue();
            String b = kyda.getValue();

            double r = m.convert(x, a, b);

            rez.setText(r + " " + b);

        } catch (Exception e) {
            rez.setText("error");
        }
    }
}