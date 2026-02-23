package com.xunmeng.pinduoduo.data_reporter;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    private Map<String, a> g = new HashMap();
    private com.xunmeng.pinduoduo.data_reporter.d.c h;
    private com.xunmeng.pinduoduo.data_reporter.a.a i;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void c(String str, Map<String, String> map, int i) {
        if (map != null && !map.isEmpty()) {
            HashMap hashMap = new HashMap(map);
            long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "time"));
            if (b <= 0) {
                b = TimeStamp.getRealLocalTimeV2();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "time", String.valueOf(b));
            }
            long j = b;
            String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "log_id");
            if (TextUtils.isEmpty(str2)) {
                str2 = StringUtil.get32UUID();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "log_id", str2);
            }
            String str3 = str2;
            if (TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "_prio"))) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "_prio", String.valueOf(i));
            }
            if (k.b((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "app_version"), j)) {
                Logger.logI("DataReporter.DataDispatcher", "filtered tracking biz " + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "op")) + "_" + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "sub_op")), "0");
                return;
            }
            k(str, i).a(new com.xunmeng.pinduoduo.data_reporter.b.a(str3, str, i, com.xunmeng.pinduoduo.data_reporter.f.a.a(hashMap), j));
            Logger.logI("DataReporter.DataDispatcher", "saved logid " + str3 + ", prio " + i + ", biz " + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "op")) + "_" + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "sub_op")) + ", seq " + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "_ck_seq")) + ", channel_seq " + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "_ck_seq_c")), "0");
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073h7", "0");
    }

    private a k(String str, int i) {
        String str2 = str + ":" + i;
        a aVar = (a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.g, str2);
        if (aVar != null) {
            return aVar;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073hh\u0005\u0007%s\u0005\u0007%d", "0", str, Integer.valueOf(i));
        a aVar2 = new a(this.i, this.h, str, i);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.g, str2, aVar2);
        return aVar2;
    }

    public void a() {
        PddHandler b = this.h.b();
        if (b == null) {
            return;
        }
        b.post("DataReporter.notify", new Runnable(this) { // from class: com.xunmeng.pinduoduo.data_reporter.g

            /* renamed from: a  reason: collision with root package name */
            private final e f13894a;

            @Override // java.lang.Runnable
            public void run() {
                this.f13894a.d();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13894a = this;
            }
        });
    }

    public void b(final String str, final int i, final Map<String, String> map) {
        PddHandler b = this.h.b();
        if (b == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073gD", "0");
            return;
        }
        this.h.e(str, i, map);
        b.post("DataReporter.send", new Runnable(this, str, map, i) { // from class: com.xunmeng.pinduoduo.data_reporter.h

            /* renamed from: a  reason: collision with root package name */
            private final e f13895a;
            private final String b;
            private final Map c;
            private final int d;

            @Override // java.lang.Runnable
            public void run() {
                this.f13895a.c(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13895a = this;
                this.b = str;
                this.c = map;
                this.d = i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d() {
        for (a aVar : this.g.values()) {
            aVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(com.xunmeng.pinduoduo.data_reporter.d.d dVar) {
        this.i.d(dVar.c());
    }

    public e(final com.xunmeng.pinduoduo.data_reporter.d.c cVar) {
        com.xunmeng.pinduoduo.data_reporter.d.b bVar;
        PddHandler b;
        if (cVar == null || (b = (bVar = new com.xunmeng.pinduoduo.data_reporter.d.b(cVar)).b()) == null) {
            return;
        }
        this.h = bVar;
        b.post("DataReporter.load", new Runnable(this, cVar) { // from class: com.xunmeng.pinduoduo.data_reporter.f

            /* renamed from: a  reason: collision with root package name */
            private final e f13893a;
            private final com.xunmeng.pinduoduo.data_reporter.d.c b;

            @Override // java.lang.Runnable
            public void run() {
                this.f13893a.e(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13893a = this;
                this.b = cVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(com.xunmeng.pinduoduo.data_reporter.d.c cVar) {
        final com.xunmeng.pinduoduo.data_reporter.d.d c = cVar.c();
        com.xunmeng.pinduoduo.data_reporter.a.a aVar = new com.xunmeng.pinduoduo.data_reporter.a.a(c.b());
        this.i = aVar;
        Set<Pair<String, Integer>> e = aVar.e();
        if (e != null) {
            Logger.logI("DataReporter.DataDispatcher", "dispatchLocalData " + e, "0");
            for (Pair<String, Integer> pair : e) {
                k((String) pair.first, p.b((Integer) pair.second));
            }
        }
        cVar.b().postDelayed("DataReporter.trim", new Runnable(this, c) { // from class: com.xunmeng.pinduoduo.data_reporter.i

            /* renamed from: a  reason: collision with root package name */
            private final e f13896a;
            private final com.xunmeng.pinduoduo.data_reporter.d.d b;

            @Override // java.lang.Runnable
            public void run() {
                this.f13896a.f(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13896a = this;
                this.b = c;
            }
        }, 60000L);
    }
}
