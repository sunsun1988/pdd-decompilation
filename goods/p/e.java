package com.xunmeng.pinduoduo.goods.p;

import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.p.i;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public long f16117a;
    public long b;
    public long c;
    public int d;
    public String e;
    public long f;
    public int g;
    public String h;
    public int i;
    public long j;
    public int k;
    public long l;
    public Object m;
    private a p;

    public void n(Object obj, h[] hVarArr, h[] hVarArr2) {
        if (this.f16117a == 0 && this.b == 0) {
            this.f16117a = SystemClock.elapsedRealtime();
            this.m = obj;
            a aVar = new a();
            this.p = aVar;
            aVar.a(this, hVarArr, hVarArr2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o(c cVar) {
        long j;
        List linkedList;
        String str;
        if (this.b == 0 && this.f16117a != 0) {
            this.b = SystemClock.elapsedRealtime();
            a aVar = this.p;
            if (aVar != null) {
                aVar.b();
            }
            String str2 = null;
            this.p = null;
            Object obj = this.m;
            if (obj != null) {
                i.a a2 = i.a(obj);
                linkedList = a2.f16119a;
                j = a2.b;
            } else {
                j = 0;
                linkedList = new LinkedList();
            }
            int i = 0;
            Object obj2 = this.m;
            if (obj2 != null) {
                i = l.q(obj2);
                this.m = null;
            }
            long j2 = this.b - this.f16117a;
            if (this.c != 0) {
                str2 = this.e;
                str = "SUCCESS";
            } else if (this.f != 0) {
                str2 = this.h;
                str = "FAIL";
            } else {
                str = "NOT_COMPLETE";
            }
            String str3 = str;
            Logger.logI("GoodsDetail.PageLoadDetectorManager", "[" + i + "] page stopped: " + j2, "0");
            long j3 = this.c;
            long j4 = this.f;
            int i2 = this.i;
            long j5 = this.j / 1000000;
            int i3 = this.k;
            long j6 = this.l / 1000000;
            if (str2 == null) {
                str2 = com.pushsdk.a.d;
            }
            cVar.a(new d(str3, j3, j4, j2, i2, j5, i3, j6, str2, linkedList, j));
        }
    }
}
