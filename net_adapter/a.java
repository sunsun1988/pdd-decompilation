package com.xunmeng.pinduoduo.net_adapter;

import android.util.Pair;
import com.xunmeng.pinduoduo.aop_defensor.l;
import okhttp3.af;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class a {
    public abstract void c(e eVar);

    public abstract Pair<Boolean, String> d(String str);

    public boolean e(af afVar) {
        return (afVar == null || l.S("GET", afVar.l())) ? false : true;
    }
}
