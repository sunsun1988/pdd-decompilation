package com.xunmeng.pinduoduo.effect.foundation.a;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.effect_core_api.foundation.aa;
import com.xunmeng.effect_core_api.foundation.k;
import com.xunmeng.pinduoduo.ar.a.a;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p implements aa {
    public static com.android.efix.a g;
    private static final String j = com.xunmeng.pinduoduo.effect.foundation.utils.d.a("C_SoLoader");
    private final com.xunmeng.pinduoduo.effect.e_component.c.c k = com.xunmeng.pinduoduo.effect.e_component.c.c.b();
    private final boolean l = com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_force_unload_effect_so", false);
    private final Map<String, Set<String>> m = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069 A[Catch: all -> 0x00ad, LOOP:0: B:20:0x0063->B:22:0x0069, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0002, B:8:0x001e, B:10:0x0024, B:12:0x004e, B:15:0x0055, B:18:0x005d, B:20:0x0063, B:22:0x0069, B:23:0x0073, B:26:0x0096, B:27:0x00ac), top: B:33:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void n(java.lang.String r6, java.util.Set<java.lang.String> r7, java.util.Set<java.lang.String> r8, org.json.JSONObject r9) {
        /*
            r5 = this;
            monitor-enter(r5)
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> Lad
            r1 = 0
            r0[r1] = r6     // Catch: java.lang.Throwable -> Lad
            r2 = 1
            r0[r2] = r7     // Catch: java.lang.Throwable -> Lad
            r2 = 2
            r0[r2] = r8     // Catch: java.lang.Throwable -> Lad
            r2 = 3
            r0[r2] = r9     // Catch: java.lang.Throwable -> Lad
            com.android.efix.a r2 = com.xunmeng.pinduoduo.effect.foundation.a.p.g     // Catch: java.lang.Throwable -> Lad
            r3 = 21770(0x550a, float:3.0506E-41)
            com.android.efix.e r0 = com.android.efix.d.c(r0, r5, r2, r1, r3)     // Catch: java.lang.Throwable -> Lad
            boolean r0 = r0.f1422a     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto L1e
            monitor-exit(r5)
            return
        L1e:
            boolean r0 = r7.contains(r6)     // Catch: java.lang.Throwable -> Lad
            if (r0 != 0) goto L96
            r7.add(r6)     // Catch: java.lang.Throwable -> Lad
            r8.add(r6)     // Catch: java.lang.Throwable -> Lad
            com.xunmeng.effect_core_api.foundation.c r0 = com.xunmeng.effect_core_api.foundation.d.a()     // Catch: java.lang.Throwable -> Lad
            com.xunmeng.effect_core_api.foundation.o r0 = r0.LOG()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r2 = com.xunmeng.pinduoduo.effect.foundation.a.p.j     // Catch: java.lang.Throwable -> Lad
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lad
            r3.<init>()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r4 = "inter:"
            r3.append(r4)     // Catch: java.lang.Throwable -> Lad
            r3.append(r6)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Lad
            r0.e(r2, r3)     // Catch: java.lang.Throwable -> Lad
            boolean r0 = r9.has(r6)     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto L5a
            boolean r0 = r9.isNull(r6)     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto L55
            goto L5a
        L55:
            org.json.JSONArray r0 = r9.optJSONArray(r6)     // Catch: java.lang.Throwable -> Lad
            goto L5b
        L5a:
            r0 = 0
        L5b:
            if (r0 == 0) goto L73
            int r2 = r0.length()     // Catch: java.lang.Throwable -> Lad
            if (r2 < 0) goto L73
        L63:
            int r2 = r0.length()     // Catch: java.lang.Throwable -> Lad
            if (r1 >= r2) goto L73
            java.lang.String r2 = r0.optString(r1)     // Catch: java.lang.Throwable -> Lad
            r5.n(r2, r7, r8, r9)     // Catch: java.lang.Throwable -> Lad
            int r1 = r1 + 1
            goto L63
        L73:
            com.xunmeng.effect_core_api.foundation.c r8 = com.xunmeng.effect_core_api.foundation.d.a()     // Catch: java.lang.Throwable -> Lad
            com.xunmeng.effect_core_api.foundation.o r8 = r8.LOG()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r9 = com.xunmeng.pinduoduo.effect.foundation.a.p.j     // Catch: java.lang.Throwable -> Lad
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lad
            r0.<init>()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r1 = "out:"
            r0.append(r1)     // Catch: java.lang.Throwable -> Lad
            r0.append(r6)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lad
            r8.e(r9, r0)     // Catch: java.lang.Throwable -> Lad
            r7.remove(r6)     // Catch: java.lang.Throwable -> Lad
            monitor-exit(r5)
            return
        L96:
            java.lang.RuntimeException r7 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Lad
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lad
            r8.<init>()     // Catch: java.lang.Throwable -> Lad
            r8.append(r6)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r6 = "has circle"
            r8.append(r6)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r6 = r8.toString()     // Catch: java.lang.Throwable -> Lad
            r7.<init>(r6)     // Catch: java.lang.Throwable -> Lad
            throw r7     // Catch: java.lang.Throwable -> Lad
        Lad:
            r6 = move-exception
            monitor-exit(r5)
            goto Lb1
        Lb0:
            throw r6
        Lb1:
            goto Lb0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.effect.foundation.a.p.n(java.lang.String, java.util.Set, java.util.Set, org.json.JSONObject):void");
    }

    @Override // com.xunmeng.effect_core_api.foundation.aa
    public void a(Context context, String str) throws Throwable {
        if (com.android.efix.d.c(new Object[]{context, str}, this, g, false, 21765).f1422a) {
            return;
        }
        h(context, str, new StringBuilder());
    }

    @Override // com.xunmeng.effect_core_api.foundation.aa
    public synchronized Set<String> b(String str) {
        Set<String> emptySet;
        JSONObject jSONObject;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, g, false, 21768);
        if (c.f1422a) {
            return (Set) c.b;
        }
        Set<String> set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.m, str);
        if (set != null) {
            return set;
        }
        try {
            jSONObject = new JSONObject(com.aimi.android.common.build.a.N);
        } catch (Exception e) {
            emptySet = Collections.emptySet();
            com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(e, j);
        }
        if (jSONObject.has(str) && !jSONObject.isNull(str)) {
            HashSet hashSet = new HashSet();
            emptySet = new HashSet<>();
            com.xunmeng.effect_core_api.foundation.o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
            String str2 = j;
            LOG.e(str2, "getSoDependenciesRecursive:" + str);
            n(str, hashSet, emptySet, jSONObject);
            emptySet.remove(str);
            com.xunmeng.effect_core_api.foundation.o LOG2 = com.xunmeng.effect_core_api.foundation.d.a().LOG();
            LOG2.e(str2, "soSet = " + emptySet);
            this.m.put(str, emptySet);
            return emptySet;
        }
        return Collections.emptySet();
    }

    @Override // com.xunmeng.effect_core_api.foundation.aa
    public boolean c(Context context, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, str}, this, g, false, 21771);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.aimi.android.common.util.k.r(context, str);
    }

    @Override // com.xunmeng.effect_core_api.foundation.aa
    public boolean d(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, g, false, 21773);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            str = "effect";
        }
        return com.xunmeng.pinduoduo.ar.a.a(str);
    }

    @Override // com.xunmeng.effect_core_api.foundation.aa
    public boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 21774);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.ar.a.a.a();
    }

    @Override // com.xunmeng.effect_core_api.foundation.aa
    public void f(final k.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, g, false, 21775).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.ar.a.b(true, new a.InterfaceC0449a() { // from class: com.xunmeng.pinduoduo.effect.foundation.a.p.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14478a;

            @Override // com.xunmeng.pinduoduo.ar.a.a.InterfaceC0449a
            public void d(boolean z) {
                if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14478a, false, 21764).f1422a) {
                    return;
                }
                if (z) {
                    k.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.onReady("ScriptX");
                        return;
                    }
                    return;
                }
                k.a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.onFailed("ScriptX", "tryFetchScriptXSo fail");
                }
            }
        });
    }

    public void h(Context context, String str, StringBuilder sb) throws Throwable {
        String name;
        if (com.android.efix.d.c(new Object[]{context, str, sb}, this, g, false, 21767).f1422a) {
            return;
        }
        if (!this.l) {
            com.aimi.android.common.util.k.o(context, str, sb);
            String i = i(str);
            if (i == null) {
                this.k.d(str, "local");
                return;
            }
            File file = new File(i);
            if (com.xunmeng.pinduoduo.effect.e_component.utils.a.d()) {
                File parentFile = file.getParentFile();
                com.xunmeng.pinduoduo.effect.e_component.c.c cVar = this.k;
                if (parentFile == null) {
                    name = file.getParent();
                } else {
                    name = parentFile.getName();
                }
                cVar.d(str, name);
                return;
            }
            this.k.d(str, file.getParent());
            return;
        }
        throw new RuntimeException("effect close load so:" + str);
    }

    public String i(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, g, false, 21772);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.aimi.android.common.util.k.f(str);
    }
}
