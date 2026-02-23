package com.xunmeng.pinduoduo.goods.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.entity.IconTag;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class v {
    public static boolean c(IconTag iconTag) {
        if (iconTag != null && !TextUtils.isEmpty(iconTag.getUrl())) {
            return e(iconTag.getTagSeries(), iconTag.getId());
        }
        return false;
    }

    public static void a(Context context, String str, String str2, Map<String, String> map, String str3, JSONObject jSONObject) {
        if (!com.xunmeng.pinduoduo.util.x.a(context)) {
            return;
        }
        Uri uri = null;
        try {
            uri = Uri.parse(str2);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.goods.m.a.c.g(context, "GoodsDetail.GoodsMallUtils#forwardMallPage, [0]", e);
        }
        if (uri == null) {
            uri = com.xunmeng.pinduoduo.aop_defensor.r.a(PageUrlJoint.mall("pdd_mall", str3));
        }
        try {
            uri = uri.buildUpon().appendQueryParameter("goods_id", str).build();
        } catch (Exception e2) {
            com.xunmeng.pinduoduo.goods.m.a.c.g(context, "GoodsDetail.GoodsMallUtils#forwardMallPage, [1]", e2);
        }
        if (uri != null) {
            if (jSONObject != null) {
                RouterService.getInstance().builder(context, uri.toString()).s(jSONObject).t(map).r();
            } else {
                RouterService.getInstance().go(context, uri.toString(), map);
            }
        }
    }

    public static void b(Context context, String str, String str2, Map<String, String> map) {
        if (!com.xunmeng.pinduoduo.util.x.a(context)) {
            return;
        }
        Uri uri = null;
        try {
            uri = Uri.parse(str);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.goods.m.a.c.g(context, "GoodsDetail.GoodsMallUtils#forwardMallPage2, [0]", e);
        }
        if (uri == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ff", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(context, 51703, "mall_id_is_null", str);
            return;
        }
        try {
            uri = uri.buildUpon().appendQueryParameter("goods_id", str2).build();
        } catch (Exception e2) {
            com.xunmeng.pinduoduo.goods.m.a.c.g(context, "GoodsDetail.GoodsMallUtils#forwardMallPage2, [1]", e2);
        }
        if (uri != null) {
            RouterService.getInstance().go(context, uri.toString(), map);
        }
    }

    public static int d(CharSequence charSequence, TextView textView, int i) {
        int t = com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence);
        float[] fArr = new float[t];
        int i2 = 0;
        textView.getPaint().getTextWidths(charSequence, 0, t, fArr);
        float f = 0.0f;
        while (i2 < t) {
            f += com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, i2);
            if (f >= i) {
                break;
            }
            i2++;
        }
        return i2;
    }

    private static boolean e(int i, long j) {
        int indexOf = m.k().indexOf(Long.valueOf(j));
        int indexOf2 = m.j().indexOf(Integer.valueOf(i));
        if (indexOf > -1 && indexOf2 > -1) {
            return true;
        }
        return false;
    }
}
