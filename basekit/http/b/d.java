package com.xunmeng.pinduoduo.basekit.http.b;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.ab.api.e;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements c {
    public static boolean b;
    private static volatile d i;
    private static ConcurrentHashMap<String, Long> g = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, AtomicInteger> h = new ConcurrentHashMap<>();
    private static int j = 3;
    private static long k = 360000;

    public static d d() {
        if (i == null) {
            synchronized (d.class) {
                if (i == null) {
                    i = new d();
                }
            }
        }
        return i;
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.b.c
    public void a(List<InetAddress> list) {
        Logger.logD("IpSelector.BanIpStrategy", "enableBanStrategy:" + b, "0");
        if (b && list != null && l.u(list) > 0) {
            Iterator V = l.V(list);
            InetAddress inetAddress = null;
            long j2 = 0;
            while (V.hasNext()) {
                InetAddress inetAddress2 = (InetAddress) V.next();
                if (inetAddress2 != null) {
                    String hostAddress = inetAddress2.getHostAddress();
                    if (l(hostAddress)) {
                        long j3 = (Long) l.g(g, hostAddress);
                        if (j3 == null) {
                            j3 = 0L;
                        }
                        if (j2 <= p.c(j3)) {
                            j2 = p.c(j3);
                            inetAddress = inetAddress2;
                        }
                        V.remove();
                    }
                }
            }
            if (l.u(list) <= 0 && inetAddress != null) {
                list.add(inetAddress);
                Logger.logI("IpSelector.BanIpStrategy", "all ip has been ban,spareTireIp:" + inetAddress.getHostAddress(), "0");
            }
        }
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("failcount", 3);
                long optLong = jSONObject.optLong(Consts.DURATION, 360000L);
                if (optInt > 0) {
                    j = optInt;
                }
                if (k > 0) {
                    k = optLong;
                }
            } catch (Exception e) {
                Logger.logE("IpSelector.BanIpStrategy", l.s(e), "0");
            }
            Logger.logI("IpSelector.BanIpStrategy", "changeBanIpConfig:config:" + str, "0");
        }
    }

    public void e(String str) {
        if (b && !TextUtils.isEmpty(str)) {
            AtomicInteger atomicInteger = (AtomicInteger) l.g(h, str);
            if (atomicInteger == null) {
                atomicInteger = new AtomicInteger();
                l.J(h, str, atomicInteger);
            }
            if (atomicInteger.incrementAndGet() > j) {
                boolean z = !g.containsKey(str);
                l.J(g, str, Long.valueOf(System.currentTimeMillis()));
                if (z) {
                    Logger.logI("IpSelector.BanIpStrategy", "onConnectFailRecordFailIp:" + str + "\t currentBanIps:" + g.toString(), "0");
                }
            }
        }
    }

    public void f(String str) {
        if (b && !TextUtils.isEmpty(str)) {
            if (h.containsKey(str) || g.containsKey(str)) {
                h.remove(str);
                g.remove(str);
                Logger.logI("IpSelector.BanIpStrategy", "onConnectSuccessRemoveFailIp:" + str + "\t current BanIps:" + g.toString(), "0");
            }
        }
    }

    private d() {
        c(Configuration.getInstance().getConfiguration("Network.ban_ip_fail_count_and_duration", "{\n  \"failcount\": 3,\n  \"duration\": 360000\n}"));
        Configuration.getInstance().registerListener("Network.ban_ip_fail_count_and_duration", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.basekit.http.b.d.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (l.R("Network.ban_ip_fail_count_and_duration", str) && !TextUtils.isEmpty(str3)) {
                    d.this.c(str3);
                }
            }
        });
        b = AbTest.instance().isFlowControl("ab_ip_ban_enable_4730", false);
        AbTest.instance().addAbChangeListener(new e() { // from class: com.xunmeng.pinduoduo.basekit.http.b.d.2
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                d.b = AbTest.instance().isFlowControl("ab_ip_ban_enable_4730", false);
                Logger.logI("IpSelector.BanIpStrategy", "UpdateEnableBanIpStrategy:" + d.b, "0");
            }
        });
        Logger.logI("IpSelector.BanIpStrategy", "enableBanIpStrategy:" + b, "0");
    }

    private boolean l(String str) {
        if (!TextUtils.isEmpty(str) && g.containsKey(str)) {
            long j2 = (Long) l.g(g, str);
            if (j2 == null) {
                j2 = 0L;
            }
            if (p.c(j2) + k <= System.currentTimeMillis()) {
                return true;
            }
            g.remove(str);
            AtomicInteger atomicInteger = (AtomicInteger) l.g(h, str);
            if (atomicInteger == null) {
                atomicInteger = new AtomicInteger(j - 1);
            }
            atomicInteger.set(j - 1);
            l.J(h, str, atomicInteger);
            Logger.logI("IpSelector.BanIpStrategy", "checkIpIsBan:" + str + "\t currentBanIps:" + g.toString(), "0");
            return false;
        }
        return false;
    }
}
