package com.xunmeng.pinduoduo.net_adapter;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    private static final a f = new a();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        String f18239a = com.pushsdk.a.d;
        int b = 0;
        List<b> c = new LinkedList();
        a d = null;
        List<a> e = new LinkedList();

        public String toString() {
            String str;
            int u = l.u(this.e);
            String str2 = com.pushsdk.a.d;
            if (u > 0) {
                Iterator V = l.V(this.e);
                str = com.pushsdk.a.d;
                while (V.hasNext()) {
                    str = (str + ((a) V.next()).f18239a) + "; ";
                }
            } else {
                str = com.pushsdk.a.d;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("prefix:");
            sb.append(this.f18239a);
            sb.append(";\nfather:");
            a aVar = this.d;
            if (aVar != null) {
                str2 = aVar.f18239a;
            }
            sb.append(str2);
            sb.append(";\nchilds:");
            sb.append(str);
            sb.append(";\npatternEntityList:");
            sb.append(this.c.toString());
            return sb.toString();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        String f18240a = com.pushsdk.a.d;
        String b = com.pushsdk.a.d;
        String c = com.pushsdk.a.d;

        public String toString() {
            return "patternStr:" + this.f18240a + ";suffixStr:" + this.b + ";originStr:" + this.c;
        }
    }

    public a d(a aVar, a aVar2) {
        if (aVar2 != null && aVar != null) {
            if (aVar2.b == aVar.b && TextUtils.equals(aVar2.f18239a, aVar.f18239a)) {
                return aVar2;
            }
            if (aVar2.b > aVar.b && aVar2.f18239a.startsWith(aVar.f18239a)) {
                return aVar2;
            }
            if (aVar.f18239a.startsWith(aVar2.f18239a)) {
                if (l.u(aVar2.e) > 0) {
                    Iterator V = l.V(aVar2.e);
                    while (V.hasNext()) {
                        a d = d(aVar, (a) V.next());
                        if (d != null) {
                            return d;
                        }
                    }
                }
                return aVar2;
            }
            return null;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000748D", "0");
        return null;
    }

    public boolean e(a aVar, a aVar2) {
        String str = com.pushsdk.a.d;
        if (aVar2 != null && aVar != null) {
            a d = d(aVar, aVar2);
            if (d == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000748T", "0");
                return false;
            }
            Logger.logD("NetAdapter.PrefixTree", "inputTreeNode prefix:" + aVar.f18239a + " bestMatchNode prefix:" + d.f18239a, "0");
            if (d.b == aVar.b) {
                List list = d.c;
                if (list == null) {
                    list = new LinkedList();
                }
                if (l.u(aVar.c) > 0) {
                    list.addAll(aVar.c);
                }
                return true;
            } else if (aVar.b > d.b) {
                a aVar3 = null;
                if (l.u(d.e) > 0) {
                    Iterator V = l.V(d.e);
                    while (true) {
                        if (!V.hasNext()) {
                            break;
                        }
                        a aVar4 = (a) V.next();
                        String g = g(aVar, aVar4);
                        if (l.m(g) > d.b) {
                            aVar3 = aVar4;
                            str = g;
                            break;
                        }
                        str = g;
                    }
                }
                if (aVar3 != null && !TextUtils.isEmpty(str)) {
                    a aVar5 = new a();
                    aVar5.f18239a = str;
                    aVar5.b = l.m(str);
                    aVar5.e = new LinkedList();
                    aVar5.c = new LinkedList();
                    aVar5.d = d;
                    aVar5.e.add(aVar);
                    aVar5.e.add(aVar3);
                    d.e.remove(aVar3);
                    d.e.add(aVar5);
                    aVar.d = aVar5;
                    aVar3.d = aVar5;
                } else {
                    d.e.add(aVar);
                    aVar.d = d;
                }
                return true;
            } else {
                a aVar6 = d.d;
                if (aVar6 != null) {
                    aVar6.e.remove(d);
                    aVar6.e.add(aVar);
                    aVar.d = aVar6;
                    aVar.e.add(d);
                    d.d = aVar;
                }
                return true;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000748E", "0");
        return false;
    }

    private String g(a aVar, a aVar2) {
        StringBuilder sb = new StringBuilder();
        int min = Math.min(aVar.b, aVar2.b);
        for (int i = 0; i < min && aVar.f18239a.charAt(i) == aVar2.f18239a.charAt(i); i++) {
            sb.append(aVar.f18239a.charAt(i));
        }
        return sb.toString();
    }

    public String c(String str, a aVar) {
        if (aVar != null && !TextUtils.isEmpty(str)) {
            if (l.m(str) >= aVar.b && str.startsWith(aVar.f18239a)) {
                if (l.u(aVar.e) > 0) {
                    Iterator V = l.V(aVar.e);
                    while (V.hasNext()) {
                        String c = c(str, (a) V.next());
                        if (!TextUtils.isEmpty(c)) {
                            Logger.logD("NetAdapter.PrefixTree", "has find max match origin path:" + c, "0");
                            return c;
                        }
                    }
                }
                List<b> list = aVar.c;
                if (l.u(list) > 0) {
                    Iterator V2 = l.V(list);
                    while (V2.hasNext()) {
                        b bVar = (b) V2.next();
                        if (str.endsWith(bVar.b) && !TextUtils.isEmpty(bVar.c)) {
                            boolean z = false;
                            try {
                                z = Pattern.compile(bVar.c).matcher(str).matches();
                            } catch (Exception unused) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u000748k", "0");
                            }
                            if (z) {
                                return bVar.c;
                            }
                        }
                    }
                }
            }
            return null;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u0007480", "0");
        return null;
    }

    public a b(String str) {
        int i;
        String str2;
        String str3;
        String str4;
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u0007471", "0");
            return null;
        }
        int m = l.m(str);
        if (m <= 2) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u0007472", "0");
            return null;
        }
        int i2 = 0;
        while (true) {
            if (i2 < m) {
                char charAt = str.charAt(i2);
                if (charAt == '(') {
                    i = m - 1;
                    while (i > i2) {
                        char charAt2 = str.charAt(i);
                        if (charAt2 == ')') {
                            break;
                        } else if (charAt2 == ']') {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u000747u", "0");
                            return null;
                        } else {
                            i--;
                        }
                    }
                } else if (charAt == '[') {
                    i = m - 1;
                    while (i > i2) {
                        char charAt3 = str.charAt(i);
                        if (charAt3 == ']') {
                            break;
                        } else if (charAt3 == ')') {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u000747u", "0");
                            return null;
                        } else {
                            i--;
                        }
                    }
                } else {
                    i2++;
                }
            } else {
                i = m;
                i2 = -1;
                break;
            }
        }
        i = m;
        if (i2 != -1 && i != m && i > i2) {
            if (i2 > 0) {
                str2 = i.b(str, 0, i2);
            } else {
                str2 = com.pushsdk.a.d;
            }
            if (i < m - 1) {
                str3 = i.b(str, i + 1, m);
            } else {
                str3 = com.pushsdk.a.d;
            }
            if (i - i2 > 1) {
                str4 = i.b(str, i2, i + 1);
            } else {
                str4 = com.pushsdk.a.d;
            }
            if (l.m(str4) <= 2) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000747J", "0");
                return null;
            }
            b bVar = new b();
            bVar.c = str;
            bVar.b = str3;
            bVar.f18240a = str4;
            a aVar = new a();
            aVar.f18239a = str2;
            aVar.b = l.m(str2);
            aVar.c = new LinkedList();
            aVar.c.add(bVar);
            return aVar;
        }
        Logger.logE("NetAdapter.PrefixTree", "bracket index Error, leftIndex:" + i2 + "rightIndex:" + i + "inputPathStr:" + str, "0");
        return null;
    }

    public a a() {
        return f;
    }
}
