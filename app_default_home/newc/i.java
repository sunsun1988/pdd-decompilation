package com.xunmeng.pinduoduo.app_default_home.newc;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.aimi.android.common.stat.EventStat;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.app_default_home.util.n;
import com.xunmeng.pinduoduo.basekit.util.l;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {
    public static void b(Fragment fragment, JsonObject jsonObject, int i) {
        c(fragment, jsonObject, l.j(l.a.b(l.k(l.g(jsonObject, "goods_info"), "goods"), i), "stat_track_area_key"));
    }

    public static void c(Fragment fragment, JsonObject jsonObject, String str) {
        String j = l.j(jsonObject, "link_url");
        HashMap<String, String> a2 = n.a(jsonObject, str);
        if (a2 != null) {
            String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.L(a2, "link_url");
            if (!TextUtils.isEmpty(str2)) {
                j = str2;
            }
        }
        EventTrackSafetyUtils.trackEvent(fragment, EventStat.Event.GENERAL_CLICK, a2);
        com.xunmeng.pinduoduo.router.e.a(fragment.getActivity(), com.xunmeng.pinduoduo.router.e.C(j), a2);
    }

    public static void d(View view, int i, int i2, int i3) {
        if (i != 0 && i2 != 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i3;
            double d = i3;
            Double.isNaN(d);
            double d2 = i2;
            Double.isNaN(d2);
            double d3 = i;
            Double.isNaN(d3);
            layoutParams.height = (int) ((((d * 1.0d) / d2) * d3) + 0.5d);
            view.setLayoutParams(layoutParams);
        }
    }

    public static void a(Context context, ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        GlideUtils.with(context).placeHolder(R.drawable.pdd_res_0x7f0704a5).load(str).build().into(imageView);
    }
}
