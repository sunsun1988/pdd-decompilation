package com.xunmeng.pinduoduo.apm.nleak.protocol;

import android.app.Application;
import android.os.Build;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.utils.k;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    @SerializedName("androidId")
    private String A;
    @SerializedName("cpuArch")
    private String B;
    @SerializedName("rootFlag")
    private boolean C;
    @SerializedName("ip")
    private String D;
    @SerializedName("ua")
    private String E;
    @SerializedName("processName")
    private String F;
    @SerializedName("userId")
    private String G;
    @SerializedName("bizSide")
    private String H;
    @SerializedName("category")

    /* renamed from: a  reason: collision with root package name */
    public int f6700a;
    @SerializedName("eventType")
    public String b;
    @SerializedName("type")
    public String c;
    @SerializedName("appVersion")
    public String d;
    @SerializedName("appId")
    public Long e;
    @SerializedName("isForeground")
    public boolean f;
    @SerializedName("liveTime")
    public long g;
    @SerializedName("internalNo")
    public long h;
    @SerializedName("eventTime")
    public long i;
    @SerializedName("reportTime")
    public long j;
    @SerializedName("id")
    private String k;
    @SerializedName("bundleId")
    private String l;
    @SerializedName("channel")
    private String m;
    @SerializedName(GroupMemberFTSPO.UID)
    private String n;
    @SerializedName("buildNo")
    private String o;
    @SerializedName("subType")
    private String p;
    @SerializedName("deviceId")
    private String q;
    @SerializedName("osVer")
    private String r;
    @SerializedName("rom")
    private String s;
    @SerializedName("platform")
    private String t;
    @SerializedName("brand")
    private String u;
    @SerializedName("manufacture")
    private String v;
    @SerializedName("model")
    private String w;
    @SerializedName("freeMemory")
    private long x;
    @SerializedName("memorySize")
    private long y;
    @SerializedName("freeStorageSize")
    private long z;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        private d j = new d();

        public static a a() {
            return new a();
        }

        public a b(int i) {
            this.j.f6700a = i;
            return this;
        }

        public a c(String str) {
            this.j.b = str;
            return this;
        }

        public a d(String str) {
            this.j.c = str;
            return this;
        }

        public a e(long j) {
            this.j.j = j;
            return this;
        }

        public a f(long j) {
            this.j.i = j;
            return this;
        }

        public a g(String str) {
            this.j.d = str;
            return this;
        }

        public a h(long j) {
            this.j.e = Long.valueOf(j);
            return this;
        }

        private a() {
        }

        public d i() {
            return this.j;
        }
    }

    private d() {
        com.xunmeng.pinduoduo.apm.common.b.g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        String b = o.b();
        this.k = UUID.randomUUID().toString().replace("-", com.pushsdk.a.d);
        this.l = l.F(n);
        this.m = o.e();
        this.n = o.k();
        this.d = b;
        this.o = com.xunmeng.pinduoduo.apm.common.c.h().o().c();
        this.e = 0L;
        this.p = o.f();
        this.h = com.xunmeng.pinduoduo.apm.common.c.b.a(com.xunmeng.pinduoduo.apm.common.protocol.a.a().e());
        this.q = com.xunmeng.pinduoduo.apm.common.protocol.a.a().h();
        this.r = Build.VERSION.RELEASE;
        this.s = Build.DISPLAY;
        this.t = "ANDROID";
        this.u = com.xunmeng.pinduoduo.apm.common.utils.b.p();
        this.v = Build.MANUFACTURER;
        this.w = o.n();
        this.x = com.xunmeng.pinduoduo.apm.common.utils.c.e(n);
        this.y = com.xunmeng.pinduoduo.apm.common.utils.c.f(n);
        this.z = com.xunmeng.pinduoduo.apm.common.utils.c.d();
        this.A = com.xunmeng.pinduoduo.apm.common.protocol.a.a().d();
        this.B = Build.CPU_ABI;
        this.C = com.xunmeng.pinduoduo.apm.common.protocol.a.a().i();
        this.D = k.a(false);
        this.E = o.m();
        this.F = com.xunmeng.pinduoduo.apm.common.utils.b.c(n);
        this.f = com.xunmeng.pinduoduo.apm.common.utils.b.h(n);
        this.G = com.pushsdk.a.d;
        this.H = com.pushsdk.a.d;
    }
}
