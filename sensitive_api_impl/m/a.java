package com.xunmeng.pinduoduo.sensitive_api_impl.m;

import android.media.AudioManager;
import com.xunmeng.pinduoduo.sensitive_api_impl.b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static void a(AudioManager audioManager, int i, int i2, int i3, String str) {
        b.d("13", "89", b(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)), str);
        audioManager.setStreamVolume(i, i2, i3);
    }

    private static Map<String, String> b(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            HashMap hashMap = new HashMap();
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                hashMap.put("params" + i, String.valueOf(objArr[i]));
            }
            return hashMap;
        }
        return new HashMap();
    }
}
