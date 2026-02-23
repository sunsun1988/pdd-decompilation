package com.xunmeng.pinduoduo.network_diagnose;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.network_diagnose.NetSocket;
import com.xunmeng.pinduoduo.network_diagnose.NetTraceRoute;
import com.xunmeng.pinduoduo.network_diagnose.f;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends NetAsyncTaskEx<String, String, String> implements NetSocket.a, NetTraceRoute.a, f.a {
    private static ThreadPool X;
    private String A;
    private String B;
    private String C;
    private boolean D;
    private boolean E;
    private boolean F;
    private Context G;
    private String H;
    private String I;
    private String J;
    private String K;
    private String L;
    private InetAddress[] M;
    private List<String> N;
    private final StringBuilder O;
    private NetSocket P;
    private f Q;
    private NetTraceRoute R;
    private boolean S;
    private d T;
    private boolean U;
    private boolean V;
    private TelephonyManager W;
    private String t;
    private String u;
    private String v;
    private String w;
    private String x;
    private String y;
    private String z;

    private void Y(String str) {
        StringBuilder sb = this.O;
        sb.append(str);
        sb.append("\n");
        j(str + "\n");
    }

    private void Z() {
        Y("\n诊断域名 " + this.y + "...");
        if (p.g(com.xunmeng.pinduoduo.network_diagnose.a.a.b(this.G))) {
            this.D = true;
            Y("当前是否联网:\t已联网");
        } else {
            this.D = false;
            Y("当前是否联网:\t未联网");
        }
        this.H = com.xunmeng.pinduoduo.network_diagnose.a.a.a(this.G);
        Y("当前联网类型:\t" + this.H);
        if (this.D) {
            if (l.R("WIFI", this.H)) {
                this.I = com.xunmeng.pinduoduo.network_diagnose.a.a.c();
                this.J = com.xunmeng.pinduoduo.network_diagnose.a.a.e(this.G);
            } else {
                this.I = com.xunmeng.pinduoduo.network_diagnose.a.a.d();
            }
            Y("本地IP:\t" + this.I);
        } else {
            Y("本地IP:\t127.0.0.1");
        }
        if (this.J != null) {
            Y("本地网关:\t" + this.J);
        }
        if (this.D) {
            this.K = com.xunmeng.basiccomponent.connectivity.a.f.z("dns1");
            this.L = com.xunmeng.basiccomponent.connectivity.a.f.z("dns2");
            Y("本地DNS:\t" + this.K + "," + this.L);
        } else {
            Y("本地DNS:\t0.0.0.0,0.0.0.0");
        }
        if (this.D) {
            Y("远端域名:\t" + this.y);
            this.E = aa(this.y);
        }
    }

    private boolean aa(String str) {
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder();
        Map<String, Object> f = com.xunmeng.pinduoduo.network_diagnose.a.a.f(str);
        String str4 = (String) l.h(f, "useTime");
        this.M = (InetAddress[]) l.h(f, "remoteInet");
        if (h.c(str4) > 5000) {
            str2 = " (" + (h.c(str4) / 1000) + "s)";
        } else {
            str2 = " (" + str4 + "ms)";
        }
        InetAddress[] inetAddressArr = this.M;
        if (inetAddressArr != null) {
            int length = inetAddressArr.length;
            for (int i = 0; i < length; i++) {
                this.N.add(this.M[i].getHostAddress());
                sb.append(this.M[i].getHostAddress());
                sb.append(",");
            }
            StringBuilder sb2 = new StringBuilder(sb.substring(0, sb.length() - 1));
            Y("DNS解析结果:\t" + ((Object) sb2) + str2);
        } else if (h.c(str4) > 10000) {
            Map<String, Object> f2 = com.xunmeng.pinduoduo.network_diagnose.a.a.f(str);
            String str5 = (String) l.h(f2, "useTime");
            this.M = (InetAddress[]) l.h(f2, "remoteInet");
            if (h.c(str5) > 5000) {
                str3 = " (" + (h.c(str5) / 1000) + "s)";
            } else {
                str3 = " (" + str5 + "ms)";
            }
            InetAddress[] inetAddressArr2 = this.M;
            if (inetAddressArr2 != null) {
                int length2 = inetAddressArr2.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.N.add(this.M[i2].getHostAddress());
                    sb.append(this.M[i2].getHostAddress());
                    sb.append(",");
                }
                StringBuilder sb3 = new StringBuilder(sb.substring(0, sb.length() - 1));
                Y("DNS解析结果:\t" + ((Object) sb3) + str3);
            } else {
                Y("DNS解析结果:\t解析失败" + str3);
                return false;
            }
        } else {
            Y("DNS解析结果:\t解析失败" + str2);
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.network_diagnose.NetSocket.a
    public void b(String str) {
        this.O.append(str);
        j(str);
    }

    @Override // com.xunmeng.pinduoduo.network_diagnose.NetSocket.a
    public void f(String str) {
        this.O.append(str);
        j(str);
    }

    @Override // com.xunmeng.pinduoduo.network_diagnose.NetTraceRoute.a
    public void g(String str) {
        if (str == null) {
            return;
        }
        NetTraceRoute netTraceRoute = this.R;
        if (netTraceRoute != null && netTraceRoute.isCTrace) {
            if (str.contains("ms") || str.contains("***")) {
                str = str + "\n";
            }
            this.O.append(str);
            j(str);
            return;
        }
        Y(str);
    }

    public String p() {
        if (TextUtils.isEmpty(this.y)) {
            return com.pushsdk.a.d;
        }
        this.S = true;
        this.O.setLength(0);
        Y("开始诊断...");
        Z();
        if (this.D) {
            Y("\n开始TCP连接测试...");
            NetSocket netSocket = NetSocket.getInstance();
            this.P = netSocket;
            netSocket._remoteInet = this.M;
            this.P._remoteIpList = this.N;
            this.P.initListener(this);
            this.P.isCConn = this.U;
            this.F = this.P.exec(this.y);
            Y("\n开始ping...");
            if (!this.D || !this.E || !this.F) {
                this.Q = new f(this, 4);
                Y("ping...127.0.0.1");
                this.Q.b("127.0.0.1", false);
                Y("ping本机IP..." + this.I);
                this.Q.b(this.I, false);
                if (l.R("WIFI", this.H)) {
                    Y("ping本地网关..." + this.J);
                    this.Q.b(this.J, false);
                }
                Y("ping本地DNS1..." + this.K);
                this.Q.b(this.K, false);
                Y("ping本地DNS2..." + this.L);
                this.Q.b(this.L, false);
            }
            if (this.Q == null) {
                this.Q = new f(this, 4);
            }
            Y("\n开始traceroute...");
            NetTraceRoute netTraceRoute = NetTraceRoute.getInstance();
            this.R = netTraceRoute;
            netTraceRoute.initListenter(this);
            this.R.isCTrace = this.V;
            this.R.startTraceRoute(this.y);
            return this.O.toString();
        }
        Y("\n\n当前主机未联网,请检查网络！");
        return this.O.toString();
    }

    public void q() {
        if (this.S) {
            NetSocket netSocket = this.P;
            if (netSocket != null) {
                netSocket.resetInstance();
                this.P = null;
            }
            if (this.Q != null) {
                this.Q = null;
            }
            NetTraceRoute netTraceRoute = this.R;
            if (netTraceRoute != null) {
                netTraceRoute.resetInstance();
                this.R = null;
            }
            g(true);
            this.S = false;
        }
    }

    public e() {
        this.O = new StringBuilder((int) TDnsSourceType.kDSourceProxy);
        this.U = false;
        this.V = true;
        this.W = null;
    }

    public e(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, d dVar) {
        this.O = new StringBuilder((int) TDnsSourceType.kDSourceProxy);
        this.U = false;
        this.V = true;
        this.W = null;
        this.G = context;
        this.t = str;
        this.u = str2;
        this.v = str3;
        this.w = str4;
        this.x = str5;
        this.y = str6;
        this.z = str7;
        this.A = str8;
        this.B = str9;
        this.C = str10;
        this.T = dVar;
        this.S = false;
        this.N = new ArrayList();
        this.W = (TelephonyManager) l.P(context, "phone");
        X = ThreadPool.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.network_diagnose.NetAsyncTaskEx
    /* renamed from: m */
    public String a(String... strArr) {
        if (f()) {
            return null;
        }
        try {
            return p();
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
            return com.pushsdk.a.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.network_diagnose.NetAsyncTaskEx
    /* renamed from: n */
    public void c(String str) {
        try {
            if (f()) {
                return;
            }
            super.c(str);
            Y("\n网络诊断结束\n");
            q();
            d dVar = this.T;
            if (dVar != null) {
                dVar.c(this.O.toString());
            }
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.network_diagnose.NetAsyncTaskEx
    /* renamed from: o */
    public void d(String... strArr) {
        if (f()) {
            return;
        }
        super.d(strArr);
        d dVar = this.T;
        if (dVar != null) {
            dVar.d(strArr[0]);
        }
    }

    public void r(boolean z) {
        this.V = z;
    }

    @Override // com.xunmeng.pinduoduo.network_diagnose.f.a
    public void s(String str) {
        Y(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.network_diagnose.NetAsyncTaskEx
    public void e() {
        q();
    }

    @Override // com.xunmeng.pinduoduo.network_diagnose.NetTraceRoute.a
    public void h() {
    }

    @Override // com.xunmeng.pinduoduo.network_diagnose.NetAsyncTaskEx
    protected ThreadPool i() {
        return X;
    }
}
