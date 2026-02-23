package com.xunmeng.pinduoduo.apm.caton;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import java.util.LinkedHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e implements h {
    @Override // com.xunmeng.pinduoduo.apm.caton.h
    public boolean d(final String str, final long j) {
        if (TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.Debug", "notifyCatonDetected trace is emtpy, return.");
            return false;
        }
        PapmThreadPool.b().d().post("DebugCatonDetectorStrategy#catonNotifyUser", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.caton.e.1
            @Override // java.lang.Runnable
            public void run() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("trace：", str);
                linkedHashMap.put("cost time：", String.valueOf(j) + "ms");
                com.xunmeng.pinduoduo.apm.common.utils.b.m("danger!!! find long time cost method", linkedHashMap, "lag");
            }
        });
        return true;
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.h
    public boolean a() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.h
    public boolean b() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.h
    public int c() {
        return 60000;
    }
}
