package com.xunmeng.pinduoduo.r.b;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.arch.vita.ac;
import com.xunmeng.pinduoduo.arch.vita.k;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends b {

    /* renamed from: a  reason: collision with root package name */
    public static final a f19686a = new a();

    public String b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        while (str2.startsWith("/")) {
            str2 = str2.replaceFirst("/", com.pushsdk.a.d);
        }
        ac.a a2 = k.a().w().a("web.pinduoduo");
        com.xunmeng.pinduoduo.arch.vita.model.c b = a2.b("https://" + str2);
        if (b == null) {
            return null;
        }
        return b.a();
    }
}
