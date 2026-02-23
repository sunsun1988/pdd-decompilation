package com.xunmeng.pinduoduo.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RoundedCornerConstraintLayout extends ConstraintLayout {
    protected static final int n = ScreenUtil.dip2px(2.0f);
    private float A;
    private float[] t;
    private float u;
    private Path v;
    private RectF w;
    private float x;
    private float y;
    private float z;

    public RoundedCornerConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedCornerConstraintLayout p(int i) {
        this.x = i;
        C();
        return this;
    }

    private void C() {
        float[] fArr = this.t;
        float f = this.x;
        fArr[1] = f;
        fArr[0] = f;
        float f2 = this.z;
        fArr[3] = f2;
        fArr[2] = f2;
        float f3 = this.A;
        fArr[5] = f3;
        fArr[4] = f3;
        float f4 = this.y;
        fArr[7] = f4;
        fArr[6] = f4;
    }

    private void D(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cu);
        float dimension = obtainStyledAttributes.getDimension(0, n);
        this.u = dimension;
        if (dimension != 0.0f) {
            this.x = dimension;
            this.y = dimension;
            this.z = dimension;
            this.A = dimension;
        } else {
            this.x = obtainStyledAttributes.getDimension(2, 0.0f);
            this.y = obtainStyledAttributes.getDimension(1, 0.0f);
            this.z = obtainStyledAttributes.getDimension(4, 0.0f);
            this.A = obtainStyledAttributes.getDimension(3, 0.0f);
        }
        obtainStyledAttributes.recycle();
    }

    public RoundedCornerConstraintLayout o(float f) {
        this.u = f;
        this.x = f;
        this.y = f;
        this.z = f;
        this.A = f;
        C();
        return this;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        RectF rectF = this.w;
        if (rectF == null) {
            this.w = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        } else {
            rectF.right = getWidth();
            this.w.bottom = getHeight();
        }
        Bundle bundle = (Bundle) parcelable;
        float[] floatArray = bundle.getFloatArray("data_radii");
        this.t = floatArray;
        if (floatArray != null) {
            this.x = floatArray[0];
            this.z = floatArray[2];
            this.A = floatArray[4];
            this.y = floatArray[6];
        }
        super.onRestoreInstanceState(bundle.getParcelable("super_data"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("super_data", super.onSaveInstanceState());
        bundle.putFloatArray("data_radii", this.t);
        return bundle;
    }

    public RoundedCornerConstraintLayout q(float f) {
        this.y = f;
        C();
        return this;
    }

    public RoundedCornerConstraintLayout r(float f) {
        this.z = f;
        C();
        return this;
    }

    public RoundedCornerConstraintLayout s(float f) {
        this.A = f;
        C();
        return this;
    }

    public RoundedCornerConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        B(context, attributeSet);
    }

    private void B(Context context, AttributeSet attributeSet) {
        D(context, attributeSet);
        this.t = new float[8];
        C();
        this.v = new Path();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.save();
        this.v.reset();
        if (this.w == null) {
            this.w = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
        this.v.addRoundRect(this.w, this.t, Path.Direction.CW);
        canvas.clipPath(this.v);
        super.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.w;
        if (rectF == null) {
            this.w = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            return;
        }
        rectF.right = getWidth();
        this.w.bottom = getHeight();
    }

    public float getRadius() {
        return this.u;
    }

    public float getRadiusLeftBottom() {
        return this.y;
    }

    public float getRadiusLeftTop() {
        return this.x;
    }

    public float getRadiusRightBottom() {
        return this.A;
    }

    public float getRadiusRightTop() {
        return this.z;
    }
}
