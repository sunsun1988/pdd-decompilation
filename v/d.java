package com.xunmeng.pinduoduo.v;

import android.app.PddActivityThread;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {
    private final com.xunmeng.pinduoduo.mmkv.a b;
    private String c;
    private long d;
    private boolean e;
    private final Map<String, Long> f = new HashMap();

    private long g(long j) {
        long j2 = j + 1;
        if (j2 > 1000000000) {
            return 1L;
        }
        return j2;
    }

    public void a(String str, int i, Map<String, String> map) {
        long g;
        long e;
        long g2;
        if (str == null) {
            return;
        }
        l.I(map, "_ck_p", this.c);
        if (this.e) {
            l.I(map, "_ck_seq", String.valueOf(0));
            l.I(map, "_ck_seq_c", String.valueOf(0));
            return;
        }
        synchronized (this) {
            g = g(this.d);
            this.d = g;
            this.b.putLong("_ck_seq", g);
        }
        l.I(map, "_ck_seq", String.valueOf(g));
        String str2 = str + ":" + i;
        synchronized (this.f) {
            Long l = (Long) l.h(this.f, str2);
            if (l != null) {
                e = p.c(l);
            } else {
                e = this.b.e(str2);
            }
            g2 = g(e);
            l.I(this.f, str2, Long.valueOf(g2));
            this.b.putLong(str2, g2);
        }
        l.I(map, "_ck_seq_c", String.valueOf(g2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d() {
        this.c = com.pushsdk.a.d;
        this.d = 0L;
        this.e = false;
        String currentProcessName = PddActivityThread.currentProcessName();
        if (!TextUtils.isEmpty(currentProcessName)) {
            int indexOf = currentProcessName.indexOf(":");
            if (indexOf == -1) {
                this.c = "main";
            } else {
                this.c = com.xunmeng.pinduoduo.aop_defensor.i.a(currentProcessName, indexOf + 1);
            }
        }
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.CS, "cstrk_dcs_643").a(MMKVCompat.ProcessMode.appendProcessName).f();
        this.b = f;
        if (f.l() == -1) {
            this.e = true;
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073gv", "0");
        }
        this.d = f.e("_ck_seq");
    }
}
