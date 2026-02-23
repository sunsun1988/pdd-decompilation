package com.xunmeng.pinduoduo.native_thread_monitor;

import android.content.Context;
import android.util.Log;
import com.aimi.android.common.util.k;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.dynamic_so.aa;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.threadpool.aw;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static boolean a(Context context, String str) {
        try {
            if (aw.e) {
                Logger.logI("SoLoader", str + " ready init local", "0");
                aa.a(str);
                return true;
            } else if (k.r(context, str)) {
                Logger.logI("SoLoader", str + " ready init", "0");
                k.n(context, str);
                return true;
            } else {
                List singletonList = Collections.singletonList(str);
                Logger.logI("SoLoader", str + " not ready init", "0");
                d.h(singletonList, new d.a() { // from class: com.xunmeng.pinduoduo.native_thread_monitor.b.1
                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onReady(String str2) {
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onFailed(String str2, String str3) {
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onLocalSoCheckEnd(boolean z, List<String> list) {
                    }
                });
                return false;
            }
        } catch (Throwable th) {
            Logger.logE("SoLoader", str + " load failed " + Log.getStackTraceString(th), "0");
            return false;
        }
    }
}
