package com.xunmeng.pinduoduo.social.common.search;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {
    private b f = new b();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        List<String> f22104a = new ArrayList();
        List<String> b = new ArrayList();

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("pre:");
            sb.append("\n");
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f22104a);
            while (V.hasNext()) {
                sb.append((String) V.next());
                sb.append(" ");
            }
            sb.append(" ");
            sb.append("last:");
            sb.append("\n");
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
            while (V2.hasNext()) {
                sb.append((String) V2.next());
                sb.append(" ");
            }
            return sb.toString();
        }

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        char f22105a;
        HashMap<Character, b> b = new HashMap<>();
        boolean c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f22105a == ((b) obj).f22105a;
        }

        b() {
        }

        b(char c) {
            this.f22105a = c;
        }

        b e(char c) {
            return (b) com.xunmeng.pinduoduo.aop_defensor.l.L(this.b, Character.valueOf(c));
        }

        public int hashCode() {
            return this.f22105a;
        }
    }

    public void e(String str, List<a> list, a aVar, boolean z) {
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.m(str); i++) {
            if (z) {
                aVar = new a();
            }
            if (i == com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1) {
                if (c(str)) {
                    aVar.b.addAll(d(str));
                    list.add(aVar);
                }
            } else {
                int i2 = i + 1;
                if (b(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i2))) {
                    a aVar2 = new a();
                    aVar2.f22104a.addAll(aVar.f22104a);
                    aVar2.f22104a.add(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i2));
                    e(com.xunmeng.pinduoduo.aop_defensor.i.a(str, i2), list, aVar2, false);
                }
            }
        }
    }

    private void g(String str, b bVar, List<String> list) {
        for (b bVar2 : bVar.b.values()) {
            if (bVar2 != null) {
                String str2 = str + bVar2.f22105a;
                if (bVar2.c) {
                    list.add(str2);
                }
                g(str2, bVar2, list);
            }
        }
    }

    public void a(String str) {
        b bVar = this.f;
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.m(str); i++) {
            b e = bVar.e(str.charAt(i));
            if (e == null) {
                e = new b(str.charAt(i));
                com.xunmeng.pinduoduo.aop_defensor.l.K(bVar.b, Character.valueOf(str.charAt(i)), e);
            }
            bVar = e;
            if (i == com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1) {
                bVar.c = true;
            }
        }
    }

    public boolean b(String str) {
        b bVar = this.f;
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.m(str) && (bVar = bVar.e(str.charAt(i))) != null; i++) {
            if (i == com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1) {
                return bVar.c;
            }
        }
        return false;
    }

    public boolean c(String str) {
        b bVar = this.f;
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.m(str) && (bVar = bVar.e(str.charAt(i))) != null; i++) {
            if (i == com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1) {
                return true;
            }
        }
        return false;
    }

    public List<String> d(String str) {
        ArrayList arrayList = new ArrayList();
        b bVar = this.f;
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.m(str); i++) {
            bVar = bVar.e(str.charAt(i));
            if (bVar == null) {
                return arrayList;
            }
            if (i == com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1 && bVar.c) {
                arrayList.add(str);
            }
        }
        g(str, bVar, arrayList);
        return arrayList;
    }
}
