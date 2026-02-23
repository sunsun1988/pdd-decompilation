package com.xunmeng.pinduoduo.app_pay.core.b.a.a.a;

import android.app.Activity;
import com.xunmeng.pinduoduo.app_pay.core.b.a.b;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.pinduoduo.app_pay.core.b.a.b {
    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.b
    public boolean a(Activity activity, String str, b.InterfaceC0409b interfaceC0409b) {
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.auth_pay.alipay.b.a(activity, str);
        if (interfaceC0409b != null) {
            interfaceC0409b.a(b.a.g().l(hashMap));
            return false;
        }
        return false;
    }

    public b(int i) {
        super(i);
    }
}
