package com.xunmeng.pinduoduo.power_monitor.data;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l {
    @SerializedName("level")

    /* renamed from: a  reason: collision with root package name */
    public final int f19545a;
    @SerializedName("mp")
    public final String b;
    @SerializedName("netType")
    public final String c;
    @SerializedName(Consts.DURATION)
    public final int d;
    @SerializedName("totalPower")
    public final double e;
    @SerializedName("hpThreshold")
    public final double f;
    @SerializedName("hpNotice")
    public final boolean g;
    @SerializedName("everFg")
    public final boolean h;
    @SerializedName("everScrOn")
    public final boolean i;
    @SerializedName("mpcLists")
    public final List<g>[] j;
    @SerializedName("mpmtTasks")
    public final List<o> k;
    @SerializedName("mecoPageMPCs")
    public List<g> l;

    private String n() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        int i = 0;
        int i2 = 0;
        while (true) {
            List<g>[] listArr = this.j;
            if (i < listArr.length) {
                if (listArr[i] != null && !listArr[i].isEmpty()) {
                    int i3 = i2 + 1;
                    if (i2 > 0) {
                        sb.append(',');
                        sb.append(' ');
                    }
                    sb.append(k.k(i));
                    sb.append(':');
                    sb.append(this.j[i]);
                    i2 = i3;
                }
                i++;
            } else {
                sb.append(']');
                return sb.toString();
            }
        }
    }

    public Map<String, String> m() {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "PowerLevel", String.valueOf(this.f19545a));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MP", this.b);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "NetType", this.c);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "Power", com.xunmeng.pinduoduo.power_monitor.utils.c.h(this.e));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "PowerThreshold", com.xunmeng.pinduoduo.power_monitor.utils.c.h(this.f));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "HpNotice", String.valueOf(this.g));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "EverFg", String.valueOf(this.h));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "EverScrOn", String.valueOf(this.i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "Duration", String.valueOf(this.d));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "Background", String.valueOf(!com.xunmeng.pinduoduo.power_monitor.utils.c.e()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ScreenOn", String.valueOf(ScreenUtil.isScreenOn()));
        return hashMap;
    }

    public String toString() {
        return "PowerStack{level=" + this.f19545a + ", everFg=" + this.h + ", everScrOn=" + this.i + ", mp=" + this.b + ", netType=" + this.c + ", duration=" + this.d + ", totalPower=" + com.xunmeng.pinduoduo.power_monitor.utils.c.h(this.e) + ", hpThreshold=" + com.xunmeng.pinduoduo.power_monitor.utils.c.h(this.f) + ", hpNotice=" + this.g + ", mpcLists=" + n() + ", mpmtTasks=" + this.k + '}';
    }

    public l(i iVar) {
        this.j = iVar.p.g();
        this.k = iVar.p.c;
        this.l = iVar.p.b;
        this.f19545a = iVar.g;
        this.b = k.k(iVar.h);
        this.c = com.xunmeng.pinduoduo.power_monitor.utils.c.i(iVar.f);
        this.d = iVar.d;
        this.e = iVar.f19542a;
        this.f = iVar.c;
        this.g = iVar.k;
        this.h = iVar.l;
        this.i = iVar.m;
    }
}
