package oop.lit.view.controller;

import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.BoardElementView;

/**
 * Given a GameElementView calculates its vertex.
 */
public class Vertex {

    private BoardElementView bev;

    /*
     * =================== GEOMETRIC PRIVATE METHODS =======================
     */

    private double getHeight() {
        return bev.getHeight();
    }

    private double getWidth() {
        return bev.getWidth();
    }

    private double getSemiDiag() {
        return Math.sqrt(Math.pow(getWidth(), 2) + Math.pow(getHeight(), 2)) / 2;
    }

    private double getAlfa() {
        return Math.toRadians(bev.getBoardElement().getRotation());
    }

    private double getTheta() {
        return Math.asin(getHeight() / (2 * getSemiDiag()));
    }

    private double getHeightContributionA() {
        return Math.sin(getTheta() + getAlfa()) * getSemiDiag();
    }

    private double getWidthContributionA() {
        return Math.cos(getTheta() + getAlfa()) * getSemiDiag();
    }

    private double getHeightContributionB() {
        return Math.sin(getTheta() - getAlfa()) * getSemiDiag();
    }

    private double getWidthContributionB() {
        return Math.cos(getTheta() - getAlfa()) * getSemiDiag();
    }

    /**
     * @param bev
     *            BoardElementView.
     * @return the north-west vertex.
     */
    public Vector2D getPointA(final BoardElementView bev) {
        this.bev = bev;
        return new Vector2DImpl(bev.getScreenPosition().getX() - getWidthContributionA(), bev.getScreenPosition()
                .getY() - getHeightContributionA());
    }

    /**
     * @param bev
     *            BoardElementView.
     * @return the north-east vertex.
     */
    public Vector2D getPointB(final BoardElementView bev) {
        this.bev = bev;
        return new Vector2DImpl(bev.getScreenPosition().getX() + getWidthContributionB(), bev.getScreenPosition()
                .getY() - getHeightContributionB());
    }

    /**
     * @param bev
     *            BoardElementView.
     * @return the south-east vertex.
     */
    public Vector2D getPointC(final BoardElementView bev) {
        return getPointA(bev).invertWithDifferentOrigin(bev.getPosition());
    }

    /**
     * @param bev
     *            BoardElementView.
     * @return the south-west vertex.
     */
    public Vector2D getPointD(final BoardElementView bev) {
        return getPointB(bev).invertWithDifferentOrigin(bev.getPosition());
    }
}
