package com.xunmeng.pinduoduo.timeline.extension.cmt;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.foundation.a.c;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.timeline.extension.customize.ConcurrentHashMapImpl;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static final String e = StringUtil.get32UUID();
    private static volatile Map<String, Integer> f;
    private final String g;
    private final Map<String, String> h;
    private final Map<String, String> i;
    private final Map<String, Float> j;
    private final Map<String, Long> k;
    private final Integer l;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.extension.cmt.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0904a {

        /* renamed from: a  reason: collision with root package name */
        public final String f23115a;
        public Integer b;
        public final Map<String, String> c;
        public final Map<String, String> d;
        public final Map<String, Float> e;
        public final Map<String, Long> f;

        public C0904a h(String str, String str2) {
            l.I(this.c, str, str2);
            return this;
        }

        public C0904a i(String str, boolean z) {
            String str2;
            Map<String, String> map = this.c;
            if (z) {
                str2 = "1";
            } else {
                str2 = "0";
            }
            l.I(map, str, str2);
            return this;
        }

        public C0904a j(String str, String str2) {
            l.I(this.d, str, str2);
            return this;
        }

        public C0904a k(String str, float f) {
            l.I(this.e, str, Float.valueOf(f));
            return this;
        }

        public C0904a l(String str, long j) {
            l.I(this.f, str, Long.valueOf(j));
            return this;
        }

        public void o() {
            new a(this).b();
        }

        public void p(int i, String str) {
            new a(this).c(i, str);
        }

        public void q(String str) {
            PLog.logI(str, "tagsMap = " + this.c + ", strDataMap = " + this.d + ", floatDataMap = " + this.e + ", longDataMap = " + this.f, "0");
            new a(this).b();
        }

        public C0904a(String str, String str2) {
            this.f23115a = str;
            HashMap hashMap = new HashMap();
            this.c = hashMap;
            l.I(hashMap, "type", str);
            l.I(hashMap, "subtype", str2);
            this.d = new HashMap();
            this.e = new HashMap();
            this.f = new HashMap();
        }

        public C0904a g(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        public C0904a m(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                l.I(this.c, str, str2);
            }
            return this;
        }

        public C0904a n(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                l.I(this.d, str, str2);
            }
            return this;
        }
    }

    public void c(int i, String str) {
        if ((q.c(e + str) % 100) + 1 <= i) {
            b();
        }
    }

    public static C0904a a(String str, String str2) {
        return new C0904a(str, str2);
    }

    private Map<String, Integer> m() {
        if (f == null) {
            synchronized (a.class) {
                if (f == null) {
                    String configuration = Configuration.getInstance().getConfiguration("timeline.group_id_map", com.pushsdk.a.d);
                    PLog.logI("CMTReportUtils", "getGroupIdMap: groupIdMapString = " + configuration, "0");
                    if (!TextUtils.isEmpty(configuration)) {
                        f = (Map) JSONFormatUtils.c(configuration, new TypeToken<Map<String, Integer>>() { // from class: com.xunmeng.pinduoduo.timeline.extension.cmt.CMTReportUtils$1
                        });
                    }
                    if (f == null || f.isEmpty()) {
                        ReportGroupInfo[] values = ReportGroupInfo.values();
                        f = new ConcurrentHashMapImpl(values.length);
                        for (ReportGroupInfo reportGroupInfo : values) {
                            l.I(f, reportGroupInfo.getBizType(), Integer.valueOf(reportGroupInfo.getGroupId()));
                        }
                    }
                    PLog.logI("CMTReportUtils", "getGroupIdMap: " + f, "0");
                }
            }
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Integer d(Map map) {
        return (Integer) l.h(map, this.g);
    }

    private a(C0904a c0904a) {
        this.g = c0904a.f23115a;
        this.h = c0904a.c;
        this.i = c0904a.d;
        this.j = c0904a.e;
        this.k = c0904a.f;
        this.l = c0904a.b;
    }

    public void b() {
        int b;
        Map<String, Integer> m = m();
        Integer num = this.l;
        if (num != null) {
            b = p.b(num);
        } else {
            b = p.b((Integer) f.c(m).h(new c(this) { // from class: com.xunmeng.pinduoduo.timeline.extension.cmt.b

                /* renamed from: a  reason: collision with root package name */
                private final a f23116a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f23116a.d((Map) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23116a = this;
                }
            }).j(Integer.valueOf(ReportGroupInfo.COMMON.getGroupId())));
        }
        if (NewAppConfig.debuggable() && l.h(m, this.g) == null) {
            throw new IllegalArgumentException("check groupId of type: = " + this.g + ", see detail in ReportGroupInfo.java");
        }
        ITracker.PMMReport().customReport(new c.a().q(b).l(this.h).n(this.i).o(this.k).p(this.j).v());
    }
}
