package com.xunmeng.pinduoduo.traffic.monitor.report;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.traffic.monitor.entity.TrafficInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class BaseTrafficAbnormal {

    /* renamed from: a  reason: collision with root package name */
    public long f25093a;
    public long b;
    public long c;
    public com.xunmeng.pinduoduo.mmkv.a d;
    public StampBean e;
    public Long f;
    public long g;
    public long h;
    public com.xunmeng.pinduoduo.traffic.monitor.b i;

    public abstract String j();

    public abstract String k();

    public abstract String l();

    public abstract String m();

    public abstract String n();

    public abstract int o();

    public void p() {
        StampBean stampBean = new StampBean();
        this.e = stampBean;
        stampBean.byteStampBean = new ArrayList();
        this.e.timeStampBean = new ArrayList();
        this.g = 0L;
        this.h = 0L;
    }

    public void q(TrafficInfo trafficInfo) {
        int s;
        this.g += (trafficInfo.getTrafficRxConsumeBytes() + trafficInfo.getTrafficTxConsumeBytes()) / 1024;
        this.h += trafficInfo.getCollectInterval();
        this.e.timeStampBean.add(Long.valueOf(this.h));
        this.e.byteStampBean.add(Long.valueOf(this.g));
        this.d.putString(j(), JSONFormatUtils.toJson(this.e));
        if (l.u(this.e.timeStampBean) >= this.c) {
            PLog.logI(k(), "\u0005\u00075rP", "0");
            StampBean stampBean = this.e;
            stampBean.timeStampBean = stampBean.timeStampBean.subList(l.u(this.e.timeStampBean) / 2, l.u(this.e.timeStampBean));
            StampBean stampBean2 = this.e;
            stampBean2.byteStampBean = stampBean2.byteStampBean.subList(l.u(this.e.byteStampBean) / 2, l.u(this.e.byteStampBean));
        }
        long j = this.h - this.f25093a;
        if (p.c((Long) l.y(this.e.timeStampBean, 0)) >= j) {
            s = 0;
        } else {
            s = s(this.e.timeStampBean, j, 0, l.u(this.e.timeStampBean) - 1);
        }
        PLog.logI(k(), "\u0005\u00075sj\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(l.u(this.e.timeStampBean)), Long.valueOf(j), Integer.valueOf(s));
        this.f = Long.valueOf(this.g - p.c((Long) l.y(this.e.byteStampBean, s)));
        r();
    }

    public void r() {
        boolean z;
        if (this.i == null) {
            return;
        }
        if (p.c(this.f) >= this.b) {
            z = true;
        } else {
            z = false;
        }
        PLog.logI(k(), "\u0005\u00075sk\u0005\u0007%d\u0005\u0007%d\u0005\u0007%b", "0", this.f, Long.valueOf(this.b), Boolean.valueOf(z));
        if (z) {
            this.i.a(this);
        }
    }

    public int s(List<Long> list, long j, int i, int i2) {
        int i3 = (i + i2) / 2;
        if (i3 == 0) {
            return i3;
        }
        if (i3 == l.u(list) - 1) {
            if (p.c((Long) l.y(list, i3)) <= j) {
                return i3;
            }
            return i3 - 1;
        } else if (p.c((Long) l.y(list, i3)) > j) {
            int i4 = i3 - 1;
            if (p.c((Long) l.y(list, i4)) < j) {
                return i4;
            }
            return s(list, j, i, i4);
        } else if (p.c((Long) l.y(list, i3)) < j) {
            int i5 = i3 + 1;
            if (p.c((Long) l.y(list, i5)) > j) {
                return i3;
            }
            return s(list, j, i5, i2);
        } else {
            return i3;
        }
    }

    public void t(long j, long j2, long j3) {
        this.f25093a = j;
        this.b = j2;
        this.c = j3;
    }

    public BaseTrafficAbnormal(long j, long j2, long j3, com.xunmeng.pinduoduo.traffic.monitor.b bVar) {
        this.f25093a = j;
        this.b = j2;
        this.c = j3;
        this.i = bVar;
        com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d("traffic_monitor_abnormal_report", false, "Network");
        this.d = d;
        String b = d.b(j());
        if (!TextUtils.isEmpty(b)) {
            StampBean stampBean = (StampBean) JSONFormatUtils.fromJson(b, StampBean.class);
            this.e = stampBean;
            if (stampBean != null && stampBean.byteStampBean != null && this.e.timeStampBean != null) {
                PLog.logI(k(), "\u0005\u00075rD\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(l.u(this.e.byteStampBean)), Integer.valueOf(l.u(this.e.timeStampBean)));
                this.g = p.c((Long) l.y(this.e.byteStampBean, l.u(this.e.byteStampBean) - 1));
                this.h = p.c((Long) l.y(this.e.timeStampBean, l.u(this.e.timeStampBean) - 1));
                return;
            }
            PLog.logE(k(), "\u0005\u00075rd\u0005\u0007%s", "0", b);
            p();
            return;
        }
        p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class StampBean implements Serializable {
        public List<Long> byteStampBean;
        public List<Long> timeStampBean;

        StampBean() {
        }
    }
}
