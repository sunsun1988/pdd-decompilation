package com.xunmeng.pinduoduo.apm.anr.cause.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.apm.anr.cause.AnrCause;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements c {
    private String b(String str) {
        return str.replaceFirst("when.*?\\s", com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.apm.anr.cause.a.c
    public boolean a(String[] strArr, AnrCause anrCause) {
        if (strArr != null && strArr.length >= 20 && anrCause != null) {
            try {
                int length = strArr.length;
                String[] strArr2 = new String[strArr.length];
                String str = null;
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    if (!TextUtils.isEmpty(strArr[i2])) {
                        String b = b(strArr[i2]);
                        strArr2[i2] = b;
                        if (!TextUtils.isEmpty(b)) {
                            if (b.equals(str)) {
                                i++;
                            } else if (i > 0) {
                                i--;
                            } else {
                                i = 1;
                                str = b;
                            }
                        }
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    if (str.equals(strArr2[i4])) {
                        i3++;
                    }
                }
                if (i3 > length / 2) {
                    anrCause.i("Too Many Message:" + str);
                    com.xunmeng.pinduoduo.apm.common.b.g("Papm.CrashPlugin.DefaultPendingMessageCauseParser", "too many message:" + str);
                    if (TextUtils.isEmpty(anrCause.d())) {
                        anrCause.b(AnrCause.AnrCauseType.REPEAT_MESSAGE);
                        anrCause.e(str);
                    }
                }
            } catch (Exception e) {
                com.xunmeng.pinduoduo.apm.common.b.h("Papm.CrashPlugin.DefaultPendingMessageCauseParser", "Parse Anr Cause Error:", e);
            }
        }
        return false;
    }
}
