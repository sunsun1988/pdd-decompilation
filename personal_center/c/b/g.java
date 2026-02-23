package com.xunmeng.pinduoduo.personal_center.c.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Scroller;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.personal_center.entity.IntroInfo;
import com.xunmeng.pinduoduo.personal_center.entity.k;
import com.xunmeng.pinduoduo.personal_center.widget.SpringListView;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends a {
    public double C;
    private SpringListView.a D;
    private f E;

    private void G(IntroInfo introInfo) {
        if (introInfo != null) {
            this.h = introInfo;
            if (TextUtils.isEmpty(this.h.getSkinTextcolor())) {
                this.h.setSkinTextcolor(this.m);
            }
            z();
            return;
        }
        if (this.l) {
            this.h = null;
        }
        A();
    }

    @Override // com.xunmeng.pinduoduo.personal_center.c.b.a
    public void x(k kVar, JSONObject jSONObject, com.xunmeng.pinduoduo.personal_center.entity.f fVar) {
        if (kVar.c && (this.b instanceof SpringListView)) {
            ((SpringListView) this.b).a(this.D);
        }
        F();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074lK", "0");
        if (this.E == null) {
            f fVar2 = new f(q());
            this.E = fVar2;
            fVar2.a(this.k.inflate());
        }
        this.E.b(fVar, jSONObject);
        G(kVar.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(View view, ProductListView productListView) {
        super(view);
        this.C = 0.1910828025477707d;
        this.D = new SpringListView.a() { // from class: com.xunmeng.pinduoduo.personal_center.c.b.g.1
            @Override // com.xunmeng.pinduoduo.personal_center.widget.SpringListView.a
            public void b(Context context) {
                this.i = new Scroller(context, new com.xunmeng.pinduoduo.personal_center.widget.d());
                this.h = 1150;
                this.f = ScreenUtil.dip2px(98.0f);
                this.g = ScreenUtil.dip2px(255.0f);
                this.j = 1.0d - g.this.C;
                this.k = true;
            }
        };
        this.b = productListView;
        if (!this.l) {
            l.T(this.i, 0);
        }
        l.T(this.f19127a, 8);
        this.h = com.xunmeng.pinduoduo.personal_center.util.l.p();
        z();
        this.i.setOnClickListener(this);
    }

    private void F() {
        v();
        l.T(this.f19127a, 8);
    }

    @Override // com.xunmeng.pinduoduo.personal_center.c.b.a
    public int o() {
        return 227434;
    }

    @Override // com.xunmeng.pinduoduo.personal_center.c.b.a
    public int p() {
        return 0;
    }
}
