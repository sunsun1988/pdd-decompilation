package com.xunmeng.pinduoduo.order.c;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.order.utils.ac;
import com.xunmeng.pinduoduo.order.utils.z;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18679a;
    private LinearLayout c;
    private LegoView d;
    private final com.xunmeng.pinduoduo.order.entity.g e;

    public void b(JsonElement jsonElement) {
        if (com.android.efix.d.c(new Object[]{jsonElement}, this, f18679a, false, 10185).f1422a) {
            return;
        }
        String n = com.xunmeng.pinduoduo.order.utils.a.a.n("ORDER_TOP_NOTICE");
        if (jsonElement != null && !TextUtils.isEmpty(n)) {
            try {
                if (ac.e(com.xunmeng.pinduoduo.order.utils.a.a.k("ORDER_TOP_NOTICE"), this.e)) {
                    if (com.xunmeng.pinduoduo.order.utils.c.J() && this.e.f18758a) {
                        this.d = ac.d(this.itemView.getContext(), "LegoViewHolder.order_top_notice_lego_view");
                    }
                    this.d.j(n);
                    this.e.f18758a = true;
                }
                this.d.B(jsonElement.toString());
                LinearLayout linearLayout = this.c;
                if (linearLayout != null) {
                    linearLayout.removeAllViews();
                    this.c.addView(this.d);
                    return;
                }
                return;
            } catch (Exception e) {
                Logger.logE("LegoViewHolder", "Exception: " + e, "0");
                ac.g(this.itemView);
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "Exception", String.valueOf(e));
                z.m(z.k, "LegoViewHolder#bindData() Exception: legoView failed", hashMap);
                return;
            }
        }
        ac.g(this.itemView);
        int i = z.l;
        StringBuilder sb = new StringBuilder();
        sb.append("LegoViewHolder,data is null:");
        sb.append(jsonElement == null);
        sb.append(", template is null:");
        sb.append(TextUtils.isEmpty(n));
        z.m(i, sb.toString(), new HashMap());
    }

    public d(View view) {
        super(view);
        LegoView c;
        if (com.xunmeng.pinduoduo.order.utils.c.J()) {
            c = ac.d(this.itemView.getContext(), "LegoViewHolder.order_top_notice_lego_view");
        } else {
            c = ac.c(this.itemView.getContext(), "LegoViewHolder.order_top_notice_lego_view");
        }
        this.d = c;
        this.e = new com.xunmeng.pinduoduo.order.entity.g();
        this.c = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f09051d);
    }
}
