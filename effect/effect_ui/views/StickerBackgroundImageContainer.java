package com.xunmeng.pinduoduo.effect.effect_ui.views;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.widget.ImageView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class StickerBackgroundImageContainer extends AppCompatImageView {
    private Matrix b;
    private float c;
    private float d;
    private float e;
    private float f;
    private String g;

    public StickerBackgroundImageContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void h() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public float[] a(float r8, float r9) {
        /*
            r7 = this;
            r0 = 9
            float[] r0 = new float[r0]
            android.graphics.Matrix r1 = r7.b
            r1.getValues(r0)
            r1 = 2
            r2 = r0[r1]
            r3 = 5
            r0 = r0[r3]
            r3 = 0
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 > 0) goto L29
            float r4 = r7.c
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r5 >= 0) goto L1b
            goto L29
        L1b:
            float r5 = r2 + r8
            int r6 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r6 < 0) goto L22
            goto L29
        L22:
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r5 > 0) goto L2a
            float r8 = r4 - r2
            goto L2a
        L29:
            float r8 = -r2
        L2a:
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 > 0) goto L43
            float r2 = r7.d
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L35
            goto L43
        L35:
            float r4 = r0 + r9
            int r5 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r5 < 0) goto L3c
            goto L43
        L3c:
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L44
            float r9 = r2 - r0
            goto L44
        L43:
            float r9 = -r0
        L44:
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 != 0) goto L4c
            int r0 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r0 == 0) goto L56
        L4c:
            android.graphics.Matrix r0 = r7.b
            r0.postTranslate(r8, r9)
            android.graphics.Matrix r0 = r7.b
            r7.setImageMatrix(r0)
        L56:
            float[] r0 = new float[r1]
            r1 = 0
            r0[r1] = r8
            r8 = 1
            r0[r8] = r9
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.effect.effect_ui.views.StickerBackgroundImageContainer.a(float, float):float[]");
    }

    public float getImageTransX() {
        float[] fArr = new float[9];
        this.b.getValues(fArr);
        return fArr[2];
    }

    public float getImageTransY() {
        float[] fArr = new float[9];
        this.b.getValues(fArr);
        return fArr[5];
    }

    public StickerBackgroundImageContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new Matrix();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 0.0f;
        this.g = "UNKNOWN##default";
        h();
    }

    private void i() {
        float f;
        if (getDrawable() == null) {
            return;
        }
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth() * 1.0f;
        float height = getHeight() * 1.0f;
        if ((intrinsicWidth * 1.0f) / intrinsicHeight > width / height) {
            f = height / intrinsicHeight;
            this.f = getHeight();
            this.e = intrinsicWidth * f;
            this.d = 0.0f;
            this.c = getWidth() - this.e;
        } else {
            f = width / intrinsicWidth;
            this.e = getWidth();
            this.f = intrinsicHeight * f;
            this.c = 0.0f;
            this.d = getHeight() - this.f;
        }
        this.b.setScale(f, f);
        setImageMatrix(this.b);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        i();
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        if (drawable == null) {
            return;
        }
        this.b.reset();
        i();
    }

    public void setBizType(String str) {
        this.g = str;
    }

    public float getDisplayHeight() {
        return this.f;
    }

    public float getDisplayWidth() {
        return this.e;
    }
}
