package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.os.Build;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import com.xunmeng.core.log.Logger;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AutoScaleTextView extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    private float f16235a;
    private float b;
    private Paint d;

    private void e(String str, int i) {
        if (i > 0 && str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 0) {
            int paddingLeft = (i - getPaddingLeft()) - getPaddingRight();
            Logger.logD("AutoScaleTextview", "targetWidth = " + paddingLeft, "0");
            this.d.set(getPaint());
            this.d.setTextSize(this.f16235a);
            float f = (float) paddingLeft;
            if (com.xunmeng.pinduoduo.aop_defensor.h.b(this.d, str) <= f) {
                setTextSize(0, this.f16235a);
                return;
            }
            float f2 = this.b;
            float f3 = this.f16235a;
            Logger.logD("AutoScaleTextview", "this.preferredTextSize = " + f3 + ", this.minTextSize = " + f2, "0");
            while (f3 - f2 > 0.5f) {
                float f4 = (f3 + f2) / 2.0f;
                this.d.setTextSize(f4);
                if (com.xunmeng.pinduoduo.aop_defensor.h.b(this.d, str) >= f) {
                    f3 = f4;
                } else {
                    f2 = f4;
                }
            }
            Logger.logD("AutoScaleTextview", "this.minTextSize = " + f2, "0");
            setTextSize(0, f2);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != i3) {
            e(getText().toString(), i);
        }
    }

    public AutoScaleTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.pdd_res_0x7f040338);
    }

    public AutoScaleTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new Paint();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.dQ, i, 0);
        this.b = obtainStyledAttributes.getDimension(0, 10.0f);
        obtainStyledAttributes.recycle();
        this.f16235a = getTextSize();
        Logger.logD("AutoScaleTextview", "this.preferredTextSize = " + this.f16235a + ", this.minTextSize = " + this.b, "0");
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        e(charSequence.toString(), getWidth());
    }

    public void setMinTextSize(float f) {
        this.b = f;
    }
}
