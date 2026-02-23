package com.xunmeng.pinduoduo.popup.u;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.util.ac;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    public static Map<String, String> a(Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (ac.c(map)) {
            return hashMap;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey().startsWith("refer_")) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, entry.getKey(), entry.getValue());
            }
        }
        return hashMap;
    }

    public static Map<String, String> b(Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (ac.c(map)) {
            return hashMap;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!entry.getKey().startsWith("refer_")) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, entry.getKey(), entry.getValue());
            }
        }
        return hashMap;
    }

    public static Map<String, String> c(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap();
        }
        HashMap<String, String> hashMap = new HashMap<>();
        try {
            hashMap = JSONFormatUtils.json2Map(com.xunmeng.pinduoduo.aop_defensor.k.a(str));
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        if (hashMap == null) {
            return new HashMap();
        }
        return hashMap;
    }
}
