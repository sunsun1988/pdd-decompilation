package com.xunmeng.pinduoduo.q;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.foundation.a.e;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private Map<String, e<String>> c = new HashMap();

    public void a() {
        if (this.c != null) {
            synchronized (this) {
                Map<String, e<String>> map = this.c;
                if (map != null) {
                    map.clear();
                    this.c = null;
                }
            }
        }
    }

    public Map<String, String> b() {
        HashMap hashMap;
        HashMap hashMap2 = new HashMap();
        synchronized (this) {
            hashMap = null;
            if (this.c != null) {
                HashMap hashMap3 = new HashMap(this.c);
                this.c.clear();
                this.c = null;
                hashMap = hashMap3;
            }
        }
        if (hashMap != null) {
            for (Map.Entry entry : hashMap.entrySet()) {
                try {
                    hashMap2.put((String) entry.getKey(), (String) ((e) entry.getValue()).get());
                } catch (Exception e) {
                    Logger.e("ColdStart.AppStartKibanaMonitor", e);
                }
            }
        }
        return hashMap2;
    }
}
