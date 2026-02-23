package com.xunmeng.pinduoduo.web_util;

import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class n {
    private static Pair<String, JSONObject> c(Fragment fragment) {
        JSONObject jSONObject = null;
        if (fragment == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074vq", "0");
            return new Pair<>(null, null);
        } else if (fragment.getArguments() != null && fragment.getArguments().containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            ForwardProps forwardProps = (ForwardProps) fragment.getArguments().getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            if (forwardProps == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00074vs", "0");
                return new Pair<>(null, null);
            }
            String props = forwardProps.getProps();
            if (!TextUtils.isEmpty(props)) {
                try {
                    jSONObject = new JSONObject(props);
                } catch (Exception unused) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074vt", "0");
                }
            }
            return new Pair<>(forwardProps.getUrl(), jSONObject);
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074vr", "0");
            return new Pair<>(null, null);
        }
    }

    public static boolean a(Fragment fragment, String str, boolean z) {
        Pair<String, JSONObject> c = c(fragment);
        String d = d((String) c.first, (JSONObject) c.second, str);
        if (TextUtils.isEmpty(d)) {
            return z;
        }
        if (!TextUtils.equals(d, "1") && !TextUtils.equals(d.toLowerCase(), "true")) {
            return false;
        }
        return true;
    }

    public static String b(Fragment fragment, String str, String str2) {
        Pair<String, JSONObject> c = c(fragment);
        String d = d((String) c.first, (JSONObject) c.second, str);
        if (TextUtils.isEmpty(d)) {
            return str2;
        }
        return d;
    }

    private static String d(String str, JSONObject jSONObject, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Map<String, String> b = com.xunmeng.pinduoduo.basekit.util.r.b(str);
            if (!TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(b, str2))) {
                return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(b, str2);
            }
        }
        if (jSONObject != null) {
            String optString = jSONObject.optString(str2);
            if (!TextUtils.isEmpty(optString)) {
                return optString;
            }
            return optString;
        }
        return null;
    }
}
