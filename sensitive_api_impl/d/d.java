package com.xunmeng.pinduoduo.sensitive_api_impl.d;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.e.i;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    private final String d;
    private String e;
    private String f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void c() {
        String b = i.b(this.e, this.d);
        String str = this.f;
        this.f = b;
        if (!TextUtils.equals(b, str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074NI\u0005\u0007%s\u0005\u0007%s", "0", this.e, b);
        }
    }

    public d(String str, String str2) {
        this.e = str;
        this.d = str2;
        this.f = str2;
    }

    public void a() {
        c();
        AbTest.instance().staticRegisterExpKeyChangedListener(this.e, false, new com.xunmeng.core.ab.api.b(this) { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.d.e

            /* renamed from: a  reason: collision with root package name */
            private final d f20587a;

            @Override // com.xunmeng.core.ab.api.b
            public void c() {
                this.f20587a.c();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20587a = this;
            }
        });
    }

    public String b() {
        return this.f;
    }
}
