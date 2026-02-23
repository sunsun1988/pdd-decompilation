package com.xunmeng.pinduoduo.popup.d.b;

import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.util.ac;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private String j = "0";
    private String k;
    private String l;
    private String m;
    private String n;

    public String toString() {
        return "ClipboardData{timestamp='" + this.j + "', label='" + this.k + "', clipboardData='" + this.l + "'}";
    }

    public a() {
    }

    public a(String str) {
        this.l = str;
        if (!ac.d(str)) {
            this.n = MD5Utils.digest(str);
        }
    }

    public void b(String str) {
        this.j = str;
    }

    public void d(String str) {
        this.k = str;
    }

    public void f(String str) {
        this.m = str;
    }

    public void h(String str) {
        this.n = str;
    }

    public String a() {
        return this.j;
    }

    public String c() {
        return this.k;
    }

    public String e() {
        return this.l;
    }

    public String g() {
        return this.m;
    }

    public String i() {
        return this.n;
    }
}
