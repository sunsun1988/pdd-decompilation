package com.xunmeng.pinduoduo.effect.e_component.b;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.effect_core_api.foundation.aa;
import com.xunmeng.effect_core_api.foundation.o;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static final String f14394a = com.xunmeng.pinduoduo.effect.e_component.a.b.a("EffectSoLoader");
    private final aa g;
    private final Map<String, Boolean> h;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final d f14395a = new d();
    }

    public synchronized void d(Context context, String str, b bVar) throws Throwable {
        if (bVar == null) {
            bVar = new b(this) { // from class: com.xunmeng.pinduoduo.effect.e_component.b.f
                private final d b;

                @Override // com.xunmeng.pinduoduo.effect.e_component.b.b
                public void a(Context context2, String str2) {
                    this.b.e(context2, str2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
        }
        Set<String> b = this.g.b(str);
        if (b.isEmpty()) {
            bVar.a(context, str);
            o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
            String str2 = f14394a;
            LOG.e(str2, "direct load = " + str);
            return;
        }
        o LOG2 = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str3 = f14394a;
        LOG2.e(str3, str + " = soDependencies: " + b);
        Stack stack = new Stack();
        HashSet hashSet = new HashSet();
        do {
            for (String str4 : b) {
                if (!hashSet.contains(str4)) {
                    Set<String> b2 = this.g.b(str4);
                    if (!b2.isEmpty() && !hashSet.containsAll(b2)) {
                        stack.push(str4);
                    }
                    bVar.a(context, str4);
                    if (!stack.isEmpty() && TextUtils.equals((CharSequence) stack.peek(), str4)) {
                        stack.pop();
                    }
                    hashSet.add(str4);
                }
            }
        } while (!stack.isEmpty());
        bVar.a(context, str);
    }

    public boolean c(Context context, String str) {
        try {
            if (Boolean.TRUE.equals((Boolean) l.h(this.h, str))) {
                return true;
            }
            d(context, str, new b(this) { // from class: com.xunmeng.pinduoduo.effect.e_component.b.e
                private final d b;

                @Override // com.xunmeng.pinduoduo.effect.e_component.b.b
                public void a(Context context2, String str2) {
                    this.b.f(context2, str2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            d(context, str, null);
            this.h.put(str, true);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private d() {
        this.g = com.xunmeng.effect_core_api.foundation.d.a().SO_LOADER();
        this.h = new HashMap();
        String[] strArr = {"efc2", "REPlugin", "FlowerLuckyEngineAPI"};
        for (int i = 0; i < 3; i++) {
            try {
                this.g.a(com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().a(), strArr[i]);
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(th, f14394a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(Context context, String str) throws Throwable {
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str2 = f14394a;
        LOG.e(str2, "operate load = " + str);
        this.g.a(context, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(Context context, String str) throws Throwable {
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str2 = f14394a;
        LOG.e(str2, "check so = " + str);
        if (this.g.c(context, str)) {
            return;
        }
        throw new RuntimeException(str + "not ready");
    }

    public static d b() {
        return a.f14395a;
    }
}
