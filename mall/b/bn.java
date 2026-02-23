package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bn extends w {
    @Override // com.xunmeng.pinduoduo.mall.b.w
    protected View j() {
        this.c = this.f17430a.inflate(R.layout.pdd_res_0x7f0c033e, (ViewGroup) null);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.c, 8);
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

    @Override // com.xunmeng.pinduoduo.mall.b.w
    public void g(List<String> list) {
        super.g(list);
        for (int i = 0; i < getCount(); i++) {
            NewEventTrackerUtils.with(this.b).pageElSn(445269).append("word_index", i).impr().track();
        }
    }

    public bn(Context context) {
        super(context);
    }
}
