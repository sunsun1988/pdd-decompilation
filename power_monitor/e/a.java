package com.xunmeng.pinduoduo.power_monitor.e;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import com.xunmeng.pinduoduo.power_stats_sdk.network.LLKConnection;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static final long C = com.xunmeng.pinduoduo.power_monitor.utils.c.a();
    private static final ReentrantLock R = new ReentrantLock();
    private static volatile a S;
    private final int D;
    private final int E;
    private final double F;
    private final int G;
    private boolean H;
    private boolean I;
    private boolean J;
    private int K;
    private long L;
    private long M;
    private int N;
    private int O;
    private long P = 0;
    private boolean Q;

    public static a a() {
        if (S == null) {
            ReentrantLock reentrantLock = R;
            reentrantLock.lock();
            if (S == null) {
                S = new a();
            }
            reentrantLock.unlock();
        }
        return S;
    }

    public void b(boolean z) {
        this.I = z;
        this.O++;
        if (z) {
            this.M = com.xunmeng.pinduoduo.power_monitor.utils.c.a();
        }
    }

    public void d(boolean z) {
        this.J = z;
        this.N++;
        if (z) {
            this.L = com.xunmeng.pinduoduo.power_monitor.utils.c.a();
        }
    }

    public void e(int i) {
        String str;
        if (i != this.K) {
            if (i == 1) {
                this.K = 1;
            } else {
                this.K = 0;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("update sys mode : ");
            if (m()) {
                str = "doze";
            } else {
                str = FloatingData.BIZ_TYPE_NORMAL;
            }
            sb.append(str);
            Logger.logI("AppState", sb.toString(), "0");
        }
    }

    public double f() {
        String str;
        if (!this.I) {
            str = "TotalPowerThresholdScreenOn";
        } else {
            str = "TotalPowerThresholdScreenOff";
        }
        return b.a().d(str, 5.0d);
    }

    public boolean m() {
        if (this.K == 1 && this.I && !this.H) {
            return true;
        }
        return false;
    }

    public boolean o() {
        if (this.N > 0) {
            return true;
        }
        return false;
    }

    private a() {
        int max = Math.max(b.a().b("ps_calc_window", 300), 120);
        this.D = max;
        int b = b.a().b("ps_calc_window_steps", 2);
        int i = 1;
        int max2 = Math.max(b, 1);
        this.G = b.a().b("max_counter_size", 5);
        int max3 = Math.max(max / b, 45);
        this.E = max3;
        this.L = com.xunmeng.pinduoduo.power_monitor.utils.c.a();
        this.H = com.xunmeng.pinduoduo.power_monitor.utils.c.d(NewBaseApplication.getContext());
        this.I = !ScreenUtil.isScreenOn();
        this.J = !com.xunmeng.pinduoduo.power_monitor.utils.c.e();
        this.K = (!this.I || this.H) ? 0 : 0;
        this.Q = LLKConnection.isConnected();
        double d = b.a().d("TotalPowerThresholdScreenOff", 5.0d);
        double d2 = max;
        Double.isNaN(d2);
        this.F = (d * d2) / 3600.0d;
        Logger.logI("AppState", "init screen " + this.I + ", charging " + this.H + ", bg " + this.J + ", window " + max + ", steps " + max2 + ", intv " + max3, "0");
    }

    public int A() {
        return b.a().b("TotalOppoNetWakeThreshold", 5);
    }

    public int B() {
        return b.a().b("TotalOppoNetWakeAvgThreshold", 180);
    }

    public long r() {
        return b.a().c("TotalNetWakeThreshold", 96000L);
    }

    public long v() {
        return com.xunmeng.pinduoduo.power_monitor.utils.c.a() - C;
    }

    public int w() {
        return b.a().b("TotalAlarmThreshold", 12);
    }

    public int x() {
        return b.a().b("TotalSensorThreshold", 37);
    }

    public int y() {
        return b.a().b("TotalNetSendThreshold", 12);
    }

    public int z() {
        return b.a().b("TotalWakelockThreshold", 37);
    }

    public void i(boolean z) {
        this.Q = z;
    }

    public void j(boolean z) {
        this.H = z;
    }

    public void q(long j) {
        this.P = j;
    }

    public int c() {
        return this.O;
    }

    public boolean g() {
        return this.I;
    }

    public boolean h() {
        return this.Q;
    }

    public boolean k() {
        return this.H;
    }

    public boolean l() {
        return this.J;
    }

    public double n() {
        return this.F;
    }

    public long p() {
        return this.P;
    }

    public long s() {
        return this.L;
    }

    public int t() {
        return this.D;
    }

    public int u() {
        return this.E;
    }
}
