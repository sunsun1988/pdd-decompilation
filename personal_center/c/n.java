package com.xunmeng.pinduoduo.personal_center.c;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n extends q {
    private static final int[] e = {R.id.pdd_res_0x7f091c9a, R.id.pdd_res_0x7f091c9d, R.id.pdd_res_0x7f091c9c, R.id.pdd_res_0x7f091c99, R.id.pdd_res_0x7f091c98, R.id.pdd_res_0x7f091c9b};

    @Override // com.xunmeng.pinduoduo.personal_center.c.q
    protected int b() {
        return e.length;
    }

    @Override // com.xunmeng.pinduoduo.personal_center.c.q
    protected int c(int i) {
        return com.xunmeng.pinduoduo.aop_defensor.l.b(e, i);
    }

    public void d(com.xunmeng.pinduoduo.personal_center.entity.g gVar, JSONObject jSONObject) {
        if (gVar == null) {
            return;
        }
        if (jSONObject == null) {
            k();
        } else {
            i(gVar, jSONObject);
        }
    }

    public n(View view) {
        super(view);
        int[] iArr = e;
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i);
            View findViewById = view.findViewById(b);
            g gVar = new g(findViewById, (IconSVGView) findViewById.findViewById(R.id.pdd_res_0x7f090b72), (TextView) findViewById.findViewById(R.id.pdd_res_0x7f091a0f), new com.xunmeng.pinduoduo.personal_center.entity.l(1));
            gVar.e.g((ViewStub) gVar.b.findViewById(R.id.pdd_res_0x7f091eaf));
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, Integer.valueOf(b), gVar);
        }
    }

    public static n a(ViewGroup viewGroup) {
        return new n(com.xunmeng.pinduoduo.personal_center.util.g.h().m(R.layout.pdd_res_0x7f0c03f6, viewGroup, false));
    }
}
