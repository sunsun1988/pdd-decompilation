package com.xunmeng.pinduoduo.apm.anr;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.protocol.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    private static final Set<String> m = new HashSet(Arrays.asList("android.", "dalvik.", "java.", "com.android.", "libcore.", "de.robv.android"));

    /* renamed from: a  reason: collision with root package name */
    public List<g> f6483a = new ArrayList();
    public String b;
    public String c;
    public long d;

    public boolean h() {
        return l.R("main", this.c);
    }

    public boolean j() {
        if (l.u(this.f6483a) > 0 && this.c != null) {
            return true;
        }
        return false;
    }

    public List<String> k() {
        if (this.f6483a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(this.f6483a);
        while (V.hasNext()) {
            arrayList.add(((g) V.next()).f6550a);
        }
        return arrayList;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("threadName=");
        sb.append(this.c);
        sb.append("\t");
        sb.append("stackKey=");
        sb.append(this.b);
        sb.append("\t");
        sb.append("threadId=");
        sb.append(this.d);
        sb.append("\n");
        Iterator V = l.V(this.f6483a);
        while (V.hasNext()) {
            sb.append(((g) V.next()).toString());
            sb.append("\n");
        }
        return sb.toString();
    }

    public String l(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        String[] k = l.k(l.l(str), "\n");
        int length = k.length;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (!TextUtils.isEmpty(k[i2])) {
                g gVar = new g();
                gVar.e = i;
                i++;
                gVar.f6550a = k[i2];
                arrayList.add(gVar);
            }
        }
        if (l.u(arrayList) <= 0) {
            return com.pushsdk.a.d;
        }
        String eVar = toString();
        this.f6483a = arrayList;
        this.b = ((g) l.y(arrayList, 0)).f6550a;
        return eVar;
    }

    public String e() {
        return this.c;
    }

    public String f() {
        return this.b;
    }

    public List<g> g() {
        return this.f6483a;
    }

    public long i() {
        return this.d;
    }
}
