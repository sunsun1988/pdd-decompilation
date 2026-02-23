package com.xunmeng.pinduoduo.review.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.share.a;
import com.xunmeng.pinduoduo.review.utils.r;
import com.xunmeng.pinduoduo.review.utils.t;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class BrowserPriceView extends FrameLayout implements View.OnClickListener {
    private static final int e = com.xunmeng.android_ui.a.a.n;
    private Context f;
    private int g;
    private TextView h;
    private TextView i;
    private TextView j;
    private TextView k;
    private TextView l;
    private TextView m;
    private IconSVGView n;
    private TextView o;
    private TextView p;
    private View q;
    private com.xunmeng.pinduoduo.goods.share.a r;
    private a s;
    private com.xunmeng.pinduoduo.goods.v.d t;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        int m();

        void n();

        void o();

        void p();

        void q();

        void r();

        void s();
    }

    public BrowserPriceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int getTagGap() {
        if (this.p.getVisibility() != 0 && this.o.getVisibility() != 0) {
            return 0;
        }
        return e;
    }

    private void v(com.xunmeng.pinduoduo.goods.share.a aVar) {
        int i;
        int i2;
        boolean z;
        int i3 = aVar.h;
        this.h.setTextColor(i3);
        this.i.setTextColor(i3);
        this.j.setTextColor(i3);
        this.l.setTextColor(i3);
        String str = aVar.f16165a;
        SpannableStringBuilder h = t.h(aVar.j(), 0);
        if (!TextUtils.isEmpty(h)) {
            this.l.setVisibility(8);
            t.b(this.h, h);
        } else {
            String str2 = null;
            if (!TextUtils.isEmpty(str)) {
                str2 = "¥";
            }
            this.h.setTextSize(1, 15.0f);
            t.b(this.h, str);
            this.l.setTextSize(1, 16.0f);
            t.b(this.l, str2);
        }
        SpannableStringBuilder h2 = t.h(aVar.k(), 0);
        if (!TextUtils.isEmpty(h2)) {
            t.b(this.i, h2);
        } else {
            this.i.setTextSize(1, 28.0f);
            t.b(this.i, aVar.b);
        }
        t.b(this.j, aVar.d);
        this.k.setTextColor(aVar.i);
        this.k.getPaint().setFlags(17);
        t.b(this.k, aVar.c);
        t.b(this.p, aVar.f);
        t.b(this.o, aVar.e);
        int i4 = this.g;
        a aVar2 = this.s;
        if (aVar2 != null) {
            i = aVar2.m();
        } else {
            i = 0;
        }
        int i5 = i4 - i;
        int c = t.c(this.h);
        int c2 = t.c(this.j);
        int c3 = t.c(this.o);
        int c4 = t.c(this.p);
        int c5 = t.c(this.i);
        int tagGap = (i5 - (((c + c2) + c3) + c4)) - getTagGap();
        a.b bVar = aVar.g;
        if (bVar != null && !bVar.e) {
            i2 = w(bVar, tagGap - c5) + c5;
            z = true;
        } else {
            i2 = tagGap;
            z = false;
        }
        if (i2 > 0 && i2 < c5) {
            if (this.i.getText() != null) {
                TextView textView = this.i;
                l.O(textView, textView.getText().toString());
            }
            int dip2px = i2 - ScreenUtil.dip2px(2.0f);
            this.i.setMaxWidth(dip2px);
            t.i(this.i, dip2px, 15, 28, 1);
        }
        int c6 = t.c(this.k);
        if (!z && tagGap - c5 >= c6) {
            this.k.setVisibility(0);
        } else {
            this.k.setVisibility(8);
        }
        requestLayout();
        invalidate();
    }

    private int w(a.b bVar, int i) {
        String c;
        if (TextUtils.isEmpty(bVar.c)) {
            l.T(this.q, 8);
        } else {
            this.q.setOnClickListener(this);
            l.T(this.q, 0);
        }
        int i2 = bVar.d;
        this.m.setTextColor(i2);
        if (bVar.f()) {
            this.n.setVisibility(8);
            t.g(this.m, com.xunmeng.android_ui.a.a.i);
        } else {
            this.n.setVisibility(0);
            t.g(this.m, com.xunmeng.android_ui.a.a.j);
            this.n.setSVG(58903, com.xunmeng.android_ui.a.a.j, i2, i2);
        }
        int c2 = t.c(this.n);
        int i3 = i - c2;
        String str = bVar.b;
        String str2 = bVar.f16167a;
        if (!TextUtils.isEmpty(str2)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int m = l.m(str2);
            spannableStringBuilder.append((CharSequence) str2).append((CharSequence) " ").setSpan(x(i2), m, m + 1, 33);
            spannableStringBuilder.append((CharSequence) str);
            t.b(this.m, spannableStringBuilder);
            com.xunmeng.pinduoduo.goods.utils.b.A(this.m, Math.max(ScreenUtil.dip2px(89.0f) - c2, i3));
        } else {
            t.b(this.m, str);
            int c3 = t.c(this.m);
            if (str != null && i3 < c3) {
                int d = d(str);
                String charSequence = TextUtils.ellipsize(str, this.m.getPaint(), i3, TextUtils.TruncateAt.END).toString();
                if (d >= l.m(charSequence) && (c = c(str)) != null) {
                    charSequence = c + ImString.getString((int) R.string.app_review_text_ellipsize_end);
                }
                if (!TextUtils.isEmpty(charSequence)) {
                    t.b(this.m, charSequence);
                }
            }
        }
        int c4 = t.c(this.m);
        this.m.forceLayout();
        return (i - c4) - c2;
    }

    private com.xunmeng.pinduoduo.goods.v.d x(int i) {
        com.xunmeng.pinduoduo.goods.v.d dVar = this.t;
        if (dVar == null) {
            int dip2px = ScreenUtil.dip2px(0.5f);
            int dip2px2 = ScreenUtil.dip2px(4.0f);
            dVar = new com.xunmeng.pinduoduo.goods.v.d(dip2px2, dip2px2, dip2px, ScreenUtil.dip2px(9.0f), i, i);
            this.t = dVar;
        }
        dVar.a(i, i);
        return dVar;
    }

    private void y() {
        if (this.s == null) {
            return;
        }
        if (this.p.getVisibility() == 0) {
            this.s.n();
        }
        if (this.o.getVisibility() == 0) {
            this.s.o();
        }
        if (this.m.getVisibility() == 0) {
            this.s.p();
        }
    }

    public void b(com.xunmeng.pinduoduo.goods.share.a aVar) {
        if (aVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Fh", "0");
            setVisibility(8);
            return;
        }
        this.r = aVar;
        setVisibility(0);
        v(aVar);
        y();
    }

    public BrowserPriceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        u(context, attributeSet);
    }

    public static String c(String str) {
        int d = d(str);
        if (d >= 0) {
            return i.b(str, 0, d + 1);
        }
        return null;
    }

    public static int d(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        char[] p = l.p(str);
        int length = p.length;
        for (int i = 0; i < length; i++) {
            if (Character.isDigit(l.f(p, i))) {
                return i;
            }
        }
        return -1;
    }

    private void u(Context context, AttributeSet attributeSet) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c042f, this);
        this.f = context;
        this.g = ScreenUtil.getDisplayWidth(context);
        this.h = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a7c);
        this.i = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a6f);
        this.j = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a7f);
        this.k = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091952);
        this.l = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b06);
        this.m = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a80);
        this.n = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f0908ab);
        this.o = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a93);
        this.p = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a07);
        this.q = inflate.findViewById(R.id.pdd_res_0x7f091cbc);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        if (view == this.q) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Fi", "0");
            a aVar = this.s;
            if (aVar != null) {
                aVar.q();
            }
            a.b bVar = this.r.g;
            if (bVar == null) {
                return;
            }
            String str = bVar.c;
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.review.utils.f.g(str, null, r.c(this.f), null, false);
            }
        } else if (view == this.p) {
            if (this.s != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Fj", "0");
                this.s.s();
            }
        } else if (view == this.o && this.s != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Fk", "0");
            this.s.r();
        }
    }

    public BrowserPriceView a(a aVar) {
        this.s = aVar;
        return this;
    }
}
