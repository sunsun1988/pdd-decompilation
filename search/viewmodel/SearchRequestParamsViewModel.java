package com.xunmeng.pinduoduo.search.viewmodel;

import android.arch.lifecycle.ViewModel;
import com.android.efix.d;
import com.android.efix.e;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchRequestParamsViewModel extends ViewModel {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20466a;
    private Map<String, Object> k;
    private String l;
    private String m;
    private String n;

    public Map<String, Object> b() {
        e c = d.c(new Object[0], this, f20466a, false, 11840);
        if (c.f1422a) {
            return (Map) c.b;
        }
        if (this.k == null) {
            this.k = new HashMap(4);
        }
        return this.k;
    }

    public void c() {
        Map<String, Object> map;
        if (!d.c(new Object[0], this, f20466a, false, 11841).f1422a && (map = this.k) != null) {
            map.clear();
        }
    }

    public void d(Map<String, String> map, boolean z) {
        if (d.c(new Object[]{map, new Byte(z ? (byte) 1 : (byte) 0)}, this, f20466a, false, 11842).f1422a || map == null) {
            return;
        }
        for (Map.Entry<String, Object> entry : b().entrySet()) {
            if (entry != null) {
                if (l.R("trans_params", entry.getKey()) && z) {
                    try {
                        l.I(map, entry.getKey(), r.d(entry.getValue().toString(), "UTF-8"));
                    } catch (UnsupportedEncodingException e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                } else {
                    l.I(map, entry.getKey(), entry.getValue().toString());
                }
            }
        }
    }

    public void f(String str) {
        this.l = str;
    }

    public void g(String str) {
        this.m = str;
    }

    public void j(String str) {
        this.n = str;
    }

    public String e() {
        return this.l;
    }

    public String h() {
        return this.m;
    }

    public String i() {
        return this.n;
    }
}
