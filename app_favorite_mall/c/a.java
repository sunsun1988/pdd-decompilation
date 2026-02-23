package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallsResponse;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends RecyclerView.ViewHolder {
    private static final float c = ScreenUtil.getScreenHeight();
    private TextView d;
    private View e;

    public void b(String str, FavoriteMallsResponse favoriteMallsResponse, FavoriteMallsResponse favoriteMallsResponse2) {
        boolean z;
        float dip2px;
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, str);
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        boolean z2 = true;
        if (FavoriteMallsResponse.getOftenVisitMallNum(favoriteMallsResponse) > 0) {
            z = true;
        } else {
            z = false;
        }
        z2 = (favoriteMallsResponse2 == null || com.xunmeng.pinduoduo.aop_defensor.l.u(favoriteMallsResponse2.getList()) <= 0) ? false : false;
        this.e.setBackgroundColor(-1);
        if (z2) {
            float dip2px2 = ScreenUtil.dip2px(215.0f);
            layoutParams.height = (int) dip2px2;
            dip2px = (dip2px2 - ScreenUtil.dip2px(118.0f)) / 2.0f;
        } else {
            layoutParams.height = -1;
            if (!z) {
                dip2px = ((c - ScreenUtil.dip2px(118.0f)) / 2.0f) - ScreenUtil.dip2px(125.0f);
            } else {
                dip2px = (c - ScreenUtil.dip2px(341.0f)) / 2.0f;
            }
        }
        this.e.setPadding(0, (int) dip2px, 0, 0);
    }

    private a(View view) {
        super(view);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091724);
        this.e = view.findViewById(R.id.pdd_res_0x7f090dd5);
    }

    public static a a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0202, viewGroup, false));
    }
}
