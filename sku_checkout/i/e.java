package com.xunmeng.pinduoduo.sku_checkout.i;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.goods.entity.a.d;
import com.xunmeng.pinduoduo.goods.entity.a.f;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.sku.n.t;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku_service.entity.k;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static d.a c(String str, com.xunmeng.pinduoduo.goods.entity.a.d dVar) {
        List<d.a> list;
        if (dVar != null && str != null && (list = dVar.b) != null && !list.isEmpty()) {
            Iterator V = l.V(dVar.b);
            while (V.hasNext()) {
                d.a aVar = (d.a) V.next();
                if (aVar != null && TextUtils.equals(aVar.f15790a, str)) {
                    return aVar;
                }
            }
        }
        return null;
    }

    public static void e(Activity activity, List<String> list, int i) {
        if (list == null || !x.a(activity) || !(activity instanceof BaseActivity)) {
            return;
        }
        EventTrackSafetyUtils.with(activity).pageElSn(648235).click().track();
        JSONObject y = com.xunmeng.pinduoduo.router.e.y(com.xunmeng.pinduoduo.router.e.z(list), i, 0, 0, true, false, false);
        Bundle bundle = new Bundle();
        bundle.putString("photo_browse", y.toString());
        BaseActivity baseActivity = (BaseActivity) activity;
        Map<String, String> referPageContext = baseActivity.getReferPageContext();
        l.I(referPageContext, BaseFragment.EXTRA_REUSE_PAGE_CONTEXT, "true");
        HashMap hashMap = new HashMap();
        hashMap.putAll(baseActivity.getPageContext());
        for (Map.Entry<String, String> entry : referPageContext.entrySet()) {
            if (!hashMap.containsKey(entry.getKey())) {
                l.I(hashMap, entry.getKey(), entry.getValue());
            }
        }
        bundle.putSerializable(BaseFragment.EXTRA_KEY_REFERER, hashMap);
        Router.build("PhotoBrowseActivity").with(bundle).anim(R.anim.pdd_res_0x7f010028, R.anim.pdd_res_0x7f010029).go(activity);
    }

    public static <T> T f(List<T> list) {
        if (list != null && !list.isEmpty()) {
            return (T) l.y(list, 0);
        }
        return null;
    }

    public static float g(CharSequence charSequence, TextPaint textPaint) {
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        int lineCount = staticLayout.getLineCount();
        float f = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            f += staticLayout.getLineWidth(i);
        }
        return f;
    }

    public static StaticLayout h(TextPaint textPaint, CharSequence charSequence, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return StaticLayout.Builder.obtain(charSequence, 0, l.t(charSequence), textPaint, i).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
        }
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    public static boolean i() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) com.xunmeng.pinduoduo.apm.common.c.c.a("accessibility");
        if (accessibilityManager == null) {
            return false;
        }
        return !accessibilityManager.getEnabledAccessibilityServiceList(1).isEmpty();
    }

    public static HashMap<String, String> k(Map<String, JsonElement> map) {
        Set<Map.Entry<String, JsonElement>> entrySet;
        if (map != null && (entrySet = map.entrySet()) != null && !entrySet.isEmpty()) {
            HashMap<String, String> hashMap = new HashMap<>();
            for (Map.Entry<String, JsonElement> entry : entrySet) {
                try {
                    hashMap.put(entry.getKey(), com.xunmeng.pinduoduo.basekit.util.l.b(entry.getValue()));
                } catch (Exception unused) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074Y4", "0");
                }
            }
            return hashMap;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.text.SpannableStringBuilder] */
    private static CharSequence m(boolean z, TextView textView, SkuItem skuItem, int i) {
        int b;
        int i2 = skuItem.status;
        boolean aZ = a.aZ();
        ?? r3 = com.pushsdk.a.d;
        if (aZ && skuItem.showContentList != null && l.u(skuItem.showContentList) != 0) {
            if (i2 != 0 && i2 != 1) {
                return com.pushsdk.a.d;
            }
            r3 = new SpannableStringBuilder();
            Iterator V = l.V(skuItem.showContentList);
            while (V.hasNext()) {
                k kVar = (k) V.next();
                if (kVar.f21751a == 1) {
                    int length = r3.length();
                    r3.append(" ");
                    com.xunmeng.pinduoduo.rich.span.e eVar = new com.xunmeng.pinduoduo.rich.span.e(textView, kVar.d, ScreenUtil.dip2px(kVar.c), ScreenUtil.dip2px(kVar.b), null);
                    com.xunmeng.pinduoduo.rich.span.e eVar2 = new com.xunmeng.pinduoduo.rich.span.e(textView, kVar.e, ScreenUtil.dip2px(kVar.c), ScreenUtil.dip2px(kVar.b), null);
                    float f = 9.0f;
                    if (i2 == 0) {
                        if (!z) {
                            eVar.d = 1;
                        }
                        if (z) {
                            f = 2.0f;
                        }
                        eVar.k(ScreenUtil.dip2px(f), ScreenUtil.dip2px(2.0f));
                        r3.setSpan(eVar, length, length + 1, 33);
                    } else {
                        if (!z) {
                            eVar2.d = 1;
                        }
                        if (z) {
                            f = 2.0f;
                        }
                        eVar2.k(ScreenUtil.dip2px(f), ScreenUtil.dip2px(2.0f));
                        r3.setSpan(eVar2, length, length + 1, 33);
                    }
                } else if (!TextUtils.isEmpty(kVar.h)) {
                    int length2 = r3.length();
                    r3.append(kVar.h);
                    if (i2 == 0) {
                        b = r.b(kVar.f, 16777215);
                    } else {
                        b = r.b(kVar.g, 14691876);
                    }
                    r3.setSpan(new ForegroundColorSpan(b), length2, r3.length(), 33);
                    r3.setSpan(new v.a(ScreenUtil.dip2px(i), b, false), length2, r3.length(), 33);
                }
            }
        }
        return r3;
    }

    public static String a(aa aaVar) {
        SkuSection skuSection;
        GoodsUIResponse k = t.k(aaVar);
        if (k == null || (skuSection = k.getSkuSection()) == null) {
            return null;
        }
        return skuSection.getSizeChart();
    }

    public static com.xunmeng.pinduoduo.goods.entity.a.d b(aa aaVar) {
        SkuSection skuSection;
        GoodsUIResponse k = t.k(aaVar);
        if (k == null || (skuSection = k.getSkuSection()) == null) {
            return null;
        }
        return skuSection.getSkuSpecTip();
    }

    public static List<com.xunmeng.pinduoduo.goods.entity.a.a> d(aa aaVar) {
        SkuSection skuSection;
        GoodsUIResponse k = t.k(aaVar);
        if (k == null || (skuSection = k.getSkuSection()) == null) {
            return null;
        }
        return skuSection.getImpTracks();
    }

    public static CharSequence j(boolean z, TextView textView, SkuItem skuItem, int i) {
        return m(z, textView, skuItem, i);
    }

    public static f l(aa aaVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        return t.h(aaVar);
    }
}
