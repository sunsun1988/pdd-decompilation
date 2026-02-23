package com.xunmeng.pinduoduo.effect.effect_ui.sticker;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BitmapStickerIcon extends DrawableSticker implements d {
    public static final float DEFAULT_ICON_EXTRA_RADIUS = 10.0f;
    public static final float DEFAULT_ICON_RADIUS = 30.0f;
    public static final int LEFT_BOTTOM = 2;
    public static final int LEFT_TOP = 0;
    public static final int RIGHT_BOTOM = 3;
    public static final int RIGHT_TOP = 1;
    private d iconEvent;
    private float iconExtraRadius;
    private float iconRadius;
    private int position;
    private float x;
    private float y;

    @Override // com.xunmeng.pinduoduo.effect.effect_ui.sticker.d
    public void onActionDown(StickerView stickerView, MotionEvent motionEvent) {
        d dVar = this.iconEvent;
        if (dVar != null) {
            dVar.onActionDown(stickerView, motionEvent);
        }
    }

    @Override // com.xunmeng.pinduoduo.effect.effect_ui.sticker.d
    public void onActionMove(StickerView stickerView, MotionEvent motionEvent) {
        d dVar = this.iconEvent;
        if (dVar != null) {
            dVar.onActionMove(stickerView, motionEvent);
        }
    }

    @Override // com.xunmeng.pinduoduo.effect.effect_ui.sticker.d
    public void onActionUp(StickerView stickerView, MotionEvent motionEvent) {
        d dVar = this.iconEvent;
        if (dVar != null) {
            dVar.onActionUp(stickerView, motionEvent);
        }
    }

    public BitmapStickerIcon(Drawable drawable, int i) {
        super(drawable);
        this.iconRadius = 30.0f;
        this.iconExtraRadius = 10.0f;
        this.position = 0;
        this.position = i;
    }

    public void setIconEvent(d dVar) {
        this.iconEvent = dVar;
    }

    public void setIconExtraRadius(float f) {
        this.iconExtraRadius = f;
    }

    public void setIconRadius(float f) {
        this.iconRadius = f;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public void setX(float f) {
        this.x = f;
    }

    public void setY(float f) {
        this.y = f;
    }

    public d getIconEvent() {
        return this.iconEvent;
    }

    public float getIconExtraRadius() {
        return this.iconExtraRadius;
    }

    public float getIconRadius() {
        return this.iconRadius;
    }

    public int getPosition() {
        return this.position;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public void draw(Canvas canvas, Paint paint) {
        super.draw(canvas);
    }
}
