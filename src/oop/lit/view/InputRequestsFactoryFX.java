package oop.lit.view;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.stream.Collectors;

import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.util.Callback;
import oop.lit.util.FileType;
import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequest;
import oop.lit.util.InputRequestsFactory;
import oop.lit.util.Pair;

/**
 * An implementation of an inputRequestFactory providing inputRequestFX.
 */
public class InputRequestsFactoryFX implements InputRequestsFactory {
    private static final double COMBO_BOX_ICON_SIZE = 80;
    private static final double HBOX_SEPARATION = 5;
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
        return new ComboBoxRequest<T>(label, choices, initialKey,
                listView -> new ListCell<String>() {
                        @Override
                        protected void updateItem(final String item, final boolean empty) {
                            super.updateItem(item, empty);

                            this.setGraphic(null);
                            if (item == null || empty) {
                                this.setText(null);
                            } else {
                                this.setText(item);
                            }
                        }
                });
    }
    @Override
    public <T> InputRequest<T> getImageChoiceInputRequest(final String label, final Map<String, Pair<BufferedImage, T>> choices, final Optional<String> initialKey) {
        return new ComboBoxRequest<T>(label,
                choices.entrySet().stream().collect(Collectors.toMap(Entry::getKey, entry -> entry.getValue().getSecond())),
                initialKey,
                listView -> {
                    return new ListCell<String>() {
                        private final Map<String, ImageView> graphicMap = new HashMap<>();

                        @Override
                        protected void updateItem(final String item, final boolean empty) {
                            super.updateItem(item, empty);

                            if (empty || item == null) {
                                this.setText(null);
                                this.setGraphic(null);
                            } else {
                                this.setText(item);
                                this.setGraphic(this.getGraphic(item));
                            }
                        }

                        private ImageView getGraphic(final String item) {
                            ImageView res = this.graphicMap.get(item);
                            if (res == null) {
                                res = new ImageView(
                                        FXImageLoader.get().getFXImage(Optional.of(choices.get(item).getFirst())));
                                res.setPreserveRatio(true);
                                res.setFitHeight(COMBO_BOX_ICON_SIZE);
                                res.setFitWidth(COMBO_BOX_ICON_SIZE);
                                this.graphicMap.put(item, res);
                            }
                            return res;
                        }
                    };
                });
        /*
        return new AbstractIR<T>(label) {
            private final Pane pane = new Pane();
            private final ComboBox<String> cb = new ComboBox<>();
            private T value;

            @Override
            public Pane getFXPane() {
                return this.pane;
            }
            @Override
            public void storeValue() throws IllegalInputException {
                final Pair<BufferedImage, T> pair = choices.get(cb.getSelectionModel().getSelectedItem());
                if (pair != null) {
                    this.value = pair.getSecond();
                }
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
                cb.setCellFactory(listView -> {
                    return new ListCell<String>() {
                        private final Map<String, ImageView> graphicMap = new HashMap<>();

                        @Override
                        protected void updateItem(final String item, final boolean empty) {
                            super.updateItem(item, empty);

                            if (empty || item == null) {
                                setText(null);
                                setGraphic(null);
                            } else {
                                setText(item);
                                setGraphic(getGraphic(item));
                            }
                        }

                        private ImageView getGraphic(final String item) {
                            ImageView res = this.graphicMap.get(item);
                            if (res == null) {
                                res = new ImageView(
                                        FXImageLoader.get().getFXImage(Optional.of(choices.get(item).getFirst())));
                                res.setPreserveRatio(true);
                                res.setFitHeight(COMBO_BOX_ICON_SIZE);
                                res.setFitWidth(COMBO_BOX_ICON_SIZE);
                                this.graphicMap.put(item, res);
                            }
                            return res;
                        }
                    };
                });
                //Porta a visualizzazione buggata cb.setButtonCell(cb.getCellFactory().call(null));
                final HBox box = new HBox(HBOX_SEPARATION);
                final Label fxLabel = new Label(label + ":");
                box.getChildren().addAll(fxLabel, cb);
                this.pane.getChildren().add(box);
                return this;
            }
        }.init();
    }
    @Override
    public <T> InputRequest<T> getImageChoiceInputRequest(final String label, final Map<BufferedImage, T> choices,
            final Optional<BufferedImage> initialKey) {
        // TODO Auto-generated method stub
        return null;
    }
    @Override
    public InputRequest<File> getFileInputRequest(final String label, final FileType fileType) {
        // TODO Auto-generated method stub
        return null;
        }.init();*/
    }
    @Override
    public InputRequest<File> getFileInputRequest(final String label, final boolean save, final FileType fileType) {
        return new AbstractIR<File>(label) {
            private final Pane pane = new Pane();
            private final TextField pathBox = new TextField();
            private File res;
            @Override
            public Pane getFXPane() {
                return this.pane;
            }
            @Override
            public void storeValue() throws IllegalInputException {
                res = new File(pathBox.getText());
            }
            @Override
            public Optional<File> getStoredValue() {
                return Optional.ofNullable(res);
            }
            private InputRequest<File> init() {
                final FileChooser chooser = new FileChooser();
                final Button browseButton = new Button("Browse...");
                chooser.setTitle("Open file for \"" + label + "\"");
                chooser.getExtensionFilters().addAll(
                        new ExtensionFilter(fileType.getTypeName(), fileType.getNameExtensions().stream()
                                .map(ext -> "*." + ext).collect(Collectors.toList())),
                        new ExtensionFilter("Show all", "*"));
                browseButton.setOnMouseClicked(e -> {
                    File chosenFile;
                    if (save) {
                       chosenFile = chooser.showSaveDialog(this.pane.getScene().getWindow());
                    } else {
                       chosenFile = chooser.showOpenDialog(this.pane.getScene().getWindow());
                    }
                    if (chosenFile != null) {
                        this.pathBox.setText(chosenFile.getAbsolutePath());
                    }
                });
                final HBox box = new HBox(HBOX_SEPARATION);
                final Label fxLabel = new Label(label + ":");
                box.getChildren().addAll(fxLabel, this.pathBox, browseButton);
                this.pane.getChildren().add(box);
                return this;
            }
        }.init();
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
            final HBox box = new HBox(HBOX_SEPARATION);
            final Label fxLabel = new Label(label + ":");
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

    private static class ComboBoxRequest<T> extends AbstractIR<T> {
        private final Pane pane = new Pane();
        private final ComboBox<String> cb = new ComboBox<>();
        private final Map<String, T> choices;
        private T value;

        protected ComboBoxRequest(final String label, final Map<String, T> choices, final Optional<String> initialKey, final Callback<ListView<String>, ListCell<String>> cellFactory) {
            super(label);
            if (initialKey.isPresent() && !choices.containsKey(initialKey.get())) {
                throw new IllegalArgumentException("No such key");
            }
            this.choices = choices;
            cb.getItems().addAll(choices.keySet());
            if (initialKey.isPresent()) {
                cb.getSelectionModel().select(initialKey.get());
            }
            cb.setCellFactory(cellFactory);
            final HBox box = new HBox(HBOX_SEPARATION);
            final Label fxLabel = new Label(label + ":");
            box.getChildren().addAll(fxLabel, cb);
            this.pane.getChildren().add(box);
        }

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
    }
}
