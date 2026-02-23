package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends RecyclerView.ViewHolder {
    private TextView d;
    private TextView e;
    private final WeakReference<com.xunmeng.pinduoduo.app_favorite_mall.adapter.u> f;

    private d(View view, com.xunmeng.pinduoduo.app_favorite_mall.adapter.u uVar) {
        super(view);
        this.f = new WeakReference<>(uVar);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f09175f);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091baf);
    }

    public static d a(LayoutInflater layoutInflater, ViewGroup viewGroup, com.xunmeng.pinduoduo.app_favorite_mall.adapter.u uVar) {
        return new d(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0204, viewGroup, false), uVar);
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, str);
        }
    }

    public void b(String str, FavoriteMallInfo favoriteMallInfo, int i, com.xunmeng.pinduoduo.app_favorite_mall.entity.v vVar, com.xunmeng.pinduoduo.app_favorite_mall.entity.a.a aVar, boolean z, boolean z2, String str2, int i2, String str3) {
        boolean z3;
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, str);
        }
        if (!TextUtils.isEmpty(favoriteMallInfo.getPubFeedsTimeDesc())) {
            TextView textView = this.e;
            if (z2 && i == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            com.xunmeng.pinduoduo.app_favorite_mall.f.b.a(textView, z3, str2, this.f.get(), i2);
        }
    }
}
