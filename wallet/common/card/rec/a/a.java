package com.xunmeng.pinduoduo.wallet.common.card.rec.a;

import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends c<com.xunmeng.pinduoduo.wallet.common.card.rec.b> {

    /* renamed from: a  reason: collision with root package name */
    protected int f25510a;

    @Override // com.xunmeng.pinduoduo.wallet.common.card.rec.a.c
    public void b(List<com.xunmeng.pinduoduo.wallet.common.card.rec.b> list, int i) {
        if (i != 1 && i != 3) {
            if (NewAppConfig.debuggable()) {
                throw new RuntimeException("Unsupported ShowMode. Please check.");
            }
            return;
        }
        this.e = i;
        this.d.clear();
        if (list != null && !list.isEmpty()) {
            this.d.addAll(list);
        }
        this.f25510a = h(15);
        notifyDataSetChanged();
    }

    private int h(int i) {
        float f = NewBaseApplication.getContext().getResources().getDisplayMetrics().density;
        Paint paint = new Paint();
        paint.setTextSize(i * f);
        int i2 = 0;
        for (int i3 = 0; i3 < l.u(this.d); i3++) {
            i2 = Math.max(i2, (int) h.b(paint, ((com.xunmeng.pinduoduo.wallet.common.card.rec.b) l.y(this.d, i3)).f25511a));
        }
        return Math.min(i2, (int) h.b(paint, "假名假名"));
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.rec.a.c
    protected void c(View view, int i) {
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09066d);
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f0914dd);
        int i2 = this.e;
        if (i2 != 1) {
            if (i2 == 3) {
                textView.setVisibility(8);
                l.O(textView2, ((com.xunmeng.pinduoduo.wallet.common.card.rec.b) l.y(this.d, i)).d);
                return;
            }
            return;
        }
        textView.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = this.f25510a;
        textView.setLayoutParams(layoutParams);
        com.xunmeng.pinduoduo.wallet.common.card.rec.b bVar = (com.xunmeng.pinduoduo.wallet.common.card.rec.b) l.y(this.d, i);
        l.O(textView, bVar.f25511a);
        l.O(textView2, bVar.d);
    }
}
