package com.xunmeng.pinduoduo.event.d;

import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static String a(String str) {
        if (str == null) {
            return com.pushsdk.a.d;
        }
        try {
            if (!b.c(str)) {
                return r.d(str, "UTF-8");
            }
            com.xunmeng.pinduoduo.event.h.a.d("Track.EncodeUtil", "get encoded value %s", str);
            HashMap hashMap = new HashMap();
            l.I(hashMap, "value", str);
            com.xunmeng.pinduoduo.event.error.a.a(ErrorCode.EVENT_DATA_ENCODED, hashMap);
            return str;
        } catch (UnsupportedEncodingException e) {
            com.xunmeng.pinduoduo.event.h.a.d("Track.EncodeUtil", "UnsupportedEncodingException e:%s", Log.getStackTraceString(e));
            if (b.c(str)) {
                return r.e(str);
            }
            return str;
        } catch (IllegalArgumentException e2) {
            com.xunmeng.pinduoduo.event.h.a.d("Track.EncodeUtil", "IllegalArgumentException e:%s", Log.getStackTraceString(e2));
            return r.e(str);
        }
    }
}
