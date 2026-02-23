package com.xunmeng.pinduoduo.fastjs.e;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import meco.core.utils.MecoCoreUtil;
import meco.logger.MecoShell;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private volatile int d;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.fastjs.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0636a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14907a = new a();
    }

    private static String e() {
        String str;
        try {
            String y = m.j().y("abandon_functional_webview", com.pushsdk.a.d);
            if (TextUtils.isEmpty(y)) {
                return com.pushsdk.a.d;
            }
            JSONObject jSONObject = new JSONObject(y);
            if (MecoCoreUtil.c()) {
                str = "meco_64_min_version";
            } else {
                str = "meco_32_min_version";
            }
            return jSONObject.optString(str);
        } catch (Exception e) {
            Logger.logE("Web.WebAutoRefreshService", "AbandonFunctionalWebViewService getMinMecoVersion error : " + l.s(e), "0");
            return com.pushsdk.a.d;
        }
    }

    public boolean b() {
        try {
        } catch (Exception e) {
            Logger.logE("Web.WebAutoRefreshService", "AbandonFunctionalWebViewService init error : " + l.s(e), "0");
        }
        if (this.d > 0) {
            if (2 != this.d) {
                return false;
            }
            return true;
        }
        String e2 = e();
        if (TextUtils.isEmpty(e2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073oT", "0");
            return false;
        }
        String mecoCoreVersion = MecoShell.getInstance().getMecoCoreVersion();
        if (TextUtils.isEmpty(mecoCoreVersion)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073pO", "0");
            return false;
        } else if (MecoCoreUtil.b(mecoCoreVersion, e2) != -1) {
            this.d = 2;
            return true;
        } else {
            this.d = 1;
            return false;
        }
    }

    private a() {
        this.d = 0;
    }

    public boolean c() {
        return !TextUtils.isEmpty(e());
    }

    public static a a() {
        return C0636a.f14907a;
    }
}
