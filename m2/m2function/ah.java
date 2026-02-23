package com.xunmeng.pinduoduo.m2.m2function;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.m2.core.TC39;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ah {
    public static void g(com.xunmeng.el.v8.core.f fVar) {
        String str;
        com.xunmeng.pinduoduo.m2.core.ah ahVar;
        String str2;
        String str3;
        int i;
        int codePointAt;
        String aO = ar.n(0, fVar).aO();
        String aO2 = ar.n(1, fVar).aO();
        int bt = ar.n(2, fVar).bt();
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(3, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(4, fVar);
        String aO3 = ar.n(5, fVar).aO();
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(aO);
        int m2 = com.xunmeng.pinduoduo.aop_defensor.l.m(aO2);
        int i2 = m + bt;
        int i3 = n.aJ;
        StringBuilder sb = new StringBuilder();
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(aO3, com.pushsdk.a.d);
        String str4 = com.pushsdk.a.d;
        int i4 = 0;
        while (i4 < k.length) {
            String str5 = k[i4];
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(str4) > 0) {
                com.xunmeng.pinduoduo.m2.core.ah ahVar2 = n;
                String str6 = str4;
                int i5 = i3;
                if (str6.startsWith("$<")) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, ">")) {
                        String a2 = com.xunmeng.pinduoduo.aop_defensor.i.a(str6, 2);
                        String str7 = str6 + ">";
                        if (n2.aF == 6) {
                            com.xunmeng.pinduoduo.m2.core.ah ahVar3 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n2.aQ(), a2);
                            if (ahVar3 != null && ahVar3.aF != 7) {
                                sb.append(TC39.y(fVar, ahVar3));
                            } else {
                                sb.append(com.pushsdk.a.d);
                            }
                        } else {
                            sb.append(str7);
                        }
                        str = aO;
                        str3 = com.pushsdk.a.d;
                    } else {
                        if (i4 + 1 >= k.length) {
                            str3 = str6 + str5;
                            sb.append(str3);
                        } else {
                            str3 = str6 + str5;
                        }
                        str = aO;
                    }
                } else {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, "$")) {
                        sb.append(str5);
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, "&")) {
                        sb.append(aO);
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, "<")) {
                        str3 = str6 + str5;
                        if (n2.aF != 7) {
                            sb.append(str3);
                        }
                        str = aO;
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, "`")) {
                        if (i2 < m2) {
                            sb.append(com.xunmeng.pinduoduo.aop_defensor.i.b(aO2, 0, bt));
                        }
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, "'")) {
                        if (i2 < m2) {
                            sb.append(com.xunmeng.pinduoduo.aop_defensor.i.a(aO2, i2));
                        }
                    } else {
                        int codePointAt2 = str5.codePointAt(0);
                        int i6 = i4 + 1;
                        if (k.length == i6) {
                            str = aO;
                            codePointAt = 0;
                        } else {
                            str = aO;
                            codePointAt = k[i6].codePointAt(0);
                        }
                        if (48 <= codePointAt2 && codePointAt2 <= 57) {
                            String str8 = str6 + str5;
                            if (48 <= codePointAt && codePointAt <= 57) {
                                String str9 = str8 + k[i6];
                                long h = h(com.xunmeng.pinduoduo.aop_defensor.i.b(str9, 1, 3));
                                i3 = i5;
                                if (h != 0) {
                                    if (h > i3) {
                                        str2 = aO2;
                                        ahVar = ahVar2;
                                    } else {
                                        ahVar = ahVar2;
                                        str2 = aO2;
                                        if (ahVar.aJ >= h) {
                                            com.xunmeng.pinduoduo.m2.core.ah ahVar4 = (com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[((int) h) - 1];
                                            if (ahVar4.aF == 2) {
                                                sb.append(ahVar4.aO());
                                            }
                                        }
                                        i4 = i6;
                                    }
                                } else {
                                    ahVar = ahVar2;
                                    str2 = aO2;
                                }
                                sb.append(str9);
                                i4 = i6;
                                str3 = com.pushsdk.a.d;
                                i = 1;
                                i4 += i;
                                n = ahVar;
                                aO2 = str2;
                                aO = str;
                                str4 = str3;
                            } else {
                                i3 = i5;
                                ahVar = ahVar2;
                                str2 = aO2;
                                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str8, "$0")) {
                                    sb.append(str8);
                                } else {
                                    long h2 = h(com.xunmeng.pinduoduo.aop_defensor.i.b(str8, 1, 2));
                                    if (h2 == 0 || h2 > i3) {
                                        sb.append(str8);
                                    }
                                    if (ahVar.aJ >= h2) {
                                        com.xunmeng.pinduoduo.m2.core.ah ahVar5 = (com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[((int) h2) - 1];
                                        if (ahVar5.aF == 2) {
                                            sb.append(ahVar5.aO());
                                        }
                                    }
                                }
                            }
                        } else {
                            i3 = i5;
                            ahVar = ahVar2;
                            str2 = aO2;
                            sb.append(str6 + str5);
                        }
                        str3 = com.pushsdk.a.d;
                    }
                    str = aO;
                    str3 = com.pushsdk.a.d;
                }
                i3 = i5;
                ahVar = ahVar2;
                str2 = aO2;
            } else {
                str = aO;
                ahVar = n;
                String str10 = str4;
                str2 = aO2;
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, "$") && i4 < k.length - 1) {
                    str3 = str10 + str5;
                } else {
                    sb.append(str5);
                    str3 = str10;
                }
            }
            i = 1;
            i4 += i;
            n = ahVar;
            aO2 = str2;
            aO = str;
            str4 = str3;
        }
        ar.e(sb.toString(), fVar);
    }

    public static void a(com.xunmeng.el.v8.core.f fVar) {
        int i = 2;
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        int i2 = 0;
        String aO = ar.n(0, fVar).aO();
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(aO) == 0) {
            aO = "(?:)";
        }
        String aO2 = ar.n(1, fVar).aO();
        if (!TextUtils.isEmpty(aO2)) {
            if (!aO2.contains("i")) {
                i = 0;
            }
            if (aO2.contains("m")) {
                i2 = i | 8;
            } else {
                i2 = i;
            }
            if (aO2.contains("s")) {
                i2 |= 32;
            }
        }
        try {
            ar.j(Pattern.compile(aO, i2), fVar);
        } catch (Exception unused) {
            M2Error.f(fVar, 3, "Invalid regular expression");
            ar.k(fVar);
        }
    }

    public static void b(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 3) {
            ar.k(fVar);
            return;
        }
        Object obj = ar.n(0, fVar).az;
        String aO = ar.n(1, fVar).aO();
        int bt = ar.n(2, fVar).bt();
        if ((obj instanceof Pattern) && bt <= com.xunmeng.pinduoduo.aop_defensor.l.m(aO)) {
            Matcher matcher = ((Pattern) obj).matcher(aO);
            if (!matcher.find(bt)) {
                ar.k(fVar);
                return;
            }
            com.xunmeng.pinduoduo.m2.core.ah bf = com.xunmeng.pinduoduo.m2.core.ah.bf(matcher.groupCount() + 1, fVar);
            for (int i = 0; i < matcher.groupCount() + 1; i++) {
                bf.bN(new com.xunmeng.pinduoduo.m2.core.ah(matcher.group(i)));
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "index", new com.xunmeng.pinduoduo.m2.core.ah(matcher.start()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "endIndex", new com.xunmeng.pinduoduo.m2.core.ah(matcher.end()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "captures", bf);
            ar.g(hashMap, fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 3) {
            ar.k(fVar);
            return;
        }
        Object obj = ar.n(0, fVar).az;
        String aO = ar.n(1, fVar).aO();
        int bt = ar.n(2, fVar).bt();
        if ((obj instanceof Pattern) && bt <= com.xunmeng.pinduoduo.aop_defensor.l.m(aO)) {
            Matcher matcher = ((Pattern) obj).matcher(aO);
            if (!matcher.find(bt)) {
                ar.k(fVar);
                return;
            }
            com.xunmeng.pinduoduo.m2.core.ah bd = com.xunmeng.pinduoduo.m2.core.ah.bd(fVar);
            d(bd, matcher);
            while (matcher.find()) {
                d(bd, matcher);
            }
            ar.h(bd, fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void d(com.xunmeng.pinduoduo.m2.core.ah ahVar, Matcher matcher) {
        com.xunmeng.pinduoduo.m2.core.ah[] ahVarArr = new com.xunmeng.pinduoduo.m2.core.ah[matcher.groupCount() + 1];
        for (int i = 0; i < matcher.groupCount() + 1; i++) {
            ahVarArr[i] = new com.xunmeng.pinduoduo.m2.core.ah(matcher.group(i));
        }
        com.xunmeng.pinduoduo.m2.core.ah ahVar2 = new com.xunmeng.pinduoduo.m2.core.ah();
        com.xunmeng.pinduoduo.m2.core.ah[] ahVarArr2 = {new com.xunmeng.pinduoduo.m2.core.ah(matcher.start()), new com.xunmeng.pinduoduo.m2.core.ah(matcher.end()), new com.xunmeng.pinduoduo.m2.core.ah(ahVarArr)};
        ahVar2.aF = 5;
        ahVar2.ar = 21;
        ahVar2.aE = ahVarArr2;
        ahVar2.aJ = 3;
        ahVar2.b = null;
        ahVar.bM(ahVar2);
    }

    public static boolean e(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        if (!ahVar.bC()) {
            return false;
        }
        com.xunmeng.pinduoduo.m2.core.ah A = ahVar.A(fVar, fVar.i.x().K(fVar, "match"));
        if (A != null) {
            return TC39.d(fVar, A);
        }
        if (ahVar.K(fVar, "[[RegExpMatcher]]") == null) {
            return false;
        }
        return true;
    }

    public static void f(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 1) {
            ar.f(false, fVar);
        } else {
            ar.f(e(fVar, ar.n(0, fVar)), fVar);
        }
    }

    private static long h(String str) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) >= 2 && str.charAt(0) == '0' && (str.charAt(1) == 'x' || str.charAt(1) == 'X')) {
            return Long.parseLong(com.xunmeng.pinduoduo.aop_defensor.i.a(str, 2), 16);
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.d(str);
    }
}
