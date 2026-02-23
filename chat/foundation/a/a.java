package com.xunmeng.pinduoduo.chat.foundation.a;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f11019a;
    private Set<t<T>> f = new CopyOnWriteArraySet();

    public void b(t<T> tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, f11019a, false, 21544).f1422a) {
            return;
        }
        this.f.add(tVar);
    }

    public void c(t<T> tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, f11019a, false, 21545).f1422a) {
            return;
        }
        this.f.remove(tVar);
    }

    public void d(com.xunmeng.pinduoduo.chat.api.foundation.c<t<T>> cVar) {
        if (com.android.efix.d.c(new Object[]{cVar}, this, f11019a, false, 21547).f1422a) {
            return;
        }
        for (t<T> tVar : this.f) {
            if (tVar != null) {
                cVar.accept(tVar);
            }
        }
    }

    public void e() {
        if (com.android.efix.d.c(new Object[0], this, f11019a, false, 21549).f1422a) {
            return;
        }
        this.f.clear();
    }
}
