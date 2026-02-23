package com.xunmeng.pinduoduo.business_ui.components.tag;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.PaintDrawable;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* loaded from: classes3.dex */
public class PddTagDesign extends AppCompatTextView {
    private static final int f = ScreenUtil.dip2px(2.0f);

    /* renamed from: a  reason: collision with root package name */
    private String f8875a;
    private String b;
    private int d;
    private int e;
    private a g;

    public PddTagDesign(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    private void h(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.bX);
        if (obtainStyledAttributes != null) {
            this.f8875a = obtainStyledAttributes.getString(2);
            this.b = obtainStyledAttributes.getString(1);
            this.d = obtainStyledAttributes.getColor(0, 341407469);
            this.e = obtainStyledAttributes.getColor(3, -10914328);
            obtainStyledAttributes.recycle();
            i();
        }
    }

    private void i() {
        char c;
        String str = this.f8875a + this.b;
        int i = l.i(str);
        if (i != 1569) {
            if (i != 1570) {
                if (i != 1598) {
                    if (i != 1599) {
                        if (i == 1602 && l.R(str, "24")) {
                            c = 4;
                        }
                        c = 65535;
                    } else {
                        if (l.R(str, "21")) {
                            c = 2;
                        }
                        c = 65535;
                    }
                } else {
                    if (l.R(str, "20")) {
                        c = 3;
                    }
                    c = 65535;
                }
            } else {
                if (l.R(str, "13")) {
                    c = 1;
                }
                c = 65535;
            }
        } else {
            if (l.R(str, "12")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c != 4) {
                            if (NewAppConfig.debuggable()) {
                                throw new IllegalArgumentException("no tag type");
                            }
                            return;
                        }
                        this.g = new b(getContext());
                        return;
                    }
                    this.g = new d(getContext());
                    return;
                }
                this.g = new c(getContext());
                return;
            }
            this.g = new e(getContext());
            return;
        }
        this.g = new f(getContext());
    }

    private void j() {
        if (this.g != null) {
            k();
            l();
            m();
            setIncludeFontPadding(false);
            setGravity(17);
            setMaxLines(1);
            int i = f;
            setPadding(i, 0, i, 0);
        }
    }

    private void k() {
        setTextSize(1, this.g.e());
    }

    private void l() {
        a aVar = this.g;
        if (aVar instanceof b) {
            setTextColor(this.e);
        } else {
            setTextColor(aVar.g());
        }
    }

    private void m() {
        a aVar = this.g;
        if (aVar instanceof b) {
            PaintDrawable paintDrawable = new PaintDrawable(this.d);
            paintDrawable.setCornerRadius(2.0f);
            setBackgroundDrawable(paintDrawable);
            return;
        }
        setBackgroundDrawable(aVar.f());
    }

    public PddTagDesign(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        h(context, attributeSet);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.g.d(), 1073741824));
    }
}
