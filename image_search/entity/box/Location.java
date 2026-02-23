package com.xunmeng.pinduoduo.image_search.entity.box;

import android.graphics.RectF;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Location {
    private float x1;
    private float x2;
    private float y1;
    private float y2;

    public RectF assign2Frame(RectF rectF) {
        if (rectF == null) {
            return new RectF(this.x1, this.y1, this.x2, this.y2);
        }
        rectF.set(this.x1, this.y1, this.x2, this.y2);
        return rectF;
    }

    public void assignFromFrame(RectF rectF) {
        if (rectF == null) {
            return;
        }
        this.x1 = rectF.left;
        this.y1 = rectF.top;
        this.x2 = rectF.right;
        this.y2 = rectF.bottom;
    }

    public float getHeight() {
        return this.y2 - this.y1;
    }

    public float getWidth() {
        return this.x2 - this.x1;
    }

    public boolean isInvalid() {
        if (this.y1 < this.y2 && this.x1 < this.x2) {
            return false;
        }
        return true;
    }

    public String toString() {
        return "Location{x1=" + this.x1 + ", y1=" + this.y1 + ", x2=" + this.x2 + ", y2=" + this.y2 + '}';
    }

    public float getX1() {
        return this.x1;
    }

    public float getY1() {
        return this.y1;
    }
}
