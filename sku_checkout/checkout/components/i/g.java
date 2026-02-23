package com.xunmeng.pinduoduo.sku_checkout.checkout.components.i;

import android.os.Handler;
import android.os.Message;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.checkout_core.data.GoodVO;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21319a;
    public com.xunmeng.pinduoduo.sku_checkout.g.a c;
    private TextView k;
    private TextView l;
    private final TextView m;
    private TextView n;
    private ViewGroup o;
    private CharSequence r;
    private CharSequence s;
    boolean b = false;
    private boolean p = false;
    private int q = 14;
    private boolean u = com.xunmeng.pinduoduo.sku_checkout.i.a.bX();
    private boolean v = com.xunmeng.pinduoduo.sku_checkout.i.a.ct();
    public a d = new a() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.g.1
        @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.g.a
        public int a() {
            return 0;
        }
    };
    private PddHandler t = HandlerBuilder.generateMain(ThreadBiz.Checkout).noLog().callback(this).build();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        int a();
    }

    private boolean B(String str) {
        float f;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f21319a, false, 12849);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        float a2 = this.d.a() - ScreenUtil.dip2px(16.0f);
        float measureText = this.n.getPaint().measureText(str);
        float f2 = 0.0f;
        if (!TextUtils.isEmpty(this.k.getText()) && this.k.getVisibility() == 0) {
            f = com.xunmeng.pinduoduo.sku_checkout.i.e.g(this.k.getText(), this.k.getPaint());
        } else {
            f = 0.0f;
        }
        if (!TextUtils.isEmpty(this.l.getText()) && this.l.getVisibility() == 0) {
            f2 = com.xunmeng.pinduoduo.sku_checkout.i.e.g(this.l.getText(), this.l.getPaint());
        }
        return a2 > (measureText + f) + f2;
    }

    private String C(long j, long j2) {
        String h;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j), new Long(j2)}, this, f21319a, false, 12850);
        if (c.f1422a) {
            return (String) c.b;
        }
        long j3 = j - j2;
        if (j3 <= 0) {
            return com.pushsdk.a.d;
        }
        if (j3 <= 86400000) {
            int[] differenceInt = DateUtil.getDifferenceInt(j2, j);
            h = com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%02d:%02d:%02d", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(differenceInt, 0)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(differenceInt, 1)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(differenceInt, 2)));
        } else {
            int i = (int) (j3 / 86400000);
            h = com.xunmeng.pinduoduo.aop_defensor.h.h("%1$s天%2$s小时", String.valueOf(i), String.valueOf((int) (((j3 - ((BotDateUtil.DAY * i) * 1000)) / 3600) / 1000)));
        }
        return "剩" + h;
    }

    private void D() {
        if (com.android.efix.d.c(new Object[0], this, f21319a, false, 12852).f1422a) {
            return;
        }
        this.n.setVisibility(8);
    }

    private void E() {
        CharSequence text;
        if (!com.android.efix.d.c(new Object[0], this, f21319a, false, 12853).f1422a && com.xunmeng.pinduoduo.sku_checkout.i.a.aK() && (text = this.k.getText()) != null) {
            String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(text.toString(), "-");
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < k.length; i++) {
                String str = k[i];
                String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "\\.");
                int length = k2.length;
                String str2 = com.pushsdk.a.d;
                if (length == 2) {
                    StringBuilder sb = new StringBuilder();
                    if (i != 0) {
                        str2 = " - ";
                    }
                    sb.append(str2);
                    sb.append(k2[0]);
                    arrayList.add(F(sb.toString(), 19));
                    arrayList.add(F("." + k2[1], 16));
                } else {
                    if (i != 0) {
                        str2 = " - ";
                    }
                    arrayList.add(F(str2, 19));
                    arrayList.add(F(str, 19));
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, v.f(arrayList, com.xunmeng.pinduoduo.aop_defensor.h.a("#e02e24"), this.k, false, true));
        }
    }

    private DisplayItem F(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f21319a, false, 12855);
        if (c.f1422a) {
            return (DisplayItem) c.b;
        }
        DisplayItem displayItem = new DisplayItem();
        displayItem.setDisplayType(0);
        displayItem.setText(str);
        displayItem.setFontColor("#e02e24");
        displayItem.setFontSize(i);
        return displayItem;
    }

    private void G(TextView textView) {
        if (com.android.efix.d.c(new Object[]{textView}, this, f21319a, false, 12856).f1422a) {
            return;
        }
        this.o.removeView(textView);
        this.o.addView(textView, 0);
        ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).width = -2;
    }

    private void H() {
        if (!com.android.efix.d.c(new Object[0], this, f21319a, false, 12858).f1422a && !TextUtils.isEmpty(this.k.getText()) && !TextUtils.isEmpty(this.l.getText())) {
            String charSequence = this.k.getText().toString();
            float a2 = this.d.a() - ScreenUtil.dip2px(8.0f);
            float g = com.xunmeng.pinduoduo.sku_checkout.i.e.g(this.l.getText(), this.l.getPaint());
            float measureText = this.k.getPaint().measureText(charSequence);
            if (!this.b) {
                if (g + measureText > a2) {
                    this.l.setVisibility(8);
                    this.m.setVisibility(0);
                    return;
                }
                this.l.setVisibility(0);
                this.m.setVisibility(8);
                return;
            }
            this.m.setVisibility(8);
            this.k.setTextSize(1, this.q);
            if (g + this.k.getPaint().measureText(charSequence) > a2) {
                this.k.setVisibility(8);
            }
        }
    }

    private boolean I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21319a, false, 12862);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.k.getCurrentTextColor() == -10987173;
    }

    private CharSequence J() {
        String G;
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21319a, false, 12864);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        if (this.c.bG()) {
            G = "单买价";
        } else {
            G = this.c.G();
        }
        if (I()) {
            return G + ((Object) this.s);
        }
        if (this.c.al() > 1 && K() && this.c.bJ() != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String str = this.c.al() + "件 ";
            String str2 = str + ((Object) this.s);
            SpannableString spannableString = new SpannableString(str2);
            spannableString.setSpan(new AbsoluteSizeSpan(17, true), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 33);
            spannableString.setSpan(new AbsoluteSizeSpan(19, true), com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1, com.xunmeng.pinduoduo.aop_defensor.l.m(str2), 33);
            return spannableString;
        }
        return this.r;
    }

    private boolean K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21319a, false, 12867);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.a(this.c.aa())).h(o.f21327a).h(p.f21328a).h(q.f21329a).j(0)) == 1;
    }

    private void L() {
        if (com.android.efix.d.c(new Object[0], this, f21319a, false, 12870).f1422a) {
            return;
        }
        this.l.setVisibility(8);
        this.m.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, com.pushsdk.a.d);
    }

    private CharSequence M(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, TextView textView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, textView}, this, f21319a, false, 12875);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = bVar.m;
        List list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(r.f21330a).h(s.f21331a).j(null)).h(t.f21332a).j(null);
        GoodVO.RichSpan richSpan = (GoodVO.RichSpan) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(u.f21333a).h(j.f21322a).j(null);
        ArrayList arrayList = new ArrayList();
        if (richSpan != null) {
            arrayList.add(richSpan);
        }
        long c2 = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(k.f21323a).h(l.f21324a).j(1L));
        if (!com.xunmeng.pinduoduo.sku_checkout.i.a.o() || c2 <= 1) {
            return null;
        }
        if ((list == null || list.isEmpty()) && arrayList.isEmpty()) {
            return null;
        }
        if (list == null || list.isEmpty()) {
            list = arrayList;
        }
        return v.c(list, this.o.getResources().getColor(R.color.pdd_res_0x7f060351), textView);
    }

    private boolean N(List<GoodVO.RichSpan> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f21319a, false, 12883);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (list == null || list.isEmpty() || !K()) {
            return false;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, v.f(list, this.k.getResources().getColor(R.color.pdd_res_0x7f060351), this.k, true, true));
        return true;
    }

    private void O(List<DisplayItem> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f21319a, false, 12885).f1422a && list != null && !list.isEmpty()) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 1) {
                ((DisplayItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).setFontSize(15);
                return;
            }
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
                DisplayItem displayItem = (DisplayItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                if (!TextUtils.isEmpty(displayItem.getUrl())) {
                    displayItem.setMargins(Arrays.asList(0, 0, 4, -1));
                }
                displayItem.setBold(true);
            }
        }
    }

    private void w(boolean z, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), aVar}, this, f21319a, false, 12836).f1422a) {
            return;
        }
        if (this.l.getVisibility() == 0 && !this.p) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.b = z3;
        if (z3) {
            y();
        } else {
            View childAt = this.o.getChildAt(0);
            TextView textView = this.k;
            if (childAt != textView) {
                G(textView);
                ((ViewGroup.MarginLayoutParams) this.l.getLayoutParams()).leftMargin = ScreenUtil.dip2px(8.0f);
            }
            this.k.getPaint().setFakeBoldText(true);
            this.k.setTextSize(1, 19.0f);
            this.k.setTextColor(this.o.getResources().getColor(R.color.pdd_res_0x7f060351));
            this.k.setPadding(0, 0, 0, 0);
            this.l.setPadding(0, 0, 0, ScreenUtil.dip2px(2.0f));
            this.l.setTextSize(1, 15.0f);
            CharSequence M = M(this.c.aZ(), this.l);
            if (M != null && com.xunmeng.pinduoduo.aop_defensor.l.t(M) > 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, M);
            }
        }
        List<GoodVO.RichSpan> list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(h.f21320a).h(i.f21321a).j(null);
        if (list != null && !I() && this.c.bJ() != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    GoodVO.RichSpan richSpan = (GoodVO.RichSpan) V.next();
                    if (5 == richSpan.getRichType() || 101 == richSpan.getRichType()) {
                        richSpan.setMarginTop(1);
                    }
                }
            }
            z4 = N(list);
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.aV() && !z3) {
                String charSequence = this.k.getText().toString();
                if (!TextUtils.isEmpty(charSequence) && !charSequence.startsWith("¥")) {
                    this.k.getPaint().setFakeBoldText(false);
                }
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, J());
            z4 = false;
        }
        if (z3) {
            CharSequence M2 = M(this.c.aZ(), this.k);
            if (M2 != null && com.xunmeng.pinduoduo.aop_defensor.l.t(M2) > 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, M2);
            }
        } else if (!z4) {
            E();
        }
        this.k.setVisibility(0);
        if (!x(aVar)) {
            H();
            this.t.sendEmptyMessage("PriceHelper#setCountDownText", 1);
        }
    }

    private boolean x(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.m mVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, f21319a, false, 12839);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aVar != null && ((int) this.c.aZ().au("show_price_extra_display", 0)) == 1 && (mVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.m) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(n.f21326a).j(null)) != null && mVar.f21520a != 5) {
            List<DisplayItem> b = mVar.b();
            if (this.u && b != null && com.xunmeng.pinduoduo.aop_defensor.l.u(b) != 0) {
                float a2 = this.d.a() - ScreenUtil.dip2px(8.0f);
                if (!this.b) {
                    float g = com.xunmeng.pinduoduo.sku_checkout.i.e.g(this.k.getText(), this.k.getPaint());
                    SpannableStringBuilder f = v.f(b, 14691876, this.l, true, false);
                    if (g <= a2 - com.xunmeng.pinduoduo.sku_checkout.i.e.g(f, this.l.getPaint()) && !TextUtils.isEmpty(f) && this.c.bJ() != null) {
                        this.l.setVisibility(0);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, f);
                    } else {
                        this.l.setVisibility(8);
                    }
                } else {
                    float g2 = com.xunmeng.pinduoduo.sku_checkout.i.e.g(this.l.getText(), this.l.getPaint());
                    SpannableStringBuilder f2 = v.f(b, 14691876, this.k, true, false);
                    if (com.xunmeng.pinduoduo.sku_checkout.i.e.g(f2, this.k.getPaint()) <= a2 - g2 && this.c.bJ() != null) {
                        this.k.setVisibility(0);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, f2);
                    } else {
                        this.k.setVisibility(8);
                    }
                }
                if (this.v && this.l.getVisibility() == 0 && !TextUtils.isEmpty(this.l.getText())) {
                    this.m.setVisibility(8);
                }
                return true;
            }
        }
        return false;
    }

    private void y() {
        if (com.android.efix.d.c(new Object[0], this, f21319a, false, 12842).f1422a) {
            return;
        }
        View childAt = this.o.getChildAt(0);
        TextView textView = this.l;
        if (childAt != textView) {
            G(textView);
            ((ViewGroup.MarginLayoutParams) this.k.getLayoutParams()).leftMargin = ScreenUtil.dip2px(8.0f);
        }
        this.k.setTextColor(-10987173);
        this.k.setTextSize(1, 14.0f);
        this.k.getPaint().setFakeBoldText(false);
        this.k.setPadding(0, 0, 0, ScreenUtil.dip2px(3.0f));
        this.l.setPadding(0, 0, 0, 0);
        this.l.setTextSize(1, 19.0f);
    }

    private void z() {
        if (com.android.efix.d.c(new Object[0], this, f21319a, false, 12844).f1422a) {
            return;
        }
        if (this.t.hasMessages(1)) {
            this.t.removeMessages(1);
        }
        if (!com.xunmeng.pinduoduo.sku_checkout.i.a.aU() || !x.a(this.k.getContext())) {
            return;
        }
        SkuEntity y = this.c.h.y();
        if (this.k.getVisibility() == 0 && this.l.getVisibility() == 8 && this.m.getVisibility() == 8 && y != null) {
            A();
        } else {
            D();
        }
    }

    public void e() {
        if (com.android.efix.d.c(new Object[0], this, f21319a, false, 12861).f1422a) {
            return;
        }
        w(this.c.F() != null, null);
    }

    public void f(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21319a, false, 12868).f1422a) {
            return;
        }
        if (z) {
            L();
            e();
            return;
        }
        com.xunmeng.pinduoduo.sku_service.entity.a F = this.c.F();
        if (F != null) {
            this.l.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.i(F));
        } else {
            String E = this.c.E();
            if (TextUtils.isEmpty(E)) {
                L();
                w(false, null);
                return;
            }
            this.l.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, E);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, E);
        }
        e();
        this.l.requestLayout();
    }

    public void g(CharSequence charSequence, CharSequence charSequence2) {
        CharSequence charSequence3;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{charSequence, charSequence2}, this, f21319a, false, 12871).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Xl", "0");
            return;
        }
        this.r = charSequence;
        this.s = charSequence2;
        if (this.b) {
            if (!x(this.c.aZ().m)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, J());
                CharSequence M = M(this.c.aZ(), this.k);
                if (M != null && com.xunmeng.pinduoduo.aop_defensor.l.t(M) > 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, M);
                    return;
                }
                return;
            }
            return;
        }
        if (K() && this.c.al() > 1) {
            z = true;
        }
        if (z) {
            charSequence3 = this.c.al() + "件 " + ((Object) charSequence2);
        } else {
            charSequence3 = this.r;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, charSequence3);
        E();
        w(this.b, this.c.aZ().m);
    }

    public void h(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{bVar, bVar2}, this, f21319a, false, 12878).f1422a) {
            return;
        }
        if (bVar2 == null) {
            L();
            e();
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = bVar.m;
        String k = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.k(aVar);
        int l = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.l(aVar);
        this.p = false;
        List<DisplayItem> list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar2).h(m.f21325a).j(null);
        if (list != null && !list.isEmpty()) {
            if (this.l.getVisibility() == 8) {
                if (bVar2.k()) {
                    EventTrackSafetyUtils.with(this.o.getContext()).pageElSn(4503302).impr().track();
                } else {
                    EventTrackSafetyUtils.with(this.o.getContext()).pageElSn(4672000).impr().track();
                }
            }
            this.l.setVisibility(0);
            O(list);
            SpannableStringBuilder f = v.f(list, this.o.getResources().getColor(R.color.pdd_res_0x7f060351), this.l, true, true);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, f);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, f);
        } else if (!TextUtils.isEmpty(k)) {
            this.p = true;
            this.l.setVisibility(0);
            this.l.setTextColor(l);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, k);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, k);
        } else {
            L();
        }
        this.l.requestLayout();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1) {
            z = true;
        }
        w(z, aVar);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{message}, this, f21319a, false, 12835);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (1 != message.what) {
            return false;
        }
        z();
        return true;
    }

    public void i() {
        if (!com.android.efix.d.c(new Object[0], this, f21319a, false, 12882).f1422a && this.t.hasMessages(1)) {
            this.t.removeMessages(1);
        }
    }

    public String j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21319a, false, 12887);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (this.l.getVisibility() == 0) {
            if (this.l.getText() == null) {
                return null;
            }
            return this.l.getText().toString();
        } else if (this.k.getVisibility() != 0 || this.k.getText() == null) {
            return null;
        } else {
            return this.k.getText().toString();
        }
    }

    private void A() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, f21319a, false, 12845).f1422a) {
            return;
        }
        GoodVO c = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.c(this.c.aZ().m);
        if (c != null) {
            long activityEndTime = c.getActivityEndTime() * 1000;
            long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
            if (c.isShowCountDown() && (!this.c.aZ().U || !c.isSpike())) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (activityEndTime > 0) {
                    if (activityEndTime < realLocalTimeV2) {
                        if (c.isSpike()) {
                            this.c.aZ().U = true;
                        } else if (this.n.getVisibility() == 0) {
                            this.c.aZ().aO(1026);
                            this.c.I(true);
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074WR", "0");
                        }
                    } else {
                        String C = C(activityEndTime, realLocalTimeV2);
                        if (!TextUtils.isEmpty(C) && B(C)) {
                            this.n.setVisibility(0);
                            com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, C);
                            this.t.sendEmptyMessageDelayed("PriceHelper#setCountDownText", 1, 1000L);
                            return;
                        }
                    }
                }
            } else {
                String countDownText = c.getCountDownText();
                if (!TextUtils.isEmpty(countDownText) && B(countDownText)) {
                    if (activityEndTime > realLocalTimeV2) {
                        this.n.setVisibility(0);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, countDownText);
                        this.t.sendEmptyMessageDelayed("PriceHelper#setCountDownText", 1, 1000L);
                        return;
                    } else if (this.n.getVisibility() == 0) {
                        if (c.isSpike()) {
                            this.c.aZ().U = true;
                        } else {
                            this.c.aZ().aO(1026);
                            this.c.I(true);
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074WR", "0");
                    }
                }
            }
        }
        D();
    }

    public g(TextView textView, TextView textView2, TextView textView3, TextView textView4, ViewGroup viewGroup) {
        this.k = textView;
        this.l = textView2;
        this.m = textView3;
        this.o = viewGroup;
        this.n = textView4;
    }
}
