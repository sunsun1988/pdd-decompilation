package com.xunmeng.pinduoduo.process_start_stat;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    static boolean f19574a = k();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T b(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            return (T) declaredField.get(obj);
        } catch (Throwable th) {
            Logger.e("ProcessTrace", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String c(Intent intent) {
        ComponentName componentName;
        if (intent != null) {
            componentName = intent.getComponent();
        } else {
            componentName = null;
        }
        if (componentName != null) {
            return componentName.getClassName();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String f(Intent intent) {
        if (intent == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074AY", "0");
            return null;
        } else if (RomOsUtil.c()) {
            return j(intent);
        } else {
            if (RomOsUtil.m()) {
                return l(intent);
            }
            if (RomOsUtil.a() || RomOsUtil.p()) {
                return i(intent);
            }
            return null;
        }
    }

    public static Map<String, String> g(Uri uri) {
        HashMap hashMap = null;
        if (uri == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074BB", "0");
            return null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074BC\u0005\u0007%s", "0", uri.toString());
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
            hashMap = new HashMap();
            for (String str : queryParameterNames) {
                if (!TextUtils.isEmpty(str)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074C1\u0005\u0007%s\u0005\u0007%s", "0", str, q.a(uri, str));
                    l.I(hashMap, str, q.a(uri, str));
                }
            }
        }
        return hashMap;
    }

    private static byte[] n(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    private static byte[] o(byte[] bArr) {
        int length = bArr.length % 2 == 0 ? bArr.length : bArr.length - 1;
        for (int i = 0; i < length; i += 2) {
            byte b = bArr[i];
            int i2 = i + 1;
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String d(Intent intent) {
        if (intent != null) {
            return intent.getAction();
        }
        return null;
    }

    public static String e(Intent intent) {
        if (intent == null) {
            return null;
        }
        String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "from");
        if (TextUtils.isEmpty(f)) {
            f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, Consts.PAGE_SOURCE);
        }
        if (TextUtils.isEmpty(f)) {
            return com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "from_package");
        }
        return f;
    }

    public static boolean h() {
        Logger.logI("Pdd.ProcessTraceUtils", "trackMsgIdEnable: " + f19574a, "0");
        return f19574a;
    }

    private static String i(Intent intent) {
        byte[] l = com.xunmeng.pinduoduo.aop_defensor.j.l(intent, "msg_data");
        if (l == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Bj", "0");
            return null;
        }
        try {
            String str = new String(l, "UTF-8");
            Logger.logI("Pdd.ProcessTraceUtils", "content: " + str, "0");
            return new JSONObject(new String(l, "UTF-8")).getString("sub_msg_id");
        } catch (Throwable th) {
            Logger.logE("Pdd.ProcessTraceUtils", "get hw msgId error: " + l.r(th), "0");
            return null;
        }
    }

    private static String j(Intent intent) {
        try {
            return new JSONObject(com.xunmeng.pinduoduo.aop_defensor.j.f(intent, LiveChatRichSpan.CONTENT_TYPE_CONTENT)).getString("sub_msg_id");
        } catch (Throwable th) {
            Logger.logE("Pdd.ProcessTraceUtils", l.r(th), "0");
            return null;
        }
    }

    private static String l(Intent intent) {
        try {
            String m = m(com.xunmeng.pinduoduo.aop_defensor.j.f(intent, LiveChatRichSpan.CONTENT_TYPE_CONTENT));
            Logger.logI("Pdd.ProcessTraceUtils", m, "0");
            return new JSONObject(m).getString("sub_msg_id");
        } catch (Throwable th) {
            Logger.logE("Pdd.ProcessTraceUtils", l.r(th), "0");
            return null;
        }
    }

    private static String m(String str) throws Throwable {
        SecretKey generateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(Base64.decode(p(), 0)));
        Cipher cipher = Cipher.getInstance("DES");
        cipher.init(2, generateSecret);
        return new String(cipher.doFinal(Base64.decode(str, 0)), Charset.defaultCharset()).trim();
    }

    private static String p() {
        return new String(o(n("com.nearme.mcs")), Charset.forName("UTF-8"));
    }

    private static boolean k() {
        if (!com.aimi.android.common.build.b.k()) {
            return false;
        }
        if (!RomOsUtil.a() && !RomOsUtil.p()) {
            return true;
        }
        return AbTest.instance().isFlowControl("ab_track_msg_id_in_app_acted_5960", false);
    }
}
