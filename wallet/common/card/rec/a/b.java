package com.xunmeng.pinduoduo.wallet.common.card.rec.a;

import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.wallet.common.card.rec.d;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends c<d> {
    public void a(List<d> list) {
        super.b(list, 2);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.rec.a.c
    protected void c(View view, int i) {
        ((TextView) view.findViewById(R.id.pdd_res_0x7f09066d)).setVisibility(8);
        l.O((TextView) view.findViewById(R.id.pdd_res_0x7f0914dd), ((d) l.y(this.d, i)).c);
    }
}
