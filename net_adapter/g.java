package com.xunmeng.pinduoduo.net_adapter;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final g f18241a = new g();
    }

    public f b(List<String> list) {
        if (list != null && l.u(list) != 0) {
            try {
                f fVar = new f();
                for (String str : list) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000746X\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(fVar.e(fVar.b(str), fVar.a())));
                }
                return fVar;
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000746Y\u0005\u0007%s", "0", e.toString());
                return null;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000746W", "0");
        return null;
    }

    public String c(f fVar, String str) {
        if (fVar != null && !TextUtils.isEmpty(str)) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                String c = fVar.c(str, fVar.a());
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                h.a(str, c, currentTimeMillis2);
                if (!TextUtils.isEmpty(c)) {
                    Logger.logI("NetAdapter.PrefixTreeManager", "input path:" + str + " find result: " + c + " cost:" + currentTimeMillis2, "0");
                }
                return c;
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000747G\u0005\u0007%s", "0", e.toString());
                return null;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000747x", "0");
        return null;
    }

    private g() {
    }

    public static g a() {
        return a.f18241a;
    }
}
