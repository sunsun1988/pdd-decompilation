package com.xunmeng.pinduoduo.arch.vita.model;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;
import com.xunmeng.pinduoduo.arch.vita.utils.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public IFetcherListener f8575a;
    public boolean b;
    public int c;
    public long d;
    public boolean q;
    private final List<String> u;
    private final String v;
    public long e = 0;
    public long f = 0;
    public long g = 0;
    public long h = 0;
    public long i = 0;
    public long j = 0;
    public long k = 0;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;
    public String o = com.pushsdk.a.d;
    public boolean p = false;
    private final Map<String, Boolean> w = new HashMap();

    private void x(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (TextUtils.isEmpty(str)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072BE", "0");
                } else {
                    l.I(this.w, str, Boolean.valueOf(z.p(str)));
                }
            }
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072BD\u0005\u0007%s", "0", list);
    }

    public boolean r(String str) {
        Boolean bool = (Boolean) l.h(this.w, str);
        if (bool != null && p.g(bool)) {
            return true;
        }
        return false;
    }

    public d(IFetcherListener iFetcherListener, Boolean bool, long j, int i, List<String> list, boolean z, String str) {
        this.f8575a = iFetcherListener;
        this.b = p.g(bool);
        this.d = j;
        this.c = i;
        this.q = z;
        this.u = list;
        this.v = str;
        x(list);
    }

    public List<String> s() {
        return this.u;
    }

    public String t() {
        return this.v;
    }
}
