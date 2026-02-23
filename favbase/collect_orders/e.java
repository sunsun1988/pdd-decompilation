package com.xunmeng.pinduoduo.favbase.collect_orders;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends SimpleHolder<String> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static RecyclerView.ViewHolder a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new e(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01f1, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: b */
    public void bindData(String str) {
        super.bindData(str);
        TextView textView = (TextView) findById(R.id.tv_title);
        if (textView != null) {
            l.O(textView, str);
        }
    }

    public e(View view) {
        super(view);
    }
}
