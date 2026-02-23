package com.xunmeng.pinduoduo.effect.effect_ui.sticker;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class Sticker {
    protected static final String TAG = "Sticker";
    protected boolean isFlippedHorizontally;
    protected boolean isFlippedVertically;
    protected Matrix matrix = new Matrix();
    private float[] matrixValues = new float[9];
    private double mMinSize = Double.MAX_VALUE;
    private boolean IsDone = false;

    private float getMatrixAngle(Matrix matrix) {
        return (float) (-(Math.atan2(getMatrixValue(matrix, 1), getMatrixValue(matrix, 0)) * 57.29577951308232d));
    }

    private float getMatrixScale(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(getMatrixValue(matrix, 0), 2.0d) + Math.pow(getMatrixValue(matrix, 3), 2.0d));
    }

    public abstract void draw(Canvas canvas);

    public abstract Drawable getDrawable();

    public abstract int getHeight();

    public float[] getMappedPoints(float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        this.matrix.mapPoints(fArr2, fArr);
        return fArr2;
    }

    public abstract int getWidth();

    public abstract void setAlpha(int i);

    public abstract void setDrawable(Drawable drawable);

    private float getMatrixValue(Matrix matrix, int i) {
        matrix.getValues(this.matrixValues);
        return this.matrixValues[i];
    }

    public boolean contains(float f, float f2) {
        Matrix matrix = new Matrix();
        matrix.setRotate(-getCurrentAngle());
        float[] fArr = new float[8];
        float[] fArr2 = new float[2];
        matrix.mapPoints(fArr, getMappedBoundPoints());
        matrix.mapPoints(fArr2, new float[]{f, f2});
        return e.c(fArr).contains(fArr2[0], fArr2[1]);
    }

    public RectF getBound() {
        return new RectF(0.0f, 0.0f, getWidth(), getHeight());
    }

    public float[] getBoundPoints() {
        return !this.isFlippedHorizontally ? !this.isFlippedVertically ? new float[]{0.0f, 0.0f, getWidth(), 0.0f, 0.0f, getHeight(), getWidth(), getHeight()} : new float[]{0.0f, getHeight(), getWidth(), getHeight(), 0.0f, 0.0f, getWidth(), 0.0f} : !this.isFlippedVertically ? new float[]{getWidth(), 0.0f, 0.0f, 0.0f, getWidth(), getHeight(), 0.0f, getHeight()} : new float[]{getWidth(), getHeight(), 0.0f, getHeight(), getWidth(), 0.0f, 0.0f, 0.0f};
    }

    public PointF getCenterPoint() {
        return new PointF((getWidth() * 1.0f) / 2.0f, (getHeight() * 1.0f) / 2.0f);
    }

    public float getCurrentAngle() {
        return getMatrixAngle(this.matrix);
    }

    public float getCurrentHeight() {
        return getMatrixScale(this.matrix) * getHeight();
    }

    public float getCurrentScale() {
        return getMatrixScale(this.matrix);
    }

    public float getCurrentWidth() {
        return getMatrixScale(this.matrix) * getWidth();
    }

    public RectF getMappedBound() {
        RectF rectF = new RectF();
        this.matrix.mapRect(rectF, getBound());
        return rectF;
    }

    public float[] getMappedBoundPoints() {
        float[] fArr = new float[8];
        this.matrix.mapPoints(fArr, getBoundPoints());
        this.mMinSize = Math.min(Math.sqrt(Math.pow(fArr[2] - fArr[0], 2.0d) + Math.pow(fArr[3] - fArr[1], 2.0d)), Math.sqrt(Math.pow(fArr[6] - fArr[4], 2.0d) + Math.pow(fArr[7] - fArr[5], 2.0d)));
        return fArr;
    }

    public void setMatrix(Matrix matrix) {
        this.matrix.set(matrix);
    }

    public PointF getMappedCenterPoint() {
        PointF centerPoint = getCenterPoint();
        float[] mappedPoints = getMappedPoints(new float[]{centerPoint.x, centerPoint.y});
        return new PointF(mappedPoints[0], mappedPoints[1]);
    }

    public void setFlippedHorizontally(boolean z) {
        this.isFlippedHorizontally = z;
    }

    public void setFlippedVertically(boolean z) {
        this.isFlippedVertically = z;
    }

    public boolean enableEdit() {
        return false;
    }

    public Matrix getMatrix() {
        return this.matrix;
    }

    public double getMinSize() {
        return this.mMinSize;
    }

    public boolean isFlippedHorizontally() {
        return this.isFlippedHorizontally;
    }

    public boolean isFlippedVertically() {
        return this.isFlippedVertically;
    }

    public boolean keepOriginSize() {
        return false;
    }

    public void release() {
    }
}
