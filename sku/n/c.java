package com.xunmeng.pinduoduo.sku.n;

import android.app.Activity;
import android.os.Bundle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.GoodsDetailTransition;
import com.xunmeng.pinduoduo.goods.entity.ActivityIntegrationResDto;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.IntegrationRenderResponse;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.sku_service.entity.SkuCouponEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static boolean c(aa aaVar, SkuEntity skuEntity, GoodsDetailTransition goodsDetailTransition) {
        return (goodsDetailTransition == null || !goodsDetailTransition.isSingle()) && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(t.g(aaVar)).h(d.f20965a).j(0)) == 1 && skuEntity != null;
    }

    public static boolean d(aa aaVar, SkuEntity skuEntity, GoodsDetailTransition goodsDetailTransition, int i) {
        SkuCouponEntity skuCouponEntity;
        if ((goodsDetailTransition == null || !goodsDetailTransition.isSingle()) && skuEntity != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(t.g(aaVar)).h(e.f20966a).j(0)) == 1 || (!TextUtils.isEmpty(skuEntity.getPlatformBatchSn()))) {
                return true;
            }
            if (i <= 1 || (skuCouponEntity = skuEntity.getCacheCoupon().get(i)) == null) {
                return false;
            }
            return (TextUtils.isEmpty(skuCouponEntity.getBatchSn()) && e(skuCouponEntity.getCouponTakeInfoList()) && TextUtils.isEmpty(skuCouponEntity.getPlatformBatchSn())) ? false : true;
        }
        return false;
    }

    public static boolean f(JsonElement jsonElement) {
        if (jsonElement == null) {
            return true;
        }
        return (jsonElement instanceof com.google.gson.g) && ((com.google.gson.g) jsonElement).f() == 0;
    }

    public static void g(aa aaVar, SkuEntity skuEntity, com.xunmeng.pinduoduo.goods.sku.b bVar) {
        h(aaVar, skuEntity, bVar, 1);
    }

    public static void b(Activity activity, List<String> list, int i) {
        if (list == null || !x.a(activity) || !(activity instanceof BaseActivity)) {
            return;
        }
        EventTrackSafetyUtils.with(activity).pageElSn(648235).click().track();
        JSONObject y = com.xunmeng.pinduoduo.router.e.y(com.xunmeng.pinduoduo.router.e.z(list), i, 0, 0, true, false, false);
        Bundle bundle = new Bundle();
        bundle.putString("photo_browse", y.toString());
        BaseActivity baseActivity = (BaseActivity) activity;
        Map<String, String> referPageContext = baseActivity.getReferPageContext();
        com.xunmeng.pinduoduo.aop_defensor.l.I(referPageContext, BaseFragment.EXTRA_REUSE_PAGE_CONTEXT, "true");
        HashMap hashMap = new HashMap();
        hashMap.putAll(baseActivity.getPageContext());
        for (Map.Entry<String, String> entry : referPageContext.entrySet()) {
            if (!hashMap.containsKey(entry.getKey())) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, entry.getKey(), entry.getValue());
            }
        }
        bundle.putSerializable(BaseFragment.EXTRA_KEY_REFERER, hashMap);
        Router.build("PhotoBrowseActivity").with(bundle).anim(R.anim.pdd_res_0x7f010028, R.anim.pdd_res_0x7f010029).go(activity);
    }

    public static boolean e(JsonElement jsonElement) {
        if (jsonElement != null && !jsonElement.isJsonNull()) {
            return false;
        }
        return true;
    }

    public static JSONArray j(int[] iArr) {
        JSONArray jSONArray = new JSONArray();
        if (iArr != null) {
            int length = iArr.length;
            for (int i = 0; i < length; i++) {
                jSONArray.put(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i));
            }
        }
        return jSONArray;
    }

    public static float k(CharSequence charSequence, TextPaint textPaint) {
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        int lineCount = staticLayout.getLineCount();
        float f = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            f += staticLayout.getLineWidth(i);
        }
        return f;
    }

    public static void l(TextView textView, float f) {
        if (textView == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074VX", "0");
        } else {
            textView.setTextSize(1, f);
        }
    }

    public static String a(aa aaVar) {
        SkuSection skuSection;
        GoodsUIResponse k = t.k(aaVar);
        if (k == null || (skuSection = k.getSkuSection()) == null) {
            return null;
        }
        return skuSection.getSizeChart();
    }

    public static void h(aa aaVar, SkuEntity skuEntity, com.xunmeng.pinduoduo.goods.sku.b bVar, int i) {
        String str;
        String str2;
        JsonElement jsonElement;
        SkuCouponEntity skuCouponEntity;
        String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aaVar).h(f.f20967a).h(g.f20968a).j(com.pushsdk.a.d);
        String str4 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aaVar).h(h.f20969a).h(i.f20970a).j(com.pushsdk.a.d);
        Postcard postcard = (Postcard) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aaVar).h(j.f20971a).j(null);
        if (postcard != null) {
            String ocValue = postcard.getOcValue("_oc_source");
            str2 = postcard.getPage_from();
            str = ocValue;
        } else {
            str = null;
            str2 = null;
        }
        String batchSn = skuEntity.getBatchSn();
        String platformBatchSn = skuEntity.getPlatformBatchSn();
        if (i > 1 && (skuCouponEntity = skuEntity.getCacheCoupon().get(i)) != null) {
            if (!TextUtils.isEmpty(skuCouponEntity.getBatchSn())) {
                batchSn = skuCouponEntity.getBatchSn();
            }
            if (!TextUtils.isEmpty(skuCouponEntity.getPlatformBatchSn())) {
                platformBatchSn = skuCouponEntity.getPlatformBatchSn();
            }
            jsonElement = skuCouponEntity.getCouponTakeInfoList();
        } else {
            jsonElement = null;
        }
        String str5 = platformBatchSn;
        String str6 = batchSn;
        if (TextUtils.isEmpty(str6) && TextUtils.isEmpty(str5)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074VH", "0");
            bVar.g(false);
            return;
        }
        com.xunmeng.pinduoduo.sku.model.b.b(str6, jsonElement, str5, str, str3, str4, com.xunmeng.pinduoduo.sku.model.b.a(), bVar, str2);
    }

    public static String i(aa aaVar) {
        ActivityIntegrationResDto activityIntegrationResDto;
        GoodsEntity.GoodsActivity activity;
        IntegrationRenderResponse c = t.c(aaVar);
        if (c != null && (activityIntegrationResDto = c.getActivityIntegrationResDto()) != null && (activity = activityIntegrationResDto.getActivity()) != null) {
            return activity.getActivityId();
        }
        return com.pushsdk.a.d;
    }

    public static boolean m() {
        return com.aimi.android.common.auth.b.S();
    }

    public static int n(View view, View view2) {
        ViewParent parent = view2.getParent();
        int top = view2.getTop();
        while ((parent instanceof View) && parent != view) {
            View view3 = (View) parent;
            ViewParent parent2 = view3.getParent();
            top += view3.getTop();
            parent = parent2;
        }
        return top;
    }
}
