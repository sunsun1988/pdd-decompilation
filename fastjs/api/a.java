package com.xunmeng.pinduoduo.fastjs.api;

import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.r;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    Uri f14896a;

    public static a b(String str) {
        return new a(str);
    }

    public static a c(Uri uri) {
        return new a(uri);
    }

    public String f() {
        return this.f14896a.getScheme();
    }

    public String g() {
        return new Uri.Builder().encodedPath(this.f14896a.getEncodedPath()).encodedQuery(this.f14896a.getEncodedQuery()).fragment(this.f14896a.getFragment()).build().toString();
    }

    public String toString() {
        return this.f14896a.toString();
    }

    private a(Uri uri) {
        this.f14896a = uri;
    }

    private a(String str) {
        this(r.a(str));
    }

    public boolean e() {
        return TextUtils.equals("amcomponent", f());
    }

    public Uri d() {
        return this.f14896a;
    }
}
