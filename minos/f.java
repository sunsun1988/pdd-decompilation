package com.xunmeng.pinduoduo.minos;

import android.os.Build;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f implements h {
    private String c;
    private Set<String> d;

    @Override // com.xunmeng.pinduoduo.minos.h
    public void a(JsonObject jsonObject) {
        if (jsonObject != null) {
            try {
                if (!jsonObject.isJsonNull() && jsonObject.get("version_release") != null && jsonObject.get("model") != null && jsonObject.get("model").isJsonArray()) {
                    this.c = jsonObject.get("version_release").getAsString();
                    this.d = new HashSet();
                    com.google.gson.g asJsonArray = jsonObject.get("model").getAsJsonArray();
                    if (asJsonArray.f() > 0) {
                        for (int i = 0; i < asJsonArray.f(); i++) {
                            if (asJsonArray.g(i) == null) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u000740f", "0");
                            } else {
                                this.d.add(asJsonArray.g(i).getAsString());
                            }
                        }
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                Logger.e("Minos", "MinosBaseOneTask:json parse error", e);
                return;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000740e", "0");
    }

    @Override // com.xunmeng.pinduoduo.minos.h
    public boolean b() {
        String str = Build.VERSION.RELEASE;
        String str2 = this.c;
        if (str2 != null && e(str, str2) < 0) {
            return true;
        }
        String str3 = Build.MODEL;
        Set<String> set = this.d;
        if (set != null && set.contains(str3)) {
            return true;
        }
        return false;
    }

    private int e(String str, String str2) {
        int i;
        int i2;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "\\.");
            String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(str2, "\\.");
            int length = k.length;
            int length2 = k2.length;
            for (int i3 = 0; i3 < Math.max(length, length2); i3++) {
                try {
                    if (i3 < length) {
                        i = Integer.parseInt(k[i3]);
                    } else {
                        i = 0;
                    }
                    if (i3 < length2) {
                        i2 = Integer.parseInt(k2[i3]);
                    } else {
                        i2 = 0;
                    }
                    if (i != i2) {
                        if (i > i2) {
                            return 1;
                        }
                        return -1;
                    }
                } catch (Exception e) {
                    Logger.e("Minos", "MinosBaseOneTask:compareVersion version error", e);
                }
            }
            return 0;
        }
        Logger.logE("Minos", "version is empty, version1 is " + str + ", version2 is " + str2, "0");
        return 0;
    }
}
