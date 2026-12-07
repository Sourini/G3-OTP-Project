package otpproju.screens;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.util.StringConverter;
import otpproju.config.I18n;
import otpproju.model.FlashcardSet;

// Provides reusable JavaFX components to maintain consistent
// button sizing and page title styling across application screens.
public final class UIComponents {

    private UIComponents() {}

    static void applyInterfaceLocale(Parent root) {
        root.setNodeOrientation(I18n.getOrientation());
        applyInterfaceFont(root);
    }

    static void applyInterfaceFont(Parent root) {
        root.getStyleClass().remove("korean-font");
        if ("ko".equals(I18n.getLocale().getLanguage())) {
            root.getStyleClass().add("korean-font");
        }
    }

    static void useFontForDisplayedText(Label label) {
        applyDisplayedTextFont(label, label.getText());
        label.textProperty().addListener((observable, oldText, newText) ->
                applyDisplayedTextFont(label, newText));
    }

    private static void applyDisplayedTextFont(Label label, String text) {
        boolean hasHangul = text != null && text.codePoints().anyMatch(
                cp -> Character.UnicodeScript.of(cp) == Character.UnicodeScript.HANGUL);

        label.getStyleClass().removeAll("korean-font", "default-content-font");
        label.getStyleClass().add(hasHangul ? "korean-font" : "default-content-font");
    }

    public static ComboBox<FlashcardSet> flashcardSetSelector() {
        ComboBox<FlashcardSet> selector = new ComboBox<>();
        selector.setConverter(new StringConverter<>() {
            @Override
            public String toString(FlashcardSet set) {
                return set == null ? "" : set.getTitle();
            }

            @Override
            public FlashcardSet fromString(String text) {
                throw new UnsupportedOperationException("The set selector is not editable");
            }
        });
        return selector;
    }

    // Creates a full-width button with the specified preferred
    // height and shared primary button styling.
    private static Button createButton(String text, double height) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setPrefHeight(height);
        button.getStyleClass().add("primary-button");
        return button;
    }

    // Creates a standard primary button with a preferred height of 45 pixels.
    public static Button primaryButton(String text) {
        return createButton(text, 45);
    }

    // Creates a dashboard action button with a preferred height of 42 pixels.
    public static Button dashboardButton(String text) {
        Button button = createButton(text, 42);
        button.getStyleClass().add("dashboard-button");
        return button;
    }

    // Creates a page title label with the shared page title style.
    public static Label pageTitle(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("page-title");
        return label;
    }
}