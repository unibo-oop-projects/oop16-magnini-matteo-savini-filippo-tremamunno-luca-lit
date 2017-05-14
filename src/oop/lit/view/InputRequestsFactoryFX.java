package oop.lit.view;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Map;
import java.util.Optional;

import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import oop.lit.util.FileType;
import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequest;
import oop.lit.util.InputRequestsFactory;

/**
 * An implementation of an inputRequestFactory providing inputRequestFX.
 */
public class InputRequestsFactoryFX implements InputRequestsFactory {
    @Override
    public InputRequest<String> getStringInputRequest(final String label, final Optional<String> initialValue) {
        return new ParseableIR<String>(label, initialValue) {
            @Override
            protected String parse(final String value) throws IllegalInputException {
                return value;
            }
        };
    }

    @Override
    public InputRequest<Boolean> getBooleanInputRequest(final String label, final Optional<Boolean> initialValue) {
        return new AbstractIR<Boolean>(label) {
            private final Pane pane = new Pane();
            private final CheckBox cb = new CheckBox(label);
            private boolean value;
            @Override
            public Pane getFXPane() {
                return this.pane;
            }
            @Override
            public void storeValue() throws IllegalInputException {
                this.value = this.cb.isSelected();
            }
            @Override
            public Optional<Boolean> getStoredValue() {
                return Optional.of(this.value);
            }
            private InputRequest<Boolean> init() {
                this.cb.setAllowIndeterminate(false);
                if (initialValue.isPresent()) {
                    this.cb.setSelected(initialValue.get());
                }
                this.pane.getChildren().add(cb);
                return this;
            }
        }.init();
    }
    @Override
    public InputRequest<Integer> getIntInputRequest(final String label, final Optional<Integer> initialValue) {
        return new ParseableIR<Integer>(label,
                initialValue.isPresent() ? Optional.of(initialValue.get().toString()) : Optional.empty()) {
                    @Override
                    protected Integer parse(final String value) throws IllegalInputException {
                        try {
                            return Integer.parseInt(value);
                        } catch (NumberFormatException e) {
                            throw new IllegalInputException("Insert an integer");
                        }
                    }
        };
    }
    @Override
    public InputRequest<Double> getDoubleInputRequest(final String label, final Optional<Double> initialValue) {
        return new ParseableIR<Double>(label,
                initialValue.isPresent() ? Optional.of(initialValue.get().toString()) : Optional.empty()) {
                    @Override
                    protected Double parse(final String value) throws IllegalInputException {
                        try {
                            return Double.parseDouble(value);
                        } catch (NumberFormatException e) {
                            throw new IllegalInputException("Insert a double");
                        }
                    }
        };
    }
    @Override
    public <T> InputRequest<T> getChoiceInputRequest(final String label, final Map<String, T> choices, final Optional<String> initialKey) {
        return new AbstractIR<T>(label) {
            private final Pane pane = new Pane();
            private final ChoiceBox<String> cb = new ChoiceBox<>();
            private T value;

            @Override
            public Pane getFXPane() {
                return this.pane;
            }
            @Override
            public void storeValue() throws IllegalInputException {
                this.value = choices.get(cb.getSelectionModel().getSelectedItem());
            }
            @Override
            public Optional<T> getStoredValue() {
                return Optional.ofNullable(this.value);
            }
            private InputRequest<T> init() {
                if (initialKey.isPresent() && !choices.containsKey(initialKey.get())) {
                    throw new IllegalArgumentException("No such key");
                }
                cb.getItems().addAll(choices.keySet());
                if (initialKey.isPresent()) {
                    cb.getSelectionModel().select(initialKey.get());
                }
                final HBox box = new HBox();
                final Label fxLabel = new Label(label + ": ");
                box.getChildren().addAll(fxLabel, cb);
                this.pane.getChildren().add(box);
                return this;
            }
        }.init();
    }
    @Override
    public <T> InputRequest<T> getImageChoiceInputRequest(String label, Map<BufferedImage, T> choices,
            Optional<BufferedImage> initialKey) {
        // TODO Auto-generated method stub
        return null;
    }
    @Override
    public InputRequest<File> getFileInputRequest(String label, FileType fileType) {
        // TODO Auto-generated method stub
        return null;
    }

    private abstract static class AbstractIR<T> implements InputRequestFX<T> {
        private final String label;
        protected AbstractIR(final String label) {
            this.label = label;
        }
        @Override
        public String getLabel() {
            return label;
        }
    }

    private abstract static class ParseableIR<T> extends AbstractIR<T> {
        private final TextField textField;
        private final Pane pane = new Pane();
        private T value;
        protected ParseableIR(final String label, final Optional<String> initialValue) {
            super(label);
            this.textField = initialValue.isPresent() ? new TextField(initialValue.get()) : new TextField();
            final HBox box = new HBox();
            final Label fxLabel = new Label(label + ": ");
            HBox.setHgrow(textField, Priority.ALWAYS);
            HBox.setHgrow(fxLabel, Priority.ALWAYS);
            this.pane.getChildren().add(box);
            box.getChildren().addAll(fxLabel, this.textField);
        }
        @Override
        public void storeValue() throws IllegalInputException {
            this.value = this.parse(textField.getText());
        }
        @Override
        public Optional<T> getStoredValue() {
            return Optional.ofNullable(value);
        }
        @Override
        public Pane getFXPane() {
            return this.pane;
        }

        protected abstract T parse(String value) throws IllegalInputException;
    }
}
