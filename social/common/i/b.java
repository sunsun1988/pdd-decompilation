package com.xunmeng.pinduoduo.social.common.i;

import android.app.Activity;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public TextView f21829a;
    private View e;

    public void c(String str) {
        l.O(this.f21829a, str);
    }

    private b(final View view) {
        super(view);
        this.e = view.findViewById(R.id.pdd_res_0x7f090e42);
        this.f21829a = (TextView) view.findViewById(R.id.pdd_res_0x7f091838);
        view.setBackgroundColor(h.a("#ededed"));
        this.f21829a.setTextSize(1, 16.0f);
        this.f21829a.setTextColor(h.a("#58595b"));
        ((FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f09183a)).setOnClickListener(new q(view) { // from class: com.xunmeng.pinduoduo.social.common.i.c
            private final View b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                b.d(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = view;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                r.a(this, view2);
            }
        });
        double displayHeight = ScreenUtil.getDisplayHeight(view.getContext()) - ScreenUtil.dip2px(120.0f);
        Double.isNaN(displayHeight);
        this.e.setPadding(0, (int) (displayHeight * 0.25d), 0, 0);
    }

    public static b b(ViewGroup viewGroup) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0555, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(View view, View view2) {
        Activity d = x.d(view.getContext());
        if (d != null) {
            d.onBackPressed();
        }
    }
}
