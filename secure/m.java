package com.xunmeng.pinduoduo.secure;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class m {
    private String b(Context context) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(com.xunmeng.pinduoduo.app_album.album.adapter.f.j, 4);
            Object gal = SecureNative.gal(context, hashMap);
            return gal instanceof byte[] ? Base64.encodeToString((byte[]) gal, 2) : com.pushsdk.a.d;
        } catch (Throwable unused) {
            return com.pushsdk.a.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONObject a(Map<String, String> map) {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            String b = b(NewBaseApplication.getContext());
            if (TextUtils.isEmpty(b)) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("code", i);
            jSONObject.put("r", b);
            if (!map.containsKey("version")) {
                jSONObject.put("version", 1);
            }
            for (String str : map.keySet()) {
                jSONObject.put(str, com.xunmeng.pinduoduo.aop_defensor.l.h(map, str));
            }
            return jSONObject;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }
}
