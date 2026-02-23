package com.xunmeng.pinduoduo.sku.f;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public long f20919a;
    private long f;
    private String g;

    private String h(long j, long j2) {
        long j3 = j - j2;
        if (j3 <= 0) {
            return com.pushsdk.a.d;
        }
        if (j3 <= 86400000) {
            int[] differenceInt = DateUtil.getDifferenceInt(j2, j);
            return h.i(Locale.US, "%02d:%02d:%02d", Integer.valueOf(l.b(differenceInt, 0)), Integer.valueOf(l.b(differenceInt, 1)), Integer.valueOf(l.b(differenceInt, 2)));
        }
        int i = (int) (j3 / 86400000);
        return h.h("%1$s天%2$s小时", String.valueOf(i), String.valueOf((int) (((j3 - ((BotDateUtil.DAY * i) * 1000)) / 3600) / 1000)));
    }

    public boolean c() {
        if (this.f == 0) {
            d();
        }
        if (DateUtil.getMills(this.f) < DateUtil.getMills(this.f20919a)) {
            return true;
        }
        return false;
    }

    public a(String str, String str2) {
        this.g = str;
        this.f20919a = b.b(str2);
    }

    public String b() {
        if (c() && !TextUtils.isEmpty(this.g)) {
            return this.g.replaceAll("#time#", h(DateUtil.getMills(this.f20919a), this.f));
        }
        return null;
    }

    public void d() {
        this.f = p.c(TimeStamp.getRealLocalTime());
    }

    public long e() {
        return 1000L;
    }
}
