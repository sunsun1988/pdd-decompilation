package com.xunmeng.pinduoduo.effect.e_component.g;

import com.xunmeng.pinduoduo.effect.e_component.utils.e;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f14407a = c.a(new e<Thread, Void>() { // from class: com.xunmeng.pinduoduo.effect.e_component.g.b.1
        @Override // com.xunmeng.pinduoduo.effect.e_component.utils.e
        /* renamed from: a */
        public Void apply(Thread thread) {
            thread.interrupt();
            return null;
        }
    });

    a b(Thread thread, long j);
}
