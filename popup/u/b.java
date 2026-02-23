package com.xunmeng.pinduoduo.popup.u;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.r;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static Pair<String, JSONObject> b(Fragment fragment) {
        JSONObject jSONObject = null;
        if (fragment == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074vq", "0");
            return new Pair<>(null, null);
        }
        Bundle arguments = fragment.getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            ForwardProps forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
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
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074vr", "0");
        return new Pair<>(null, null);
    }

    public static String a(Fragment fragment, String str, String str2) {
        Pair<String, JSONObject> b = b(fragment);
        String c = c((String) b.first, (JSONObject) b.second, str);
        if (TextUtils.isEmpty(c)) {
            return str2;
        }
        return c;
    }

    private static String c(String str, JSONObject jSONObject, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Map<String, String> b = r.b(str);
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
