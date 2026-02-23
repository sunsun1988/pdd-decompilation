package com.xunmeng.pinduoduo.index.ui;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t {
    public static void c(RecyclerView.ViewHolder viewHolder, com.xunmeng.pinduoduo.app_base_category.entity.a aVar, boolean z, GlideUtils.Listener listener, boolean z2, View.OnClickListener onClickListener) {
        String str;
        if (viewHolder instanceof com.xunmeng.pinduoduo.app_base_category.a.a) {
            com.xunmeng.pinduoduo.app_base_category.a.a aVar2 = (com.xunmeng.pinduoduo.app_base_category.a.a) viewHolder;
            str = e(aVar2, aVar, z, z2, listener);
            aVar2.g(aVar);
        } else {
            str = null;
        }
        viewHolder.itemView.setTag(aVar);
        viewHolder.itemView.setTag(R.id.pdd_res_0x7f09023b, str);
        viewHolder.itemView.setOnClickListener(onClickListener);
    }

    public static void d(com.xunmeng.android_ui.c cVar, com.xunmeng.pinduoduo.app_base_category.entity.a aVar, View.OnClickListener onClickListener) {
        String g = cVar.g(aVar, true, false, aVar.need_ad_logo, true);
        cVar.itemView.setTag(aVar);
        cVar.itemView.setTag(R.id.pdd_res_0x7f09023b, g);
        cVar.itemView.setOnClickListener(onClickListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String e(com.xunmeng.pinduoduo.app_base_category.a.a r26, com.xunmeng.pinduoduo.entity.Goods r27, boolean r28, boolean r29, com.xunmeng.pinduoduo.glide.GlideUtils.Listener r30) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.index.ui.t.e(com.xunmeng.pinduoduo.app_base_category.a.a, com.xunmeng.pinduoduo.entity.Goods, boolean, boolean, com.xunmeng.pinduoduo.glide.GlideUtils$Listener):java.lang.String");
    }

    public static RecyclerView.ViewHolder a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate;
        int displayWidth = ((ScreenUtil.getDisplayWidth(viewGroup.getContext()) - ScreenUtil.dip2px(3.0f)) / 2) - ScreenUtil.dip2px(16.0f);
        try {
            inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c00a1, viewGroup, false);
        } catch (Throwable th) {
            inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c00a1, viewGroup, false);
            s.a(300, "index_retry_inflate_suc", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
        }
        return new com.xunmeng.pinduoduo.app_base_category.a.a(inflate, displayWidth);
    }

    public static RecyclerView.ViewHolder b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return com.xunmeng.android_ui.c.b(layoutInflater, viewGroup, ((ScreenUtil.getDisplayWidth(viewGroup.getContext()) - ScreenUtil.dip2px(3.0f)) / 2) - ScreenUtil.dip2px(16.0f));
    }
}
