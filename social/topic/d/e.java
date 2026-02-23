package com.xunmeng.pinduoduo.social.topic.d;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {
    private final Map<String, List<String>> e;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        protected static e f22568a = new e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(List list, String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.e, str, list);
    }

    private e() {
        this.e = new HashMap();
    }

    public List<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        List<String> list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.e, str);
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public void b(String str, final List<String> list) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(str).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, list) { // from class: com.xunmeng.pinduoduo.social.topic.d.f
            private final e b;
            private final List c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.d(this.c, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = list;
            }
        });
    }

    public static e c() {
        return a.f22568a;
    }
}
