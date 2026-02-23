package com.xunmeng.pinduoduo.timeline.new_moments.d;

import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class ag extends b {
    public MomentModuleData K;

    public void L(MomentModuleData momentModuleData) {
        this.K = momentModuleData;
        A();
        if (momentModuleData != null) {
            z(momentModuleData);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean M() {
        MomentModuleData momentModuleData = this.K;
        if (momentModuleData != null && !momentModuleData.isInvalid()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(com.xunmeng.pinduoduo.social.new_moments.a.ab abVar) {
        abVar.x(this.K, this);
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    protected void m() {
        a.b.h(f()).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.d.ah
            private final ag b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.N((com.xunmeng.pinduoduo.social.new_moments.a.ab) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public void B(MomentModuleData momentModuleData) {
    }

    protected void z(MomentModuleData momentModuleData) {
    }

    protected void A() {
    }

    public boolean r() {
        return false;
    }
}
