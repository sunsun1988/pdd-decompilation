package com.xunmeng.pinduoduo.service_hook.b;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.service_hook.c;
import com.xunmeng.pinduoduo.service_hook.d;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements c.a {
    private Set<String> b;

    public a() {
        this.b = null;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add("setPrimaryClip");
        this.b.add("clearPrimaryClip");
        this.b.add("getPrimaryClip");
        this.b.add("getPrimaryClipDescription");
        this.b.add("hasPrimaryClip");
        this.b.add("addPrimaryClipChangedListener");
        this.b.add("removePrimaryClipChangedListener");
        this.b.add("hasClipboardText");
    }

    @Override // com.xunmeng.pinduoduo.service_hook.c.a
    public d a(String str, String str2, d dVar, Object obj, Object obj2, Method method, Object[] objArr) {
        String name = method.getName();
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            char c = 65535;
            switch (l.i(name)) {
                case -1795299785:
                    if (l.R(name, "addPrimaryClipChangedListener")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1508336836:
                    if (l.R(name, "getPrimaryClip")) {
                        c = 4;
                        break;
                    }
                    break;
                case -969366152:
                    if (l.R(name, "hasPrimaryClip")) {
                        c = 6;
                        break;
                    }
                    break;
                case 775454810:
                    if (l.R(name, "removePrimaryClipChangedListener")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1014894256:
                    if (l.R(name, "setPrimaryClip")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1021789157:
                    if (l.R(name, "clearPrimaryClip")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1668612969:
                    if (l.R(name, "hasClipboardText")) {
                        c = 7;
                        break;
                    }
                    break;
                case 1951036192:
                    if (l.R(name, "getPrimaryClipDescription")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    dVar.b(true);
                    dVar.d(null);
                    break;
                case 6:
                case 7:
                    dVar.b(true);
                    dVar.d(false);
                    break;
            }
        }
        if (com.xunmeng.pinduoduo.service_hook.b.d() && this.b.contains(name)) {
            b.a(name, new Throwable());
        }
        return dVar;
    }
}
