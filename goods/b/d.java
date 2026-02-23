package com.xunmeng.pinduoduo.goods.b;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.goods.util.ay;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public View f15662a;
    public TextView b;

    public void c(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, str);
        ay.j(this.f15662a, str);
    }

    public d(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c07c3, (ViewGroup) null);
        this.f15662a = inflate;
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09192a);
        this.b = textView;
        com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, Float.NaN, 32.0f, textView);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.b);
        com.xunmeng.pinduoduo.goods.service.a.a.e(2.0f, 0.0f, 2.0f, 0.0f, inflate);
    }
}
