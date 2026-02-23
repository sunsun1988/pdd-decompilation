package com.xunmeng.pinduoduo.friend.g;

import android.content.Context;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.router.e;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a(Context context, int i, int i2, Map<String, String> map) {
        if (context != null) {
            ForwardProps forwardProps = new ForwardProps("timeline.html");
            forwardProps.setType("pdd_moments");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("timeline_state", i);
                jSONObject.put("from", i2);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            forwardProps.setProps(jSONObject.toString());
            e.e(context, forwardProps, map, null, null, false, 0, R.anim.pdd_res_0x7f010029);
        }
    }

    public static void b(Context context, String str) {
        if (context != null) {
            ForwardProps forwardProps = new ForwardProps("friends_requests.html");
            forwardProps.setType("pdd_requesting_friends");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("category", str);
                jSONObject.put("social_from", 10100);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            forwardProps.setProps(jSONObject.toString());
            e.a(context, forwardProps, null);
        }
    }
}
