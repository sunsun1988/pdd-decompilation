package com.xunmeng.pinduoduo.sku.cache;

import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20914a;
    public String b;
    private SkuLruCache g;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku.cache.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static final class C0855a {

        /* renamed from: a  reason: collision with root package name */
        static final a f20915a = new a();
    }

    public String d(String str) {
        e c = d.c(new Object[]{str}, this, f20914a, false, 12071);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        return this.g.get(str);
    }

    public void e(String str, String str2) {
        if (d.c(new Object[]{str, str2}, this, f20914a, false, 12075).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            this.g.remove(str);
        } else {
            this.g.put(str, str2);
        }
    }

    private a() {
        this.g = new SkuLruCache(100);
        this.b = com.pushsdk.a.d;
    }

    public void f(String str) {
        this.b = str;
    }

    public static a c() {
        return C0855a.f20915a;
    }
}
