package com.xunmeng.pinduoduo.faceantispoofing.almighty;

import android.content.Context;
import com.xunmeng.almighty.bean.AlmightyAiCode;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.almighty.bean.f;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class e {
    public abstract void a(Context context, int i, String str, f<AlmightyAiCode> fVar);

    public abstract void b(a aVar, AlmightyCallback<com.xunmeng.almighty.bean.b> almightyCallback);

    public abstract void c();

    public abstract void d(int i, AlmightyCallback<com.xunmeng.almighty.bean.b> almightyCallback);

    public abstract void e(String str, String str2);

    public abstract void f(com.xunmeng.almighty.bean.e eVar, int i, AlmightyCallback<com.xunmeng.pinduoduo.faceantispoofing.almighty.a.a> almightyCallback);

    public abstract void g(String str, AlmightyCallback<com.xunmeng.almighty.bean.a<com.xunmeng.almighty.service.ai.a.a>> almightyCallback);

    public abstract void h();

    public static synchronized e k() {
        b bVar;
        synchronized (e.class) {
            bVar = new b();
        }
        return bVar;
    }
}
