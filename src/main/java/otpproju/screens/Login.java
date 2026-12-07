package otpproju.screens;

import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import otpproju.model.User;
import otpproju.repository.UserRepository;
import otpproju.service.UserService;
import otpproju.config.I18n;
import javafx.geometry.NodeOrientation;
import java.util.Locale;
import java.util.function.BiConsumer;

// Displays the login screen and handles user authentication.
// Successful login redirects the user to their dashboard.
public class Login {
    private final UserService userService;
    private final BiConsumer<User, Stage> onLoginSuccess;

    public Login() {
        this(
                new UserService(new UserRepository()),
                (user, stage) -> new UserPage(user).show(stage)
        );
    }

    // visible for testing
    Login(UserService userService, BiConsumer<User, Stage> onLoginSuccess) {
        this.userService = userService;
        this.onLoginSuccess = onLoginSuccess;
    }

    // Builds and displays the login form, including input fields,
    // login validation, and navigation to registration.
    public void show(Stage stage) {

        Label appTitle = new Label();
        appTitle.textProperty().bind(I18n.bind("app.title"));
        appTitle.getStyleClass().add("app-title");

        ComboBox<Locale> languageSelector = new ComboBox<>();
        languageSelector.setId("login-language-selector");
        languageSelector.getItems().setAll(I18n.getSupportedLocales());
        languageSelector.setConverter(new StringConverter<Locale>() {
            @Override
            public String toString(Locale locale) {
                return locale == null ? "" : locale.getDisplayLanguage(locale);
            }

            @Override
            public Locale fromString(String text) {
                throw new UnsupportedOperationException("Language selector is not editable");
            }
        });
        languageSelector.setValue(I18n.getLocale());
        languageSelector.setPrefWidth(140);
        languageSelector.getStyleClass().add("language-selector");
        languageSelector.accessibleTextProperty().bind(I18n.bind("login.language"));
        languageSelector.setOnAction(event -> {
            Locale selected = languageSelector.getValue();
            if (selected != null && !selected.equals(I18n.getLocale())) {
                I18n.setLocale(selected);
                UIComponents.applyInterfaceFont(languageSelector.getScene().getRoot());
                stage.setTitle(I18n.t("app.title"));
            }
        });

        Label title = UIComponents.pageTitle("");
        title.textProperty().bind(I18n.bind("login.title"));

        Label description = new Label();
        description.textProperty().bind(I18n.bind("login.description"));

        // EMAIL
        TextField emailField = new TextField();
        emailField.setNodeOrientation(
                NodeOrientation.LEFT_TO_RIGHT
        );
        emailField.promptTextProperty().bind(I18n.bind("login.email"));
        emailField.setPrefHeight(45);

        // PASSWORD
        PasswordField passwordField = new PasswordField();
        passwordField.promptTextProperty().bind(I18n.bind("login.password"));
        passwordField.setPrefHeight(45);

        // REGISTER HYPERLINK / LOGIN
        Button loginButton = UIComponents.primaryButton("");
        loginButton.textProperty().bind(Bindings.createStringBinding(
                () -> I18n.t(loginButton.isDisable() ? "login.buttonLoading" : "login.button"),
                loginButton.disableProperty(), I18n.localeProperty()
        ));

        Label registerText = new Label();
        registerText.textProperty().bind(I18n.bind("login.noAccount"));

        Hyperlink registerLink = new Hyperlink();
        registerLink.textProperty().bind(I18n.bind("login.registerAccount"));

        // CHECK EMAIL+PASSWORD VALIDITY
        loginButton.setOnAction(e -> {

            String email = emailField.getText().trim();
            String password = passwordField.getText();

            if (email.isEmpty() || password.isEmpty()) {
                showAlert(
                        Alert.AlertType.ERROR,
                        I18n.t("login.missingFields.title"),
                        I18n.t("login.missingFields.message")
                );
                return;
            }

            loginButton.setDisable(true);

            try {
                User user = userService.login(
                        email,
                        password
                );
                loginButton.setDisable(false);
                onLoginSuccess.accept(user, stage);
            } catch (Exception ex) {

                loginButton.setDisable(false);
                showAlert(
                        Alert.AlertType.ERROR,
                        I18n.t("login.failed.title"),
                        ex.getMessage()
                );
            }
        });

        registerLink.setOnAction(e ->
                new Register().show(stage)
        );

        VBox box = new VBox(12);

        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(30));
        box.setMaxWidth(330);

        box.getChildren().addAll(
                appTitle,
                title,
                description,
                new Label(""),
                emailField,
                passwordField,
                loginButton,
                new Label(""),
                registerText,
                registerLink
        );

        StackPane root = new StackPane(box, languageSelector);
        languageSelector.setMaxSize(ComboBox.USE_PREF_SIZE, ComboBox.USE_PREF_SIZE);
        // JavaFX mirrors this alignment when the root switches to right-to-left.
        StackPane.setAlignment(languageSelector, Pos.TOP_RIGHT);
        StackPane.setMargin(languageSelector, new Insets(16));

        Scene scene = new Scene(
                root,
                390,
                750
        );

        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm()
        );

        stage.setTitle(I18n.t("app.title"));
        root.nodeOrientationProperty().bind(Bindings.createObjectBinding(
                I18n::getOrientation, I18n.localeProperty()
        ));
        UIComponents.applyInterfaceFont(root);
        stage.setScene(scene);
        stage.show();
    }

    // Displays a localized alert using the current text direction.
    private void showAlert(
            Alert.AlertType type,
            String title,
            String message
    ) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.getDialogPane().setNodeOrientation(
                I18n.getOrientation()
        );
        alert.showAndWait();
    }
}
