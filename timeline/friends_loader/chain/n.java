package com.xunmeng.pinduoduo.timeline.friends_loader.chain;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class n implements com.xunmeng.pinduoduo.arch.foundation.a.c<Boolean, Object> {

    /* renamed from: a  reason: collision with root package name */
    protected h f23134a;

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    /* renamed from: b */
    public Object apply(Boolean bool) {
        boolean z = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bj\u0005\u0007%s", "0", String.valueOf(bool));
        if (this.f23134a.h != 0 && !TextUtils.isEmpty(this.f23134a.f)) {
            this.f23134a.d.e();
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f23134a.c).h(o.f23135a).h(p.f23136a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_loader.chain.q
                private final n b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.e((com.xunmeng.pinduoduo.amui.cache.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f23134a.c).h(r.f23137a).h(s.f23138a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_loader.chain.t
                    private final n b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.c((com.xunmeng.pinduoduo.amui.cache.a) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            }
            this.f23134a.d.f((bool == null || !com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) ? false : false);
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(com.xunmeng.pinduoduo.amui.cache.a aVar) {
        aVar.f(this.f23134a.p(), this.f23134a.f);
        com.xunmeng.pinduoduo.timeline.extension.utils.a.b(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(com.xunmeng.pinduoduo.amui.cache.a aVar) {
        aVar.f(this.f23134a.o(), this.f23134a.f);
    }

    public n(h hVar) {
        this.f23134a = hVar;
    }
}
