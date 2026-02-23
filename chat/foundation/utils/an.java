package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.graphics.Bitmap;
import android.util.Base64;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class an {

    /* renamed from: a  reason: collision with root package name */
    public static Map<String, Integer> f11361a = new HashMap<String, Integer>() { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.ResourcesMapUtil$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put("ic_chat_refund_success", Integer.valueOf((int) R.drawable.pdd_res_0x7f07056c));
        }
    };

    public static String b(String str) {
        if (!f11361a.containsKey(str)) {
            return com.pushsdk.a.d;
        }
        return (String) m.a.a((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(f11361a, str)).g(ao.f11362a).g(ap.f11363a).c(com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String c(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                try {
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    return encodeToString;
                } catch (Exception e) {
                    PLog.logE("ResourcesMapUtil", Log.getStackTraceString(e), "0");
                    return encodeToString;
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                } catch (Exception e2) {
                    PLog.logE("ResourcesMapUtil", Log.getStackTraceString(e2), "0");
                }
                throw th;
            }
        } catch (Exception e3) {
            PLog.logE("ResourcesMapUtil", Log.getStackTraceString(e3), "0");
            try {
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
            } catch (Exception e4) {
                PLog.logE("ResourcesMapUtil", Log.getStackTraceString(e4), "0");
            }
            return null;
        }
    }
}
