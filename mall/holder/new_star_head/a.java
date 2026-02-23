package com.xunmeng.pinduoduo.mall.holder.new_star_head;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.aa;
import com.xunmeng.pinduoduo.mall.view.MallNewStarOfficalDescItemView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.ViewHolder {
    private ViewGroup c;
    private View d;
    private Context e;

    private a(View view) {
        super(view);
        this.e = view.getContext();
        this.c = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f0910f2);
        this.d = view.findViewById(R.id.pdd_res_0x7f090955);
    }

    public static a a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0329, viewGroup, false));
    }

    public void b(List<aa.a> list, boolean z) {
        boolean z2;
        if (l.u(list) <= 0) {
            return;
        }
        this.c.removeAllViews();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            boolean z3 = true;
            if (i2 >= l.u(list)) {
                break;
            }
            MallNewStarOfficalDescItemView mallNewStarOfficalDescItemView = new MallNewStarOfficalDescItemView(this.e);
            if (i2 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i2 == l.u(list) - 1) {
                z3 = false;
            }
            int a2 = mallNewStarOfficalDescItemView.a(z2, z3, (aa.a) l.y(list, i2));
            i3 += a2;
            if (a2 > 0) {
                this.c.addView(mallNewStarOfficalDescItemView);
            }
            i2++;
        }
        if (i3 >= ScreenUtil.getDisplayWidth(this.e) - ScreenUtil.dip2px(24.0f)) {
            int childCount = this.c.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.c.getChildAt(i4);
                if (childAt instanceof MallNewStarOfficalDescItemView) {
                    ((MallNewStarOfficalDescItemView) childAt).b(true);
                }
            }
        }
        View view = this.d;
        if (!z) {
            i = 8;
        }
        l.T(view, i);
    }
}
