package com.cem.finalfx;

import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        // --- Logo ---
        ImageView logo = new ImageView();
        InputStream in = getClass().getResourceAsStream("/logo.png");
        if (in != null) {
            logo.setImage(new Image(in));
            logo.setPreserveRatio(true);
            logo.setSmooth(true);
            logo.setFitHeight(108);
        }

        // --- Title pill (logo yanında, ortalı) ---
        Label title = new Label("Employment Application");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font(26));
        StackPane titlePill = new StackPane(title);
        titlePill.setStyle("-fx-background-color:#000; -fx-background-radius:8; -fx-padding:8 18;");
        HBox header = new HBox(16, logo, titlePill);
        header.setAlignment(Pos.CENTER);

        // --- Fields ---
        TextField fullName = new TextField(); fullName.setPromptText("John Smith");
        TextField address  = new TextField(); address.setPromptText("Street, City");
        TextField contact  = new TextField(); contact.setPromptText("10 digits");
        TextField email    = new TextField(); email.setPromptText("name@example.com");
        ComboBox<String> education = new ComboBox<>();
        education.getItems().addAll("Masters", "Bachelors", "College Diploma");

        ToggleGroup gender = new ToggleGroup();
        RadioButton male = new RadioButton("Male"); male.setToggleGroup(gender);
        RadioButton female = new RadioButton("Female"); female.setToggleGroup(gender);
        RadioButton other = new RadioButton("Other"); other.setToggleGroup(gender);

        DatePicker dateAvailable = new DatePicker(); dateAvailable.setEditable(false);
        TextField desiredPosition = new TextField();
        TextField salary = new TextField(); salary.setPromptText("e.g., 12345678.50");

        ToggleGroup legal = new ToggleGroup();
        RadioButton legalYes = new RadioButton("Yes"); legalYes.setToggleGroup(legal);
        RadioButton legalNo  = new RadioButton("No");  legalNo.setToggleGroup(legal);

        ToggleGroup relatives = new ToggleGroup();
        RadioButton relYes = new RadioButton("Yes"); relYes.setToggleGroup(relatives);
        RadioButton relNo  = new RadioButton("No");  relNo.setToggleGroup(relatives);

        TextArea explain = new TextArea(); explain.setPrefRowCount(2);

        // --- Signature (beyaz zemin + çerçeve) ---
        Label sigLabel = new Label("Applicant's Signature:");
        Canvas signCanvas = new Canvas(420, 140);
        StackPane sigPane = new StackPane(signCanvas);
        sigPane.setStyle("-fx-background-color:white; -fx-border-color:#bfbfbf; -fx-border-radius:6; -fx-background-radius:6;");
        sigPane.setPadding(new Insets(8));
        GraphicsContext gc = signCanvas.getGraphicsContext2D();
        gc.setLineWidth(2.0);
        gc.setStroke(Color.BLACK);
        signCanvas.setOnMousePressed(e -> { gc.beginPath(); gc.moveTo(e.getX(), e.getY()); gc.stroke(); });
        signCanvas.setOnMouseDragged(e -> { gc.lineTo(e.getX(), e.getY()); gc.stroke(); });
        Button clearSig = new Button("Clear Signature");
        clearSig.setOnAction(ev -> gc.clearRect(0, 0, signCanvas.getWidth(), signCanvas.getHeight()));

        Label error = new Label(); error.setStyle("-fx-text-fill: red; -fx-font-size: 12;");
        Button submit = new Button("Submit");

        // --- Grid ---
        GridPane g = new GridPane();
        g.setPadding(new Insets(24));
        g.setHgap(16); g.setVgap(10);
        g.setAlignment(Pos.TOP_LEFT);
        ColumnConstraints c0 = new ColumnConstraints(); c0.setPrefWidth(160);
        ColumnConstraints c1 = new ColumnConstraints(); c1.setPrefWidth(260);
        ColumnConstraints c2 = new ColumnConstraints(); c2.setPrefWidth(160);
        ColumnConstraints c3 = new ColumnConstraints(); c3.setPrefWidth(260);
        g.getColumnConstraints().addAll(c0, c1, c2, c3);

        g.add(header, 0, 0, 4, 1); GridPane.setHalignment(header, HPos.CENTER);

        Label secPersonal = section("Personal Information");
        g.add(secPersonal, 0, 1, 4, 1);

        int r = 2;
        g.add(new Label("Full Name:"), 0, r); g.add(fullName, 1, r, 3, 1); r++;
        g.add(new Label("Current Address:"), 0, r); g.add(address, 1, r, 3, 1); r++;
        g.add(new Label("Contact Number:"), 0, r); g.add(contact, 1, r);
        g.add(new Label("Email Address:"), 2, r);  g.add(email, 3, r); r++;
        g.add(new Label("Highest Educational\nAttainment:"), 0, r); g.add(education, 1, r);
        g.add(new Label("Gender"), 2, r); g.add(new HBox(12, male, female, other), 3, r); r++;

        Label secElig = section("Employment Eligibility");
        g.add(secElig, 0, r++, 4, 1);
        g.add(new Label("Date Available:"), 0, r); g.add(dateAvailable, 1, r);
        g.add(new Label("Desired Position:"), 2, r); g.add(desiredPosition, 3, r); r++;
        g.add(new Label("Desired Salary:"), 0, r); g.add(salary, 1, r, 3, 1); r++;
        g.add(new Label("Are you legally authorized to work in the country?"), 0, r, 2, 1);
        g.add(new HBox(16, legalYes, legalNo), 2, r, 2, 1); r++;
        g.add(new Label("Do you have relatives working for our company?"), 0, r, 2, 1);
        g.add(new HBox(16, relYes, relNo), 2, r, 2, 1); r++;
        g.add(new Label("If yes, please explain further"), 0, r);
        g.add(explain, 1, r, 3, 1); r++;

        g.add(sigLabel, 0, r);
        g.add(sigPane, 1, r, 3, 1); r++;
        g.add(clearSig, 1, r); r++;

        Label disclaimer = new Label(
                "By submitting this application, you agree to adhere to company policies and " +
                "provide accurate information throughout the employment process.");
        disclaimer.setWrapText(true);
        disclaimer.setStyle("-fx-border-color:#bfbfbf; -fx-background-color:#f7f7f7; -fx-padding:10;");
        g.add(disclaimer, 0, r, 3, 2);
        g.add(submit, 3, r + 1);
        g.add(error, 0, r + 2, 4, 1);

        // --- Submit: validate + INSERT INTO applications ---
        submit.setOnAction(e -> {
            String err = pickFirstError(
                    Validation.checkFullName(fullName.getText()),
                    Validation.checkContact(contact.getText()),
                    Validation.checkEducation(education.getValue()),
                    Validation.checkDate(dateAvailable.getValue()),
                    Validation.checkSalary(salary.getText())
            );
            if (err != null) { error.setText(err); return; }
            error.setText("");

            String genderStr = gender.getSelectedToggle()==null ? null :
                    ((RadioButton)gender.getSelectedToggle()).getText();
            Boolean authorizedWork = legal.getSelectedToggle()==null ? null : legalYes.isSelected();
            Boolean hasRelatives   = relatives.getSelectedToggle()==null ? null : relYes.isSelected();

            try {
                insertApplicationFlat(
                        fullName.getText().trim(),
                        address.getText().trim(),
                        contact.getText().trim(),
                        email.getText().trim(),
                        education.getValue(),
                        genderStr,
                        dateAvailable.getValue(),
                        desiredPosition.getText().trim(),
                        new BigDecimal(salary.getText().trim()),
                        authorizedWork,
                        hasRelatives,
                        explain.getText().trim()
                );
                new Alert(Alert.AlertType.INFORMATION, "Saved successfully!").showAndWait();
                clearForm(fullName, address, contact, email, education, gender,
                        dateAvailable, desiredPosition, salary, legal, relatives, explain, gc, signCanvas);
            } catch (Exception ex) {
                error.setText("DB error: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        stage.setTitle("Final_Summer2025_CemBesli");
        stage.setScene(new Scene(g, 900, 700));
        stage.show();
    }

    private Label section(String text) {
        Label l = new Label(text);
        l.setStyle("-fx-background-color:#111; -fx-text-fill:#fff; -fx-font-weight:bold; -fx-padding:6 10;");
        l.setMaxWidth(Double.MAX_VALUE);
        return l;
    }

    private String pickFirstError(String... msgs) { for (String m : msgs) if (m != null) return m; return null; }

    private void clearForm(TextField fullName, TextField address, TextField contact, TextField email,
                           ComboBox<String> education, ToggleGroup gender,
                           DatePicker dateAvailable, TextField desiredPosition, TextField salary,
                           ToggleGroup legal, ToggleGroup relatives, TextArea explain,
                           GraphicsContext gc, Canvas signCanvas) {
        fullName.clear(); address.clear(); contact.clear(); email.clear();
        education.getSelectionModel().clearSelection();
        if (gender.getSelectedToggle()!=null) gender.getSelectedToggle().setSelected(false);
        dateAvailable.setValue((LocalDate) null);
        desiredPosition.clear(); salary.clear();
        if (legal.getSelectedToggle()!=null) legal.getSelectedToggle().setSelected(false);
        if (relatives.getSelectedToggle()!=null) relatives.getSelectedToggle().setSelected(false);
        explain.clear();
        gc.clearRect(0, 0, signCanvas.getWidth(), signCanvas.getHeight());
    }

    // -- Single-table insert (applications) --
    private void insertApplicationFlat(String fullName,
                                       String currentAddress,
                                       String contactNumber,
                                       String email,
                                       String education,
                                       String gender,
                                       LocalDate dateAvailable,
                                       String desiredPosition,
                                       BigDecimal salary,
                                       Boolean authorizedWork,
                                       Boolean hasRelatives,
                                       String explainMore) throws SQLException {
        String sql = """
            INSERT INTO applications
            (full_name, current_address, contact_number, email, education, gender,
             date_available, desired_position, salary, authorized_work, has_relatives, explain_more)
            VALUES (?,?,?,?,?,?,?,?,?,?,?,?)
            """;
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, fullName);
            ps.setString(2, emptyToNull(currentAddress));
            ps.setString(3, contactNumber);
            ps.setString(4, emptyToNull(email));
            ps.setString(5, education);
            ps.setString(6, emptyToNull(gender));
            ps.setDate(7, java.sql.Date.valueOf(dateAvailable));
            ps.setString(8, emptyToNull(desiredPosition));
            ps.setBigDecimal(9, salary);
            if (authorizedWork == null) ps.setNull(10, java.sql.Types.BOOLEAN); else ps.setBoolean(10, authorizedWork);
            if (hasRelatives == null) ps.setNull(11, java.sql.Types.BOOLEAN); else ps.setBoolean(11, hasRelatives);
            // 12. parametre (EXPLAIN MORE) — önce eksikti
            if (explainMore == null || explainMore.isBlank())
                ps.setNull(12, java.sql.Types.VARCHAR);
            else
                ps.setString(12, explainMore.trim());

            ps.executeUpdate();
        }
    }

    private String emptyToNull(String s) {
        return (s == null || s.isBlank()) ? null : s.trim();
    }

    public static void main(String[] args) { launch(args); }
}
