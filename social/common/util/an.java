package com.xunmeng.pinduoduo.social.common.util;

import android.os.SystemClock;
import android.support.v4.util.Pair;
import com.xunmeng.pinduoduo.social.common.r.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class an {
    private final HashMap<String, a> d = new HashMap<>();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public long f22120a;
        public long b;
        public long c;
        public boolean d;

        public void e() {
            this.f22120a = SystemClock.elapsedRealtime();
        }

        public void f(boolean z) {
            this.b = SystemClock.elapsedRealtime();
            this.d = z;
        }

        private a() {
        }
    }

    private boolean e(a aVar) {
        if (aVar != null && aVar.f22120a > 0 && aVar.b >= aVar.f22120a) {
            return true;
        }
        return false;
    }

    public a a(String str) {
        a aVar = (a) com.xunmeng.pinduoduo.aop_defensor.l.L(this.d, str);
        if (aVar == null) {
            a aVar2 = new a();
            com.xunmeng.pinduoduo.aop_defensor.l.K(this.d, str, aVar2);
            return aVar2;
        }
        return aVar;
    }

    public List<Pair<String, a>> b() {
        final ArrayList arrayList = new ArrayList();
        a.b.h(this.d.entrySet()).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, arrayList) { // from class: com.xunmeng.pinduoduo.social.common.util.ao
            private final an b;
            private final List c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.c(this.c, (Map.Entry) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = arrayList;
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(List list, Map.Entry entry) {
        a aVar = (a) entry.getValue();
        if (e(aVar)) {
            aVar.c = aVar.b - aVar.f22120a;
            list.add(new Pair((String) entry.getKey(), aVar));
        }
    }
}
