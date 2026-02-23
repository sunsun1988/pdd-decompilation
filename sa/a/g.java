package com.xunmeng.pinduoduo.sa.a;

import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g implements com.xunmeng.pinduoduo.sensitive_api.m.a {

    /* renamed from: a  reason: collision with root package name */
    public final com.xunmeng.pinduoduo.sensitive_api_impl.d.a<String> f20055a = new com.xunmeng.pinduoduo.sensitive_api_impl.d.a<>("sensitive_api.forbidden_phone_info_list_5610", String.class);

    @Override // com.xunmeng.pinduoduo.sensitive_api.m.a
    public boolean b(String str, String str2, String str3) {
        if (this.f20055a.b().contains(str3)) {
            return true;
        }
        return false;
    }

    public g() {
        ThreadPool.getInstance().ioTask(ThreadBiz.SA, "ReadPhoneStateInterceptor#init", new Runnable() { // from class: com.xunmeng.pinduoduo.sa.a.g.1
            @Override // java.lang.Runnable
            public void run() {
                g.this.f20055a.a(null);
            }
        });
    }
}
