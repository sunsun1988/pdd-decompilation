package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.widget.AppCompatTextView;
import android.text.Spannable;
import android.util.AttributeSet;
import com.xunmeng.core.log.Logger;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AutoScaleTextViewV2 extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    private float f16236a;
    private float b;
    private Paint d;
    private boolean e;

    private void f(CharSequence charSequence, int i) {
        int i2;
        Drawable drawable;
        if (this.e && i > 0 && charSequence != null && com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence) != 0) {
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                com.xunmeng.pinduoduo.goods.v.c[] cVarArr = (com.xunmeng.pinduoduo.goods.v.c[]) spannable.getSpans(0, spannable.length(), com.xunmeng.pinduoduo.goods.v.c.class);
                if (cVarArr != null && cVarArr.length > 0) {
                    i2 = 0;
                    for (com.xunmeng.pinduoduo.goods.v.c cVar : cVarArr) {
                        if (cVar != null && (drawable = cVar.getDrawable()) != null) {
                            i2 += drawable.getIntrinsicWidth();
                        }
                    }
                } else {
                    i2 = 0;
                }
                com.xunmeng.pinduoduo.widget.o[] oVarArr = (com.xunmeng.pinduoduo.widget.o[]) spannable.getSpans(0, spannable.length(), com.xunmeng.pinduoduo.widget.o.class);
                if (oVarArr != null && oVarArr.length > 0) {
                    for (com.xunmeng.pinduoduo.widget.o oVar : oVarArr) {
                        if (oVar != null) {
                            i2 += oVar.c;
                        }
                    }
                }
            } else {
                i2 = 0;
            }
            int paddingLeft = (i - getPaddingLeft()) - getPaddingRight();
            Logger.logD("AutoScaleTextview", "targetWidth = " + paddingLeft, "0");
            this.d.set(getPaint());
            this.d.setTextSize(this.f16236a);
            float f = (float) i2;
            float f2 = paddingLeft;
            if (this.d.measureText(charSequence, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence)) + f <= f2) {
                setTextSize(0, this.f16236a);
                return;
            }
            float f3 = this.b;
            float f4 = this.f16236a;
            Logger.logD("AutoScaleTextview", "this.preferredTextSize = " + f4 + ", this.minTextSize = " + f3, "0");
            while (f4 - f3 > 0.5f) {
                float f5 = (f4 + f3) / 2.0f;
                this.d.setTextSize(f5);
                if (this.d.measureText(charSequence, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence)) + f >= f2) {
                    f4 = f5;
                } else {
                    f3 = f5;
                }
            }
            Logger.logD("AutoScaleTextview", "this.minTextSize = " + f3, "0");
            setTextSize(0, f3);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != i3) {
            f(getText(), i);
        }
    }

    public AutoScaleTextViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.pdd_res_0x7f040338);
    }

    public AutoScaleTextViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = true;
        this.d = new Paint();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.dQ, i, 0);
        this.b = obtainStyledAttributes.getDimension(0, 10.0f);
        obtainStyledAttributes.recycle();
        this.f16236a = getTextSize();
        Logger.logI("AutoScaleTextview", "this.preferredTextSize = " + this.f16236a + ", this.minTextSize = " + this.b, "0");
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        f(charSequence, getWidth());
    }

    public void setMinTextSize(float f) {
        this.b = f;
    }

    public void setRefitTextEnable(boolean z) {
        this.e = z;
    }
}
