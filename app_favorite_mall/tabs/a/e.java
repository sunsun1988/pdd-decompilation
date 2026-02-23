package com.xunmeng.pinduoduo.app_favorite_mall.tabs.a;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends RecyclerView.ViewHolder {
    private TextView c;

    public e(View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0910da);
    }

    public static RecyclerView.ViewHolder a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new e(layoutInflater.inflate(R.layout.pdd_res_0x7f0c022f, viewGroup, false));
    }

    public void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            l.O(this.c, str);
        }
    }
}
