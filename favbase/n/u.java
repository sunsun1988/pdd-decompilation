package com.xunmeng.pinduoduo.favbase.n;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u {
    public static void a(Context context, String str, Map<String, String> map) {
        b(context, str, null, map);
    }

    public static void b(Context context, String str, String str2, Map<String, String> map) {
        c(context, str, str2, 0, map);
    }

    public static void c(Context context, String str, String str2, int i, Map<String, String> map) {
        d(context, str, str2, 0L, i, map);
    }

    public static void d(Context context, String str, String str2, long j, int i, Map<String, String> map) {
        if (!TextUtils.isEmpty(str)) {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R(e(), str) || NewAppConfig.c()) {
                ForwardProps forwardProps = new ForwardProps(PageUrlJoint.mall("pdd_mall", str));
                forwardProps.setType("pdd_mall");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("mall_id", str);
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("goods_id", str2);
                    }
                    jSONObject.put("sort_type", i);
                    if (j > 0) {
                        jSONObject.put("merge_pay_collect_order_amount", j);
                    }
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                forwardProps.setProps(jSONObject.toString());
                if (map == null) {
                    com.xunmeng.pinduoduo.router.e.a(context, forwardProps, null);
                } else {
                    com.xunmeng.pinduoduo.router.e.a(context, forwardProps, map);
                }
            }
        }
    }

    private static String e() {
        if (NewAppConfig.c()) {
            return "1";
        }
        return "606";
    }
}
