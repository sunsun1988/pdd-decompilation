package com.xunmeng.pinduoduo.chat.biz.emotion.c;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static List<Integer> j = Arrays.asList(2, 1, 0, 6);
    private static List<Integer> k = Arrays.asList(1, 6);
    private static List<Integer> l = Arrays.asList(1, 6, 0, 2, 3);

    public static boolean a(final String str) {
        return p.g((Boolean) m.a.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a()).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.c.d

            /* renamed from: a  reason: collision with root package name */
            private final String f9129a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Integer valueOf;
                valueOf = Integer.valueOf(((com.xunmeng.pinduoduo.chat.unifylayer.config.b) obj).g(this.f9129a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9129a = str;
            }
        }).g(e.f9130a).c(false));
    }

    public static boolean b(final String str) {
        return p.g((Boolean) m.a.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a()).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.c.f

            /* renamed from: a  reason: collision with root package name */
            private final String f9131a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Integer valueOf;
                valueOf = Integer.valueOf(((com.xunmeng.pinduoduo.chat.unifylayer.config.b) obj).g(this.f9131a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9131a = str;
            }
        }).g(g.f9132a).c(false));
    }

    public static boolean c(final String str) {
        return p.g((Boolean) m.a.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a()).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.c.h

            /* renamed from: a  reason: collision with root package name */
            private final String f9133a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Integer valueOf;
                valueOf = Integer.valueOf(((com.xunmeng.pinduoduo.chat.unifylayer.config.b) obj).g(this.f9133a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9133a = str;
            }
        }).g(i.f9134a).c(false));
    }
}
