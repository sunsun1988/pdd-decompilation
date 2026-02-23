package com.xunmeng.pinduoduo.threadhelper;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ThreadInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090 A[Catch: all -> 0x0133, TryCatch #1 {all -> 0x0133, blocks: (B:3:0x0015, B:5:0x0052, B:7:0x0056, B:12:0x0060, B:14:0x0071, B:16:0x0075, B:21:0x007f, B:23:0x0090, B:25:0x0094, B:30:0x009e), top: B:54:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e1 A[Catch: all -> 0x012f, TryCatch #3 {all -> 0x012f, blocks: (B:31:0x00d6, B:33:0x00e1, B:35:0x00ed), top: B:58:0x00d6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(android.content.Context r17) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.threadhelper.ThreadInitTask.a(android.content.Context):void");
    }

    private void b(FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e) {
                Logger.e("ThreadInitTask", "closeOutputStream", e);
            }
        }
    }

    private void c(Properties properties, String str, String str2) {
        if (str != null && str2 != null) {
            properties.setProperty(str, str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000757o", "0");
        a(context);
    }
}
