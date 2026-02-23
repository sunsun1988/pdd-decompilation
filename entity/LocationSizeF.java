package com.xunmeng.pinduoduo.entity;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LocationSizeF implements Serializable, Cloneable {
    private static final long serialVersionUID = 7790416100333277635L;
    private float h;
    private float w;
    private float x;
    private float y;

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void setH(float f) {
        this.h = f;
    }

    public void setW(float f) {
        this.w = f;
    }

    public void setX(float f) {
        this.x = f;
    }

    public void setY(float f) {
        this.y = f;
    }

    public float getH() {
        return this.h;
    }

    public float getW() {
        return this.w;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }
}
