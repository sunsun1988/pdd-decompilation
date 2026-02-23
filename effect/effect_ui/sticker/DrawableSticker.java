package com.xunmeng.pinduoduo.effect.effect_ui.sticker;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DrawableSticker extends Sticker {
    private Drawable drawable;
    private Rect realBounds;

    @Override // com.xunmeng.pinduoduo.effect.effect_ui.sticker.Sticker
    public int getHeight() {
        Drawable drawable = this.drawable;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.effect.effect_ui.sticker.Sticker
    public int getWidth() {
        Drawable drawable = this.drawable;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.effect.effect_ui.sticker.Sticker
    public void setAlpha(int i) {
        Drawable drawable = this.drawable;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
    }

    public DrawableSticker(Bitmap bitmap) {
        this.drawable = new BitmapDrawable(com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().a().getApplicationContext().getResources(), bitmap);
        this.matrix = new Matrix();
        this.realBounds = new Rect(0, 0, getWidth(), getHeight());
    }

    public DrawableSticker(Drawable drawable) {
        this.drawable = drawable;
        this.matrix = new Matrix();
        this.realBounds = new Rect(0, 0, getWidth(), getHeight());
    }

    @Override // com.xunmeng.pinduoduo.effect.effect_ui.sticker.Sticker
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.concat(this.matrix);
        Drawable drawable = this.drawable;
        if (drawable != null) {
            drawable.setBounds(this.realBounds);
            this.drawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // com.xunmeng.pinduoduo.effect.effect_ui.sticker.Sticker
    public void release() {
        super.release();
        if (this.drawable != null) {
            this.drawable = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.effect.effect_ui.sticker.Sticker
    public void setDrawable(Drawable drawable) {
        this.drawable = drawable;
    }

    @Override // com.xunmeng.pinduoduo.effect.effect_ui.sticker.Sticker
    public Drawable getDrawable() {
        return this.drawable;
    }
}
