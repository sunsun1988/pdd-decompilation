package com.xunmeng.pinduoduo.sku_checkout.checkout.components.c;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.sku.n.r;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.c;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h extends com.xunmeng.pinduoduo.sku_checkout.checkout.components.a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public c.a f21273a;
    private TextView e;
    private TextView j;
    private TextView k;
    private TextView l;

    private void m(boolean z) {
        if (this.f21273a != null) {
            r.b("OverSeaAuthView", "用户点击了海外实名登记");
            this.f21273a.bW(z);
        }
    }

    public void b(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        String str;
        String sb;
        l lVar = (l) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(i.f21274a).h(j.f21275a).j(null);
        g gVar = bVar.y;
        if (lVar != null && gVar != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(i(), 0);
            if (!TextUtils.isEmpty(gVar.c)) {
                this.j.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(i().findViewById(R.id.pdd_res_0x7f090edf), 0);
                com.xunmeng.pinduoduo.aop_defensor.l.T(i().findViewById(R.id.pdd_res_0x7f090db1), 8);
                if (TextUtils.isEmpty(gVar.f21272a)) {
                    sb = com.pushsdk.a.d;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(gVar.f21272a);
                    sb2.append(", ");
                    if (TextUtils.isEmpty(gVar.b)) {
                        str = com.pushsdk.a.d;
                    } else {
                        str = gVar.b;
                    }
                    sb2.append(str);
                    sb = sb2.toString();
                }
                String str2 = lVar.g;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "修改";
                }
                this.e.setMaxWidth((ScreenUtil.getDisplayWidth(i().getContext()) - ((int) com.xunmeng.pinduoduo.sku_checkout.i.e.g(str2, this.k.getPaint()))) - ScreenUtil.dip2px(72.0f));
                this.e.setSingleLine(false);
                this.e.setMaxLines(2);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, str2);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, sb);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, com.pushsdk.a.d);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(i().findViewById(R.id.pdd_res_0x7f090edf), 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(i().findViewById(R.id.pdd_res_0x7f090db1), 0);
            String str3 = lVar.h;
            if (TextUtils.isEmpty(str3)) {
                str3 = "填写";
            }
            int displayWidth = (ScreenUtil.getDisplayWidth(i().getContext()) - ((int) com.xunmeng.pinduoduo.sku_checkout.i.e.g(str3, this.k.getPaint()))) - ScreenUtil.dip2px(76.0f);
            this.e.setMaxWidth(displayWidth);
            this.e.setSingleLine(true);
            this.j.setMaxWidth(displayWidth);
            this.j.setSingleLine(false);
            this.j.setMaxLines(2);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, str3);
            if (!TextUtils.isEmpty(lVar.f21519a)) {
                this.e.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, lVar.f21519a);
            } else {
                this.e.setVisibility(8);
            }
            if (!TextUtils.isEmpty(lVar.b)) {
                this.j.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, lVar.b);
                this.j.setTextColor(com.xunmeng.pinduoduo.util.r.b(lVar.c, -6513508));
                return;
            }
            this.j.setVisibility(8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(i(), 8);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a
    protected void d(View view) {
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f09172f);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f091730);
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f090db1);
        this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f0915d3);
        view.findViewById(R.id.pdd_res_0x7f090edf).setOnClickListener(this);
        view.findViewById(R.id.pdd_res_0x7f090db1).setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f090edf || view.getId() == R.id.pdd_res_0x7f090db1) {
            m(false);
        }
    }

    public void c(boolean z) {
        m(z);
    }

    public h(View view, a.InterfaceC0863a interfaceC0863a) {
        super(view, interfaceC0863a);
    }
}
