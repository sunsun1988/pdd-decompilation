package com.xunmeng.pinduoduo.sp_report;

import android.os.Handler;
import android.os.Message;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.ab.api.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.sp_monitor.SpData;
import com.xunmeng.pinduoduo.sp_monitor.b;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private final PddHandler d = HandlerBuilder.generateWork(ThreadBiz.STG).noLog().callback(new Handler.Callback() { // from class: com.xunmeng.pinduoduo.sp_report.b.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                b.this.e();
                b.this.d.sendEmptyMessageDelayed("SpReporter#handleMessage", 1, 15000L);
                return true;
            }
            return false;
        }
    }).build();

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static b f22713a = new b();
    }

    private void f(Map<String, String> map, Map<String, Long> map2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000755P", "0");
        ITracker.PMMReport().customReport(new c.a().q(90301L).n(map).o(map2).v());
    }

    public void a() {
        final com.xunmeng.pinduoduo.sp_report.a aVar = new com.xunmeng.pinduoduo.sp_report.a();
        aVar.c(aVar.e());
        b.a.f22698a.a(aVar);
        AbTest.instance().addAbChangeListener(new e() { // from class: com.xunmeng.pinduoduo.sp_report.b.2
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                com.xunmeng.pinduoduo.sp_report.a aVar2 = aVar;
                aVar2.c(aVar2.e());
            }
        });
        this.d.sendEmptyMessageDelayed("SpReporter#init", 1, 15000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (AbTest.instance().isFlowControl("ab_sp_report_sp_data_61100", false)) {
            List<SpData> c = b.a.f22698a.c();
            if (c.isEmpty()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000755h", "0");
                return;
            }
            Iterator V = l.V(c);
            while (V.hasNext()) {
                SpData spData = (SpData) V.next();
                if (spData != null) {
                    HashMap hashMap = new HashMap();
                    HashMap hashMap2 = new HashMap();
                    l.I(hashMap2, "id", Long.valueOf(spData.getId()));
                    l.I(hashMap, "sp_name", spData.getSpName());
                    l.I(hashMap, "caller", spData.getCaller());
                    l.I(hashMap2, "fileSize", Long.valueOf(spData.getFileSize()));
                    Iterator V2 = l.V(spData.getKvData());
                    while (V2.hasNext()) {
                        SpData.KvData kvData = (SpData.KvData) V2.next();
                        if (kvData != null) {
                            HashMap hashMap3 = new HashMap(hashMap);
                            HashMap hashMap4 = new HashMap(hashMap2);
                            l.I(hashMap3, "key", kvData.getKey());
                            l.I(hashMap3, "timestamp", kvData.getTimestamp());
                            l.I(hashMap4, "valueLength", Long.valueOf(kvData.getValueLength()));
                            l.I(hashMap3, "opType", kvData.getOpType());
                            l.I(hashMap3, "pageUrl", kvData.getPageUrl());
                            f(hashMap3, hashMap4);
                        }
                    }
                }
            }
            b.a.f22698a.e();
        }
    }
}
