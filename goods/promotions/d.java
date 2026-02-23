package com.xunmeng.pinduoduo.goods.promotions;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.goods.util.af;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public long f16124a;
    private long h;
    private String i;
    private int j = -1;

    public String b() {
        return c(false, false);
    }

    public int d() {
        int i = -1;
        if (this.j == -1) {
            if (!TextUtils.isEmpty(this.i)) {
                i = this.i.indexOf("#time#");
            }
            this.j = i;
        }
        return this.j;
    }

    public boolean e() {
        if (this.h == 0) {
            f();
        }
        if (DateUtil.getMills(this.h) < DateUtil.getMills(this.f16124a)) {
            return true;
        }
        return false;
    }

    public d(String str, String str2) {
        this.i = str;
        this.f16124a = com.xunmeng.pinduoduo.basekit.commonutil.b.b(str2);
    }

    public String c(boolean z, boolean z2) {
        if (e() && !TextUtils.isEmpty(this.i)) {
            return this.i.replaceAll("#time#", af.a(DateUtil.getMills(this.f16124a), this.h, z, z2));
        }
        return null;
    }

    public void f() {
        this.h = p.c(TimeStamp.getRealLocalTime());
    }

    public long g() {
        return 200L;
    }
}
