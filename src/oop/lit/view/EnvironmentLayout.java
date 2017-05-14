package oop.lit.view;

import java.util.stream.Collectors;

import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TabPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import oop.lit.controller.Controller;
import oop.lit.main.MainApp;
import oop.lit.model.GameModel;
import oop.lit.model.Player;
import oop.lit.util.IllegalInputException;

/**
 * A controller class for the actions permitted in the simulator environment.
 */
public class EnvironmentLayout {

    private static final String LEFT_TITLE = "GRUPPI";
    private static final String RIGHT_TITLE = "OPZIONI";
    private static final double LAYOUT_HEIGHT = 600.0;
    private static final double LAYOUT_WIDTH = 1100.0;
    private static final double SEPARATOR_WIDTH = 10.0;
    private static final double LABEL_FONT_SIZE = 18.0;
    private static final double SIDE_COLUMN_WIDTH = 250.0;
    private static final double TITLE_HEIGHT = 30.0;

    private final BorderPane environment = new BorderPane();

    private final VBox elementVBox = new VBox();
    private final VBox optionVBox = new VBox();
    private final VBox scrollVBox = new VBox();
    private final HBox boardHBox = new HBox();

    private final BoardView boardCanvas;
    private final TabPane leftPane = new TabPane();
    private final ScrollPane rightScroll = new ScrollPane();

    private final Label leftColumnTitle = new Label(LEFT_TITLE);
    private final Label rightColumnTitle = new Label(RIGHT_TITLE);

    private final Separator leftVertical = new Separator();
    private final Separator rightVertical = new Separator();
    private final Separator leftHorizontal = new Separator();
    private final Separator rightHorizontal = new Separator();

    private final Scene environmentScene;
    private final GameModel gm;
    private final Controller controller;

    private final GroupViewerView gvv;
    // Riferimento alla classe main dell'applicazione.
    private MainApp mainApp;

    /**
     * The class constructor. It initializes non-graphic elements and assembles the graphic elements
     * into the actual environment layout.
     * 
     * @param scene
     *         the scene of the graphic interface
     * @param gameModel
     *         the model of the desired game
     * @param controller
     *         the game controller
     */
    public EnvironmentLayout(final Scene scene, final GameModel gameModel, 
                                       final Controller controller) {
        this.environmentScene = scene;
        this.gm = gameModel;
        this.controller = controller;
        this.gvv = new GroupViewerView(this.leftPane, this.gm.getGroupViewer(), 
                this.controller.getBase().getSelection());
        this.boardCanvas = new BoardView(gm.getBoard(), gvv.getBoardTab(), controller);

        this.leftVertical.setOrientation(Orientation.VERTICAL);
        this.leftVertical.setPrefSize(SEPARATOR_WIDTH, LAYOUT_HEIGHT);
        this.leftVertical.setMinWidth(SEPARATOR_WIDTH);
        this.leftVertical.setMaxWidth(SEPARATOR_WIDTH);

        this.rightVertical.setOrientation(Orientation.VERTICAL);
        this.rightVertical.setPrefSize(SEPARATOR_WIDTH, LAYOUT_HEIGHT);
        this.rightVertical.setMinWidth(SEPARATOR_WIDTH);
        this.rightVertical.setMaxWidth(SEPARATOR_WIDTH);

        this.leftColumnTitle.setPrefSize(SIDE_COLUMN_WIDTH, TITLE_HEIGHT);
        this.leftColumnTitle.setMinSize(SIDE_COLUMN_WIDTH, TITLE_HEIGHT);
        this.leftColumnTitle.setFont(new Font("Bauhaus 93", LABEL_FONT_SIZE));
        this.leftColumnTitle.setAlignment(Pos.CENTER);

        this.rightColumnTitle.setPrefSize(SIDE_COLUMN_WIDTH, TITLE_HEIGHT);
        this.rightColumnTitle.setMinSize(SIDE_COLUMN_WIDTH, TITLE_HEIGHT);
        this.rightColumnTitle.setFont(new Font("Bauhaus 93", LABEL_FONT_SIZE));
        this.rightColumnTitle.setAlignment(Pos.CENTER);

        this.boardCanvas.setPrefSize(LAYOUT_HEIGHT - this.leftVertical.getPrefWidth() 
                                     - this.rightVertical.getPrefWidth(), LAYOUT_HEIGHT);
        this.boardCanvas.setBackground(new Background(new BackgroundFill(Color.BISQUE, CornerRadii.EMPTY, 
                                                                         Insets.EMPTY)));

        this.rightScroll.setPrefSize(SIDE_COLUMN_WIDTH, LAYOUT_HEIGHT - TITLE_HEIGHT - SEPARATOR_WIDTH);
        this.rightScroll.setContent(scrollVBox);
        this.scrollVBox.setFillWidth(true);

        VBox.setVgrow(this.leftPane, Priority.ALWAYS);
        this.elementVBox.setFillWidth(true);
        this.elementVBox.getChildren().addAll(this.leftColumnTitle, this.leftHorizontal, this.leftPane);
        this.elementVBox.setMaxWidth(SIDE_COLUMN_WIDTH);

        VBox.setVgrow(this.rightScroll, Priority.ALWAYS);
        this.optionVBox.setFillWidth(true);
        this.optionVBox.getChildren().addAll(this.rightColumnTitle, this.rightHorizontal, this.rightScroll);
        this.optionVBox.setMaxWidth(SIDE_COLUMN_WIDTH);

        HBox.setHgrow(this.boardCanvas, Priority.ALWAYS);
        this.boardHBox.setFillHeight(true);
        this.boardHBox.getChildren().addAll(this.leftVertical, this.boardCanvas, this.rightVertical);

        this.environment.setPrefSize(LAYOUT_WIDTH, LAYOUT_HEIGHT);
        this.environment.setLeft(elementVBox);
        this.environment.setRight(optionVBox);
        this.environment.setCenter(boardHBox);
/*
        final Button b = new Button("Continua");
        b.setOnMouseClicked(e -> {
            try {
                gm.getActions().get(0).perform();
            } catch (IllegalInputException e1) {
                e1.printStackTrace();
            }
        });
        final Button b1 = new Button("Stampa selezionati");
        b1.setOnMouseClicked(e -> {
            try {
                gm.getActions().get(1).perform();
            } catch (IllegalInputException e1) {
                e1.printStackTrace();
            }
        });

        final Button b2 = new Button("Test con ir");
        b2.setOnMouseClicked(e -> {
            new ActionPerformer().performAction(gm.getActions().get(2));
            System.out.println(gm.getPlayers().stream().map(Player::getName).collect(Collectors.toList()));
        });
        scrollVBox.getChildren().addAll(b, b1, b2);
        */
        new GameActionsView(gm, new ActionPerformer(), this.scrollVBox);
    }

    /**
     * It is called by the main application to give a reference back to itself.
     * 
     * @param mainApp reference to the main class itself
     */
    public void setMainApp(final MainApp mainApp) {
        this.mainApp = mainApp;
    }

    /**
     * A getter for the main container of this class.
     * 
     * @return the border pane that is the main working environment of the LIT application.
     */
    public BorderPane getEnvironment() {
        return this.environment;
    }

    /**
     * A getter for the width property of the board canvas.
     * 
     * @return the width of the main simulator environment.
     */
    protected double getBoardWidth() {
        return this.boardCanvas.getWidth();
    }

    /**
     * A getter for the height property of the board canvas.
     * 
     * @return the height of the main simulator environment.
     */
    protected double getBoardHeight() {
        return this.boardCanvas.getHeight();
    }

}
