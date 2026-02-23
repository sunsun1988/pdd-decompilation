package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bl extends w {
    @Override // com.xunmeng.pinduoduo.mall.b.w
    protected View j() {
        this.c = this.f17430a.inflate(R.layout.pdd_res_0x7f0c033e, (ViewGroup) null);
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.b.bm

            /* renamed from: a  reason: collision with root package name */
            private final bl f17404a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17404a.m(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17404a = this;
            }
        });
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.mall.b.w
    protected View k(int i, View view) {
        SimpleHolder simpleHolder;
        if (view == null) {
            view = this.f17430a.inflate(R.layout.pdd_res_0x7f0c033c, (ViewGroup) null);
            simpleHolder = new SimpleHolder(view);
            view.setTag(simpleHolder);
        } else {
            simpleHolder = (SimpleHolder) view.getTag();
        }
        simpleHolder.setText(R.id.pdd_res_0x7f0914d7, getItem(i));
        return view;
    }

    @Override // com.xunmeng.pinduoduo.mall.b.w
    protected void l(int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.d) && this.e != null) {
            this.e.b((String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i), i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(View view) {
        if (this.e != null) {
            this.e.a("TAG_MORE_MALL_SEARCH_HISTORY");
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.c, 8);
    }

    public bl(Context context) {
        super(context);
    }
}
