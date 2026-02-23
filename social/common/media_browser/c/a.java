package com.xunmeng.pinduoduo.social.common.media_browser.c;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public String f21911a;
    public String b;
    public long c;
    public int d;

    public static a e() {
        return new a();
    }

    public a j() {
        if (!TextUtils.isEmpty(this.f21911a)) {
            return this;
        }
        if (!NewAppConfig.debuggable()) {
            return null;
        }
        throw new IllegalArgumentException("BaseMomentTrackFiled invalid");
    }

    public a f(String str) {
        this.f21911a = str;
        return this;
    }

    public a g(String str) {
        this.b = str;
        return this;
    }

    public a h(long j) {
        this.c = j;
        return this;
    }

    public a i(int i) {
        this.d = i;
        return this;
    }
}
