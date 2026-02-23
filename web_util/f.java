package com.xunmeng.pinduoduo.web_util;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f {
    public static String a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00076bq", "0");
                return null;
            } else if (str.contains("/../")) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00076br\u0005\u0007%s", "0", str);
                return null;
            } else {
                String n = com.xunmeng.pinduoduo.r.b.c.f19687a.n(str);
                if (!TextUtils.isEmpty(n)) {
                    return n;
                }
                String absolutePath = new File(NewBaseApplication.getContext().getFilesDir(), ".components").getAbsolutePath();
                File file = new File(absolutePath + "/web.pinduoduo/" + str);
                if (!file.exists()) {
                    return null;
                }
                return file.getAbsolutePath();
            }
        } catch (Exception unused) {
            PLog.logW("Web.ComponentFileUtils", "file is not exists and key=" + str, "0");
            return null;
        }
    }
}
