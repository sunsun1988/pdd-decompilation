package com.xunmeng.pinduoduo.search.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class b extends SimpleHolder<String> {
    private TextView b;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends b {
        @Override // com.xunmeng.pinduoduo.search.holder.b, com.xunmeng.pinduoduo.ui.widget.SimpleHolder
        public /* synthetic */ void bindData(String str) {
            super.bindData(str);
        }

        public static a b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c048d, viewGroup, false));
        }

        a(View view) {
            super(view);
        }
    }

    b(View view) {
        super(view);
        this.b = (TextView) view.findViewById(R.id.tv_title);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: a */
    public void bindData(String str) {
        super.bindData(str);
        if (TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, str);
    }
}
