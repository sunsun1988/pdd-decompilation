package com.xunmeng.pinduoduo.wallet.common.ocr.model;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public String f25612a;
    public String b;
    public String c;
    public String d;

    public void e(String str) {
        this.b = str;
        this.c = com.pushsdk.a.d;
        this.d = com.pushsdk.a.d;
        this.f25612a = com.pushsdk.a.d;
    }

    public void f(String str, String str2) {
        this.f25612a = str;
        h(str2);
    }

    public boolean g() {
        return !TextUtils.isEmpty(this.b);
    }

    public void h(String str) {
        String replace;
        this.c = str;
        if (str == null) {
            replace = null;
        } else {
            replace = l.l(str).replace(" ", com.pushsdk.a.d);
        }
        this.d = replace;
    }
}
