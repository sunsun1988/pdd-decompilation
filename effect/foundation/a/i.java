package com.xunmeng.pinduoduo.effect.foundation.a;

import android.content.Context;
import com.xunmeng.effect_core_api.foundation.k;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.w;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i implements com.xunmeng.effect_core_api.foundation.k {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a implements d.a {

        /* renamed from: a  reason: collision with root package name */
        private String f14475a;
        private boolean b;
        private k.a c;
        private long d;

        public a(k.a aVar) {
            this(false, aVar);
        }

        public a(boolean z, k.a aVar) {
            this(null, z, aVar);
        }

        public a(String str, boolean z, k.a aVar) {
            this.d = -1L;
            this.f14475a = str;
            this.b = z;
            this.c = aVar;
            this.d = System.currentTimeMillis();
        }

        @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
        public void onFailed(String str, String str2) {
            System.currentTimeMillis();
            k.a aVar = this.c;
            if (aVar != null) {
                aVar.onFailed(str, str2);
            }
        }

        @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
        public void onLocalSoCheckEnd(boolean z, List<String> list) {
            System.currentTimeMillis();
            k.a aVar = this.c;
            if (aVar != null) {
                aVar.onLocalSoCheckEnd(z, list);
            }
        }

        @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
        public void onReady(String str) {
            System.currentTimeMillis();
            k.a aVar = this.c;
            if (aVar != null) {
                aVar.onReady(str);
            }
        }
    }

    @Override // com.xunmeng.effect_core_api.foundation.k
    public void a(List<String> list, k.a aVar) {
        com.xunmeng.pinduoduo.dynamic_so.d.h(list, new a(aVar));
    }

    @Override // com.xunmeng.effect_core_api.foundation.k
    public void b(List<String> list, k.a aVar, boolean z) {
        com.xunmeng.pinduoduo.dynamic_so.d.i(list, new a(aVar), z);
    }

    @Override // com.xunmeng.effect_core_api.foundation.k
    public void c(List<String> list, k.a aVar, String str, boolean z) {
        com.xunmeng.pinduoduo.dynamic_so.d.j(list, new a(aVar), str, z);
    }

    @Override // com.xunmeng.effect_core_api.foundation.k
    public boolean e(Context context, String str) {
        return com.aimi.android.common.util.k.r(context, str);
    }

    @Override // com.xunmeng.effect_core_api.foundation.k
    public boolean f(Context context, String str, boolean z) {
        return com.aimi.android.common.util.k.s(context, str, z);
    }

    @Override // com.xunmeng.effect_core_api.foundation.k
    public void d(List<String> list, long j) throws Throwable {
        w.e(list, j);
    }
}
