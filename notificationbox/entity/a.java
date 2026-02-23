package com.xunmeng.pinduoduo.notificationbox.entity;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public String f18466a;
    public String b;

    public String c() {
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        return this.f18466a;
    }

    public a(String str, String str2) {
        this.f18466a = str;
        this.b = str2;
    }

    public a() {
    }
}
