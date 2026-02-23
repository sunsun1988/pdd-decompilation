package com.xunmeng.pinduoduo.traffic.monitor;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.connectivity.a.f;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.traffic.monitor.constant.EventType;
import com.xunmeng.pinduoduo.traffic.monitor.entity.Event;
import com.xunmeng.pinduoduo.traffic.monitor.entity.TrafficInfo;
import com.xunmeng.pinduoduo.traffic.monitor.entity.TrafficMonitorConfig;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements MessageReceiver, com.xunmeng.pinduoduo.traffic.monitor.a.a {
    private static volatile a l;
    public e c;
    private Context o;
    private c p;
    private d q;

    /* renamed from: a  reason: collision with root package name */
    public boolean f25084a = false;
    private AtomicBoolean k = new AtomicBoolean(false);
    public long b = 15000;
    private long m = 8;
    private long n = 0;
    private AtomicInteger r = new AtomicInteger(0);

    private boolean u(TrafficInfo trafficInfo) {
        if (trafficInfo == null) {
            return true;
        }
        long trafficRxConsumeBytes = trafficInfo.getTrafficRxConsumeBytes() + trafficInfo.getTrafficTxConsumeBytes();
        if (!trafficInfo.isForeGround() && trafficRxConsumeBytes <= this.n) {
            if (this.r.addAndGet(1) > this.m) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075sV\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(this.r.get()), Long.valueOf(this.m));
                h();
                return true;
            }
        } else {
            this.r.set(0);
        }
        return false;
    }

    public static a d(Context context) {
        if (l == null) {
            synchronized (a.class) {
                if (l == null) {
                    l = new a(context);
                }
            }
        }
        return l;
    }

    private boolean s() {
        try {
            boolean isFlowControl = AbTest.instance().isFlowControl("ab_enable_start_traffic_monitor_5460", false);
            this.f25084a = AbTest.instance().isFlowControl("ab_start_business_traffic_monitor_5410", false);
            if (com.xunmeng.pinduoduo.bridge.a.e() || com.aimi.android.common.build.a.f883a) {
                this.f25084a = true;
                isFlowControl = true;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075rB\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(isFlowControl), Boolean.valueOf(this.f25084a));
            return isFlowControl;
        } catch (Exception e) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075rZ\u0005\u0007%s", "0", l.s(e));
            return false;
        }
    }

    public void g(String str, String str2) {
        TrafficMonitorConfig trafficMonitorConfig = (TrafficMonitorConfig) JSONFormatUtils.fromJson(str, TrafficMonitorConfig.class);
        if (trafficMonitorConfig != null) {
            this.b = trafficMonitorConfig.getStatsIntervalTime();
            this.m = trafficMonitorConfig.getBackgroundTaskCount();
            this.n = trafficMonitorConfig.getBackgroundTrafficThreshold();
        } else {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00075sh\u0005\u0007%s", "0", str);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075sB\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", str2, str, Long.valueOf(this.b), Long.valueOf(this.m), Long.valueOf(this.n));
    }

    public void h() {
        if (this.k.compareAndSet(true, false)) {
            e eVar = this.c;
            if (eVar != null) {
                eVar.h();
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075sC", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075sD", "0");
    }

    public void i(Event event) {
        if (this.k.get()) {
            this.c.e(event);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075sD", "0");
        }
    }

    private a(Context context) {
        if (context != null) {
            this.o = context.getApplicationContext();
        }
    }

    private void t() {
        AbTest.instance().addAbChangeListener(new com.xunmeng.core.ab.api.e() { // from class: com.xunmeng.pinduoduo.traffic.monitor.a.1
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                boolean isFlowControl = AbTest.instance().isFlowControl("ab_enable_start_traffic_monitor_5460", false);
                a.this.f25084a = AbTest.instance().isFlowControl("ab_start_business_traffic_monitor_5410", false);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075qS\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(isFlowControl), Boolean.valueOf(a.this.f25084a));
                if (isFlowControl) {
                    a.this.e();
                } else {
                    a.this.h();
                }
            }
        });
    }

    public void e() {
        if (!s()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qT", "0");
        } else if (this.o == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075qU", "0");
        } else if (this.k.compareAndSet(false, true)) {
            f();
            this.r.set(0);
            this.q = new d(this.o);
            this.p = new c();
            this.c = new e(this, this.b, AppUtils.a(NewBaseApplication.getContext()));
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ri", "0");
            this.c.f();
            MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.NETWORK_STATUS_CHANGE, BotMessageConstants.APP_GO_TO_BACK, BotMessageConstants.APP_GO_TO_FRONT));
            t();
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075rj", "0");
        }
    }

    public void f() {
        g(Configuration.getInstance().getConfiguration("net_traffic_monitor.traffic_monitor_config", "{\n\"background_task_count\": 8,\n\"background_traffic_threshold\": 0,\n\"stats_interval_time\": 15000\n}"), "initMonitorConfig");
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            this.b = com.xunmeng.pinduoduo.bridge.a.B("traffic_monitor.tra_report_time", 15000);
        }
        Configuration.getInstance().registerListener("net_traffic_monitor.traffic_monitor_config", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.traffic.monitor.a.2
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (!StringUtil.isEmpty(str3) && l.R("net_traffic_monitor.traffic_monitor_config", str)) {
                    a.this.g(str3, "onConfigChanged");
                    if (a.this.c != null) {
                        a.this.c.i(Long.valueOf(a.this.b));
                    }
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.a.a
    public void j(TrafficInfo trafficInfo) {
        PLog.logI("TrafficMonitor", trafficInfo.toString(), "0");
        if (u(trafficInfo)) {
            return;
        }
        this.q.a(trafficInfo);
        this.p.b(trafficInfo);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(final Message0 message0) {
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BC).post("TrafficMonitor#onReceive", new Runnable() { // from class: com.xunmeng.pinduoduo.traffic.monitor.a.3
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004c -> B:23:0x0055). Please submit an issue!!! */
            @Override // java.lang.Runnable
            public void run() {
                String str = message0.name;
                if (TextUtils.equals(str, BotMessageConstants.APP_GO_TO_BACK) || TextUtils.equals(str, BotMessageConstants.APP_GO_TO_FRONT)) {
                    try {
                        if (TextUtils.equals(str, BotMessageConstants.APP_GO_TO_FRONT)) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qO", "0");
                            Event event = new Event(EventType.FOREGROUND, "foreground");
                            a.this.e();
                            a.this.i(event);
                        } else {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qP", "0");
                            a.this.i(new Event(EventType.BACKGROUND, "background"));
                        }
                    } catch (Exception e) {
                        PLog.logE("TrafficMonitor", l.s(e), "0");
                    }
                }
                if (TextUtils.equals(str, BotMessageConstants.NETWORK_STATUS_CHANGE)) {
                    if (message0.payload.optBoolean("available")) {
                        if (f.w() == 1) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075rn", "0");
                            a.this.i(new Event(EventType.NETWORK_WIFI, "wifi"));
                            return;
                        }
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ro", "0");
                        a.this.i(new Event(EventType.NETWORK_MOBILE, "mobile"));
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075rp", "0");
                    a.this.i(new Event(EventType.NETWORK_NONE, "no network"));
                }
            }
        });
    }
}
