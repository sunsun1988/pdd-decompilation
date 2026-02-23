package com.xunmeng.pinduoduo.app_favorite_mall.tabs.a;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.f.p;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public ViewGroup f7422a;
    private TextView d;

    public b(View view, int i) {
        super(view);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091723);
        this.f7422a = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090f05);
    }

    public static RecyclerView.ViewHolder b(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return new b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0241, viewGroup, false), i);
    }

    public void c(PDDFragment pDDFragment, String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            l.O(this.d, str);
        }
        PLog.logI("FavTabsEmptyHolder", String.valueOf(i), "0");
        if (i == 3 && p.r()) {
            int screenHeight = (int) (ScreenUtil.getScreenHeight() - ScreenUtil.dip2px(233.0f));
            PLog.logI("FavTabsEmptyHolder", String.valueOf(screenHeight), "0");
            ViewGroup.LayoutParams layoutParams = this.f7422a.getLayoutParams();
            layoutParams.height = screenHeight;
            this.f7422a.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
            layoutParams2.height = screenHeight;
            this.itemView.setLayoutParams(layoutParams2);
            this.f7422a.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.b.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    if (view != null) {
                        int screenHeight2 = (int) (ScreenUtil.getScreenHeight() - ScreenUtil.dip2px(233.0f));
                        PLog.logI("FavTabsEmptyHolder", String.valueOf(screenHeight2), "0");
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        layoutParams3.height = screenHeight2;
                        b.this.f7422a.setLayoutParams(layoutParams3);
                        ViewGroup.LayoutParams layoutParams4 = b.this.itemView.getLayoutParams();
                        layoutParams4.height = screenHeight2;
                        b.this.itemView.setLayoutParams(layoutParams4);
                        b.this.f7422a.removeOnLayoutChangeListener(this);
                    }
                }
            });
        }
    }
}
