package com.xunmeng.pinduoduo.share.web;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.share.utils.u;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static void a(int i, final String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074SX\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), str);
        if (i != 1) {
            if (i != 2) {
                com.xunmeng.pinduoduo.popup.i.a().c(str);
                return;
            }
            ArrayList arrayList = new ArrayList();
            String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "\n");
            int length = k.length;
            boolean z = false;
            for (int i2 = 0; i2 < length; i2++) {
                String str2 = k[i2];
                if (TextUtils.isEmpty(str2)) {
                    str2 = com.pushsdk.a.d;
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.m(str2) > 9) {
                    z = true;
                }
                arrayList.add(str2);
            }
            arrayList.add(com.pushsdk.a.d);
            com.xunmeng.pinduoduo.popup.i.a().d(arrayList);
            if (z) {
                u.c(str);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.popup.i.a().d(new ArrayList<String>(str) { // from class: com.xunmeng.pinduoduo.share.web.CipherWriter$1
            final /* synthetic */ String val$text;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.val$text = str;
                add(str);
                add(com.pushsdk.a.d);
            }
        });
    }
}
