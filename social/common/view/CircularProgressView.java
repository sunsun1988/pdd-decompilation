package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.amui.a.b;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CircularProgressView extends View {
    private Paint b;
    private Paint c;
    private RectF d;
    private int[] e;
    private int f;
    private int g;
    private a h;
    private boolean i;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(int i);

        void b(int i, float f);
    }

    public CircularProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(TypedArray typedArray) {
        this.b.setStrokeWidth(typedArray.getDimension(1, 5.0f));
        this.b.setColor(typedArray.getColor(0, -3355444));
        this.c.setStrokeWidth(typedArray.getDimension(6, 10.0f));
        this.c.setColor(typedArray.getColor(3, -16776961));
        int color = typedArray.getColor(5, -1);
        int color2 = typedArray.getColor(4, -1);
        if (color != -1 && color2 != -1) {
            this.e = new int[]{color, color2};
        } else {
            this.e = null;
        }
        this.f = typedArray.getInteger(7, 0);
        this.g = typedArray.getInteger(2, 100);
        typedArray.recycle();
    }

    public void setBackColor(int i) {
        this.b.setColor(ContextCompat.getColor(getContext(), i));
        invalidate();
    }

    public void setBackWidth(int i) {
        this.b.setStrokeWidth(i);
        invalidate();
    }

    public void setProgColor(int i) {
        this.c.setColor(ContextCompat.getColor(getContext(), i));
        this.c.setShader(null);
        invalidate();
    }

    public void setProgColor(int[] iArr) {
        if (iArr != null && iArr.length >= 2) {
            this.e = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.e[i] = ContextCompat.getColor(getContext(), com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i));
            }
            this.c.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredWidth(), this.e, (float[]) null, Shader.TileMode.MIRROR));
            invalidate();
        }
    }

    public void setProgWidth(int i) {
        this.c.setStrokeWidth(i);
        invalidate();
    }

    public void setProgress(int i) {
        this.f = i;
        invalidate();
    }

    public CircularProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        final TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.ab);
        Paint paint = new Paint();
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.b.setStrokeCap(Paint.Cap.ROUND);
        this.b.setAntiAlias(true);
        this.b.setDither(true);
        Paint paint2 = new Paint();
        this.c = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.c.setAntiAlias(true);
        this.c.setDither(true);
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, obtainStyledAttributes) { // from class: com.xunmeng.pinduoduo.social.common.view.m
            private final CircularProgressView b;
            private final TypedArray c;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.a(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = obtainStyledAttributes;
            }
        }).c("CircularProgressView");
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawArc(this.d, 0.0f, 360.0f, false, this.b);
        float f = (this.f * 1.0f) / this.g;
        canvas.drawArc(this.d, 275.0f, f * 360.0f, false, this.c);
        if (!this.i) {
            a aVar = this.h;
            if (aVar != null) {
                aVar.a(this.f);
            }
            this.i = true;
        }
        if (f == 1.0f) {
            this.i = false;
        }
        a aVar2 = this.h;
        if (aVar2 != null) {
            aVar2.b(this.f, f);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int min = (int) (Math.min(measuredWidth, measuredHeight) - Math.max(this.b.getStrokeWidth(), this.c.getStrokeWidth()));
        int paddingLeft = getPaddingLeft() + ((measuredWidth - min) / 2);
        int paddingTop = getPaddingTop() + ((measuredHeight - min) / 2);
        this.d = new RectF(paddingLeft, paddingTop, paddingLeft + min, paddingTop + min);
        int[] iArr = this.e;
        if (iArr != null && iArr.length > 1) {
            this.c.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredWidth(), this.e, (float[]) null, Shader.TileMode.MIRROR));
        }
    }

    public void setMax(int i) {
        this.g = i;
    }

    public void setOnProgressListener(a aVar) {
        this.h = aVar;
    }

    public int getProgress() {
        return this.f;
    }
}
