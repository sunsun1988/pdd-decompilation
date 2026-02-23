package com.xunmeng.pinduoduo.favbase.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class as extends SimpleHolder<String> {
    private TextView c;

    public static as a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new as(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0201, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: b */
    public void bindData(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, str);
    }

    public as(View view) {
        super(view);
        this.c = (TextView) findById(R.id.pdd_res_0x7f091a18);
    }
}
