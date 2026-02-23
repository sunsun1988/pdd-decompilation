package com.xunmeng.pinduoduo.pdd_bandage.a;

import android.app.PddActivityThread;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.util.Log;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k implements com.xunmeng.pinduoduo.l.b.d {
    private boolean b(Throwable th) {
        String r;
        Throwable cause = th.getCause();
        if (cause != null && (r = l.r(cause)) != null) {
            return r.contains("webview_data.lock: open failed: EACCES (Permission denied)");
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.l.b.d
    public boolean a(Thread thread, Throwable th) {
        if (b(th)) {
            ApplicationInfo applicationInfo = PddActivityThread.getApplication().getApplicationInfo();
            Log.i("WebViewFileNotFound", applicationInfo.dataDir + " canWrite " + new File(applicationInfo.dataDir).canWrite());
            com.xunmeng.pinduoduo.l.c.c(th);
            int e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("bandage.webview_file_not_found_5899", "0"), 0);
            Logger.logI("WebViewFileNotFound", "mode " + e, "0");
            if (e != 0) {
                if (1 == e) {
                    return true;
                }
                if (2 == e) {
                    Process.killProcess(Process.myPid());
                    return true;
                }
            }
        }
        return false;
    }
}
