package com.xunmeng.pinduoduo.secure.c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.util.Base64;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.secure.SecureNative;
import com.xunmeng.pinduoduo.secure.ab;
import com.xunmeng.pinduoduo.secure.d.g;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private String b(Context context, int[] iArr) {
        String str = com.pushsdk.a.d;
        if (iArr == null) {
            com.xunmeng.pinduoduo.secure.d.e.d("Pdd.IAT4", "getLablesFromCache paklist is empty");
            return com.pushsdk.a.d;
        }
        if (ab.f20514a.c("ab_protect_loadLabel_5550", true)) {
            long currentTimeMillis = System.currentTimeMillis();
            long d = currentTimeMillis - h.d(com.xunmeng.pinduoduo.secure.d.d.b("last_load_lable_check_time", "-1"));
            if (d < 604800000) {
                com.xunmeng.pinduoduo.secure.d.e.h("Pdd.IAT4", "getLablesFromCache last crash interval:%s", Long.valueOf(d));
                return com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.secure.d.d.c("last_load_lable_check_time", com.pushsdk.a.d + currentTimeMillis);
        }
        com.xunmeng.pinduoduo.secure.d.e.e("Pdd.IAT4", "getLablesFromCache size:%s", Integer.valueOf(iArr.length));
        context.getPackageManager();
        for (int i = 0; i < iArr.length; i++) {
            if (i != 0 && i % 20 == 0) {
                com.xunmeng.pinduoduo.secure.d.e.f("Pdd.IAT4", "getLablesFromCache sleep:%d", Integer.valueOf(i));
                try {
                    Thread.sleep(5000L);
                } catch (InterruptedException unused) {
                }
            }
            int b = l.b(iArr, i);
            if (b >= 0 && g.e()) {
                String c = c(context, b);
                if (!TextUtils.isEmpty(c)) {
                    str = str + c + ";";
                }
            }
        }
        com.xunmeng.pinduoduo.secure.d.d.d("last_load_lable_check_time");
        com.xunmeng.pinduoduo.secure.d.e.b("Pdd.IAT4", "getLablesFromCache:%s", str);
        return str;
    }

    private String c(Context context, int i) {
        String charSequence;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(com.xunmeng.pinduoduo.app_album.album.adapter.f.j, 2);
            hashMap.put("index", Integer.valueOf(i));
            Object gal = SecureNative.gal(context, hashMap);
            if (gal instanceof PackageInfo) {
                PackageInfo packageInfo = (PackageInfo) gal;
                CharSequence loadLabel = packageInfo.applicationInfo.loadLabel(context.getPackageManager());
                if (loadLabel == null) {
                    charSequence = com.pushsdk.a.d;
                } else {
                    charSequence = loadLabel.toString();
                }
                return Base64.encodeToString((packageInfo.packageName + ":" + charSequence).getBytes(), 2);
            }
            return com.pushsdk.a.d;
        } catch (Throwable unused) {
            return com.pushsdk.a.d;
        }
    }

    public JSONObject a(Context context, Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!map.containsKey("version")) {
                jSONObject.put("version", GalerieService.APPID_C);
            }
            String[] split = map.remove("keys").split(",");
            int[] iArr = null;
            if (split != null) {
                int length = split.length;
                int[] iArr2 = new int[length];
                for (int i = 0; i < length; i++) {
                    try {
                        iArr2[i] = Integer.parseInt(split[i]);
                    } catch (Exception unused) {
                        iArr2[i] = -1;
                    }
                }
                iArr = iArr2;
            }
            jSONObject.put("label_list", b(context, iArr));
            for (String str : map.keySet()) {
                jSONObject.put(str, l.h(map, str));
            }
            jSONObject.put("android_id", com.xunmeng.pinduoduo.sensitive_api.j.c.p(context, "com.xunmeng.pinduoduo.secure.old.InfoAppendType4Old"));
        } catch (Exception e) {
            com.xunmeng.pinduoduo.secure.d.e.g("Pdd.IAT4", "getAppendStr err:" + e);
        }
        return jSONObject;
    }
}
