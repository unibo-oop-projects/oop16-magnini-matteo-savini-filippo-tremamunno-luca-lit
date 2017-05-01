package oop.lit.view.fundamentals;

import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

/**
 * Wrapper for Board Model. Un modo di vedere tutti gli elementi di una board, a cui si attacca come observer.
 * Più o meno fa quello che fa il SEGView, quindi potrebbe anche estenderlo. La differenza principale è che
 * mentre il SEGView visualizza solo gli elementi in lista, qui devi visualizzare gli elementi con posizioni e
 * dimensioni specifiche. Visto che non si può vedere tutta, la board deve avere metodi per muovere una sorta
 * di telecamera virtuale, magari anche con zoom, che si occuperà il controller di chiamare. Quindi la board
 * view in base alla posizione e zoom di questa telecamera deve anche decidere come visualizzare gli elementi.
 */
public class BoardView extends Rectangle {

    @FXML
    private final Pane canvas = new Pane();

}
