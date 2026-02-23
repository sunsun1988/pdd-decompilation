package com.xunmeng.pinduoduo.review.utils;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.popup.local.HighLayerData;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    public static void g(String str, String str2, Activity activity, String str3, boolean z) {
        h(str, str2, activity, str3, z ? 1 : 0, 0);
    }

    public static void f(DialogFragment dialogFragment) {
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
    }

    public static void a(Window window, Context context, View view) {
        BarUtils.m(window);
        window.setWindowAnimations(0);
        window.setLayout(-1, -1);
        window.setGravity(80);
    }

    public static void b(String str, PDDFragment pDDFragment, String str2, Map<String, String> map) {
        FragmentActivity activity;
        if (!x.c(pDDFragment) || (activity = pDDFragment.getActivity()) == null) {
            return;
        }
        HighLayerData highLayerData = new HighLayerData();
        highLayerData.setStatData(JSONFormatUtils.toJson(map));
        highLayerData.setDisplayType(0);
        highLayerData.setName(str2);
        highLayerData.setUrl(str);
        highLayerData.setDelayLoadingUiTime(500);
        highLayerData.setBlockLoading(1);
        com.xunmeng.pinduoduo.popup.j.C(activity, highLayerData);
    }

    public static String c(String str, int i) {
        return d(str, i);
    }

    public static String d(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        if (str.codePointCount(0, com.xunmeng.pinduoduo.aop_defensor.l.m(str)) <= i) {
            return str;
        }
        int offsetByCodePoints = str.offsetByCodePoints(0, i);
        return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, offsetByCodePoints) + ImString.getString((int) R.string.app_review_char_ellipsize_end);
    }

    public static void e(Activity activity, Map<String, String> map, com.xunmeng.pinduoduo.popup.highlayer.a.a aVar) {
        if (!x.a(activity)) {
            return;
        }
        Uri.Builder buildUpon = com.xunmeng.pinduoduo.aop_defensor.r.a(com.xunmeng.pinduoduo.apollo.a.l().y("lego.goods_comment_list_router_url", "lego_goods_detail_comment_list_popup.html?lego_type=v8&lego_minversion=5.66.0&lego_ssr_api=%2Fapi%2Fgoods_detail_lego_pages%2Fget_config%2Fgoods_detail_comment_list_popup&rp=0")).buildUpon();
        if (map != null) {
            for (String str : map.keySet()) {
                buildUpon.appendQueryParameter(str, (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str));
            }
        }
        com.xunmeng.pinduoduo.popup.highlayer.a.b o = com.xunmeng.pinduoduo.popup.j.w().b(buildUpon.toString()).c("lego_pgc_reply_highlayer").r(aVar).o(500);
        if (com.xunmeng.pinduoduo.review.c.a.b()) {
            o.n();
        }
        o.A(activity);
    }

    public static void h(String str, String str2, Activity activity, String str3, int i, int i2) {
        if (!x.b(activity)) {
            return;
        }
        HighLayerData highLayerData = new HighLayerData();
        highLayerData.setRenderId(10);
        highLayerData.setUrl(str);
        if (!TextUtils.isEmpty(str3)) {
            highLayerData.setName(str3);
        }
        if (str2 != null) {
            highLayerData.setData(str2);
        }
        highLayerData.setDisplayType(i2);
        highLayerData.setBlockLoading(i);
        com.xunmeng.pinduoduo.popup.j.C(activity, highLayerData);
    }
}
