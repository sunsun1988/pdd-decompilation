package com.xunmeng.pinduoduo.business_ui.components.btn;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.aimi.android.common.auth.b;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.c;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.d;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.e;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.f;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.g;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.h;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.i;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.j;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.k;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.m;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.n;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.o;

/* loaded from: classes3.dex */
public class PddButtonDesign extends TextView {
    private static final int g = ScreenUtil.dip2px(12.0f);
    private static final int h = ScreenUtil.dip2px(12.0f);

    /* renamed from: a  reason: collision with root package name */
    private String f8866a;
    private String b;
    private String c;
    private String d;
    private boolean e;
    private o f;

    public PddButtonDesign(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private String getBtnMode() {
        return this.b + this.c + this.f8866a;
    }

    private void i(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.bP);
        if (obtainStyledAttributes != null) {
            this.f8866a = obtainStyledAttributes.getString(0);
            this.b = obtainStyledAttributes.getString(1);
            this.c = obtainStyledAttributes.getString(2);
            this.d = obtainStyledAttributes.getString(4);
            boolean z = obtainStyledAttributes.getBoolean(3, false);
            this.e = z;
            if (z) {
                this.e = b.S();
            }
            j();
            k();
            obtainStyledAttributes.recycle();
        }
    }

    private void k() {
        o oVar = this.f;
        if (oVar != null) {
            setTextColor(oVar.c(false));
            if (!TextUtils.isEmpty(this.d) && this.f.h() > 0) {
                setTextSize(1, this.f.h());
            } else {
                setTextSize(1, this.f.d());
            }
            setIncludeFontPadding(false);
            setClickable(true);
            setGravity(17);
            setBackgroundResource(this.f.e());
            setMinWidth(this.f.g());
            if (!TextUtils.isEmpty(this.d) && this.f.i() > 0) {
                setPadding(this.f.i(), 0, this.f.i(), 0);
            } else {
                setPadding(this.f.f(), 0, this.f.f(), 0);
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_set_btn_max_line_one_4870", false)) {
                setMaxLines(1);
                setEllipsize(TextUtils.TruncateAt.valueOf("END"));
            }
            if (Build.VERSION.SDK_INT >= 23) {
                setHyphenationFrequency(0);
            }
        }
    }

    @Override // android.view.View
    public void layout(int i, int i2, int i3, int i4) {
        o oVar = this.f;
        if (oVar != null && ((oVar instanceof com.xunmeng.pinduoduo.business_ui.components.btn.ui.b) || (oVar instanceof d) || (oVar instanceof c))) {
            int i5 = g;
            super.layout(i + i5, i2, i3 + i5, i4);
            return;
        }
        super.layout(i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        o oVar = this.f;
        if (oVar != null) {
            super.onMeasure(oVar.a(i), this.f.b(i2));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public PddButtonDesign(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i(context, attributeSet);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void j() {
        char c;
        String btnMode = getBtnMode();
        switch (l.i(btnMode)) {
            case 48657:
                if (l.R(btnMode, "111")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 49587:
                if (l.R(btnMode, "201")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 49589:
                if (l.R(btnMode, "203")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 49618:
                if (l.R(btnMode, "211")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50550:
                if (l.R(btnMode, "303")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 50579:
                if (l.R(btnMode, "311")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 50580:
                if (l.R(btnMode, "312")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 51509:
                if (l.R(btnMode, "401")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 51511:
                if (l.R(btnMode, "403")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 51540:
                if (l.R(btnMode, "411")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 52501:
                if (l.R(btnMode, "511")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 52502:
                if (l.R(btnMode, "512")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 53433:
                if (l.R(btnMode, "603")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 54457:
                if (l.R(btnMode, "724")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                this.f = new com.xunmeng.pinduoduo.business_ui.components.btn.ui.a(getContext());
                return;
            case 1:
                this.f = new com.xunmeng.pinduoduo.business_ui.components.btn.ui.b(getContext());
                return;
            case 2:
                this.f = new c(getContext());
                return;
            case 3:
                this.f = new d(getContext());
                return;
            case 4:
                this.f = new e(getContext());
                return;
            case 5:
                this.f = new g(getContext());
                return;
            case 6:
                this.f = new h(getContext());
                return;
            case 7:
                this.f = new i(getContext());
                return;
            case '\b':
                this.f = new j(getContext(), this.e);
                return;
            case '\t':
                this.f = new k(getContext());
                return;
            case '\n':
                this.f = new com.xunmeng.pinduoduo.business_ui.components.btn.ui.l(getContext());
                return;
            case 11:
                this.f = new m(getContext());
                return;
            case '\f':
                this.f = new n(getContext());
                return;
            case '\r':
                this.f = new f(getContext(), this.e);
                return;
            default:
                if (!NewAppConfig.debuggable()) {
                    return;
                }
                throw new IllegalArgumentException("no btn type");
        }
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        CharSequence text = super.getText();
        if (text == null) {
            return com.pushsdk.a.d;
        }
        return text;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            setPressed(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        o oVar = this.f;
        if (oVar != null && (oVar instanceof f)) {
            setTextColor(oVar.c(z));
        }
    }
}
