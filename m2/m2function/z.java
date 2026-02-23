package com.xunmeng.pinduoduo.m2.m2function;

import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.lego.v8.utils.promise.LePromise;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class z {
    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.e(Uri.decode(ar.n(0, fVar).aO()), fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.e(Uri.decode(ar.n(0, fVar).aO()), fVar);
    }

    public static void d(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.e(Uri.encode(ar.n(0, fVar).aO(), ";,/?:@&=+$#"), fVar);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String ahVar;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF == 1) {
            ahVar = String.valueOf(n.aA);
        } else {
            ahVar = n.toString();
        }
        ar.e(Uri.encode(ahVar), fVar);
    }

    public static void f(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        try {
            String aO = ar.n(0, fVar).aO();
            HashMap hashMap = new HashMap();
            for (Map.Entry<Object, com.xunmeng.pinduoduo.m2.core.ah> entry : ar.n(1, fVar).aQ().entrySet()) {
                Object key = entry.getKey();
                com.xunmeng.pinduoduo.m2.core.ah value = entry.getValue();
                if ((key instanceof String) && value.aF == 4) {
                    hashMap.put((String) key, Long.valueOf(value.bu()));
                }
            }
            if (fVar.ab()) {
                com.xunmeng.pinduoduo.m2.a aVar = fVar.j;
                aVar.a(fVar, "[pmmPageTrack] pageSn:" + aO + " map:" + new JSONObject(hashMap).toString());
            }
            com.xunmeng.pinduoduo.lego.dependency.a.g().aa(cVar.bI(), aO, hashMap);
        } catch (Throwable unused) {
            com.xunmeng.pinduoduo.lego.log.d.b("M2LibEx", "pmmPageTrack fail");
            cVar.bz().f(cVar, cVar.bI(), 1002, "pmmPageTrack fail");
        }
        ar.k(fVar);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.dependency.a.g().Y(cVar, ar.n(0, fVar).aO());
        ar.k(fVar);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.dependency.a.g().Z(cVar, ar.n(0, fVar).bt());
        ar.k(fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String str;
        String str2;
        try {
            long bu = ar.n(0, fVar).bu();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            HashMap hashMap4 = new HashMap();
            for (Map.Entry<Object, com.xunmeng.pinduoduo.m2.core.ah> entry : ar.n(1, fVar).aQ().entrySet()) {
                Object key = entry.getKey();
                com.xunmeng.pinduoduo.m2.core.ah value = entry.getValue();
                if (key instanceof String) {
                    int i = value.aF;
                    if (i == 3) {
                        hashMap4.put((String) key, Float.valueOf(value.bs()));
                    } else if (i == 4) {
                        hashMap3.put((String) key, Long.valueOf(value.bu()));
                    } else if (i == 2) {
                        hashMap2.put((String) key, value.aD);
                    }
                }
            }
            for (Map.Entry<Object, com.xunmeng.pinduoduo.m2.core.ah> entry2 : ar.n(2, fVar).aQ().entrySet()) {
                Object key2 = entry2.getKey();
                com.xunmeng.pinduoduo.m2.core.ah value2 = entry2.getValue();
                if ((key2 instanceof String) && value2.aF == 2) {
                    hashMap.put((String) key2, value2.aD);
                }
            }
            int m = ar.m(fVar);
            if (m > 3) {
                str = ar.n(3, fVar).aO();
            } else {
                str = null;
            }
            if (m > 4) {
                str2 = ar.n(4, fVar).aO();
            } else {
                str2 = null;
            }
            if (fVar.ab()) {
                fVar.j.a(fVar, "[metricPMMCustom] groupId:" + bu + " tempTagsMap:" + new JSONObject(hashMap).toString() + " tempExtrasMap:" + new JSONObject(hashMap2).toString() + " tempLongDataMap:" + new JSONObject(hashMap3).toString() + " tempFloatDataMap:" + new JSONObject(hashMap4).toString());
            }
            com.xunmeng.pinduoduo.lego.dependency.a.g().ab(bu, hashMap, hashMap2, hashMap3, hashMap4, str, str2);
        } catch (Throwable unused) {
            com.xunmeng.pinduoduo.lego.log.d.b("M2LibEx", "metricPMMCustom fail");
            cVar.bz().f(cVar, cVar.bI(), 1002, "metricPMMCustom fail");
        }
        ar.k(fVar);
    }

    public static void j(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        try {
            int bt = ar.n(0, fVar).bt();
            int bt2 = ar.n(1, fVar).bt();
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.m2.core.ah n = ar.n(3, fVar);
            if (n.aF != 7 && n.aF != 10) {
                for (Map.Entry<Object, com.xunmeng.pinduoduo.m2.core.ah> entry : n.aQ().entrySet()) {
                    Object key = entry.getKey();
                    com.xunmeng.pinduoduo.m2.core.ah value = entry.getValue();
                    if ((key instanceof String) && value.aF == 2) {
                        hashMap.put((String) key, value.aD);
                    }
                }
            }
            String str = null;
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(2, fVar);
            if (n2.aF == 2) {
                str = n2.aD;
            }
            String str2 = str;
            if (fVar.ab()) {
                com.xunmeng.pinduoduo.m2.a aVar = fVar.j;
                aVar.a(fVar, "[metricPMMError] error:" + bt2 + " module:" + bt + " tempExtrasMap:" + new JSONObject(hashMap).toString());
            }
            com.xunmeng.pinduoduo.lego.dependency.a.g().ac(cVar, bt2, bt, hashMap, str2);
        } catch (Throwable unused) {
            com.xunmeng.pinduoduo.lego.log.d.b("M2LibEx", "metricPMMError fail");
            cVar.bz().f(cVar, cVar.bI(), 1002, "metricPMMError fail");
        }
        ar.k(fVar);
    }

    public static void m(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF == 9 && (n.az instanceof LinkedHashSet)) {
            ar.f(true, fVar);
        } else {
            ar.f(false, fVar);
        }
    }

    public static void n(com.xunmeng.el.v8.core.f fVar) {
        ar.c(((WeakHashMap) ar.n(0, fVar).az).size(), fVar);
    }

    public static void o(final com.xunmeng.el.v8.core.f fVar, final com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        final String aO = ar.n(0, fVar).aO();
        final String aO2 = ar.n(1, fVar).aO();
        final com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(2, fVar));
        com.xunmeng.pinduoduo.lego.a.a(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.z.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put("params", jSONObject2);
                    jSONObject2.put("componentId", aO);
                    cVar.by().an(jSONObject);
                } catch (JSONException e) {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
                    bw.e("M2LibEx", "loadResource monitor[JSONException]" + e.getMessage());
                }
                String X = com.xunmeng.pinduoduo.lego.dependency.a.g().X(aO, aO2);
                final com.xunmeng.pinduoduo.m2.core.ah[] ahVarArr = new com.xunmeng.pinduoduo.m2.core.ah[1];
                if (TextUtils.isEmpty(X)) {
                    ahVarArr[0] = com.xunmeng.pinduoduo.m2.core.ah.bn();
                } else {
                    ahVarArr[0] = new com.xunmeng.pinduoduo.m2.core.ah(X);
                }
                com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.z.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            fVar.Q(aM, ahVarArr);
                        } catch (Exception e2) {
                            if (cVar != null) {
                                com.xunmeng.pinduoduo.lego.v8.utils.d bw2 = cVar.bw();
                                bw2.e("M2LibEx", "loadResource[Exception]" + com.xunmeng.pinduoduo.aop_defensor.l.s(e2));
                            }
                        }
                    }
                });
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043 A[Catch: all -> 0x0123, TryCatch #0 {all -> 0x0123, blocks: (B:3:0x0005, B:5:0x0015, B:7:0x0019, B:9:0x0023, B:14:0x0039, B:16:0x0043, B:21:0x0051, B:23:0x005b, B:25:0x0066, B:27:0x0070, B:29:0x0077, B:31:0x0081, B:36:0x008f, B:38:0x0099, B:40:0x00a0, B:42:0x00aa, B:43:0x00bb, B:45:0x00c1, B:47:0x00d5, B:49:0x00da, B:52:0x00e5, B:54:0x00ef, B:59:0x00fd, B:61:0x0107, B:66:0x0117, B:64:0x0110, B:57:0x00f7, B:34:0x0089, B:19:0x004b, B:12:0x002f), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b A[Catch: all -> 0x0123, TryCatch #0 {all -> 0x0123, blocks: (B:3:0x0005, B:5:0x0015, B:7:0x0019, B:9:0x0023, B:14:0x0039, B:16:0x0043, B:21:0x0051, B:23:0x005b, B:25:0x0066, B:27:0x0070, B:29:0x0077, B:31:0x0081, B:36:0x008f, B:38:0x0099, B:40:0x00a0, B:42:0x00aa, B:43:0x00bb, B:45:0x00c1, B:47:0x00d5, B:49:0x00da, B:52:0x00e5, B:54:0x00ef, B:59:0x00fd, B:61:0x0107, B:66:0x0117, B:64:0x0110, B:57:0x00f7, B:34:0x0089, B:19:0x004b, B:12:0x002f), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070 A[Catch: all -> 0x0123, TryCatch #0 {all -> 0x0123, blocks: (B:3:0x0005, B:5:0x0015, B:7:0x0019, B:9:0x0023, B:14:0x0039, B:16:0x0043, B:21:0x0051, B:23:0x005b, B:25:0x0066, B:27:0x0070, B:29:0x0077, B:31:0x0081, B:36:0x008f, B:38:0x0099, B:40:0x00a0, B:42:0x00aa, B:43:0x00bb, B:45:0x00c1, B:47:0x00d5, B:49:0x00da, B:52:0x00e5, B:54:0x00ef, B:59:0x00fd, B:61:0x0107, B:66:0x0117, B:64:0x0110, B:57:0x00f7, B:34:0x0089, B:19:0x004b, B:12:0x002f), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081 A[Catch: all -> 0x0123, TryCatch #0 {all -> 0x0123, blocks: (B:3:0x0005, B:5:0x0015, B:7:0x0019, B:9:0x0023, B:14:0x0039, B:16:0x0043, B:21:0x0051, B:23:0x005b, B:25:0x0066, B:27:0x0070, B:29:0x0077, B:31:0x0081, B:36:0x008f, B:38:0x0099, B:40:0x00a0, B:42:0x00aa, B:43:0x00bb, B:45:0x00c1, B:47:0x00d5, B:49:0x00da, B:52:0x00e5, B:54:0x00ef, B:59:0x00fd, B:61:0x0107, B:66:0x0117, B:64:0x0110, B:57:0x00f7, B:34:0x0089, B:19:0x004b, B:12:0x002f), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0099 A[Catch: all -> 0x0123, TryCatch #0 {all -> 0x0123, blocks: (B:3:0x0005, B:5:0x0015, B:7:0x0019, B:9:0x0023, B:14:0x0039, B:16:0x0043, B:21:0x0051, B:23:0x005b, B:25:0x0066, B:27:0x0070, B:29:0x0077, B:31:0x0081, B:36:0x008f, B:38:0x0099, B:40:0x00a0, B:42:0x00aa, B:43:0x00bb, B:45:0x00c1, B:47:0x00d5, B:49:0x00da, B:52:0x00e5, B:54:0x00ef, B:59:0x00fd, B:61:0x0107, B:66:0x0117, B:64:0x0110, B:57:0x00f7, B:34:0x0089, B:19:0x004b, B:12:0x002f), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa A[Catch: all -> 0x0123, TryCatch #0 {all -> 0x0123, blocks: (B:3:0x0005, B:5:0x0015, B:7:0x0019, B:9:0x0023, B:14:0x0039, B:16:0x0043, B:21:0x0051, B:23:0x005b, B:25:0x0066, B:27:0x0070, B:29:0x0077, B:31:0x0081, B:36:0x008f, B:38:0x0099, B:40:0x00a0, B:42:0x00aa, B:43:0x00bb, B:45:0x00c1, B:47:0x00d5, B:49:0x00da, B:52:0x00e5, B:54:0x00ef, B:59:0x00fd, B:61:0x0107, B:66:0x0117, B:64:0x0110, B:57:0x00f7, B:34:0x0089, B:19:0x004b, B:12:0x002f), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ef A[Catch: all -> 0x0123, TryCatch #0 {all -> 0x0123, blocks: (B:3:0x0005, B:5:0x0015, B:7:0x0019, B:9:0x0023, B:14:0x0039, B:16:0x0043, B:21:0x0051, B:23:0x005b, B:25:0x0066, B:27:0x0070, B:29:0x0077, B:31:0x0081, B:36:0x008f, B:38:0x0099, B:40:0x00a0, B:42:0x00aa, B:43:0x00bb, B:45:0x00c1, B:47:0x00d5, B:49:0x00da, B:52:0x00e5, B:54:0x00ef, B:59:0x00fd, B:61:0x0107, B:66:0x0117, B:64:0x0110, B:57:0x00f7, B:34:0x0089, B:19:0x004b, B:12:0x002f), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0107 A[Catch: all -> 0x0123, TryCatch #0 {all -> 0x0123, blocks: (B:3:0x0005, B:5:0x0015, B:7:0x0019, B:9:0x0023, B:14:0x0039, B:16:0x0043, B:21:0x0051, B:23:0x005b, B:25:0x0066, B:27:0x0070, B:29:0x0077, B:31:0x0081, B:36:0x008f, B:38:0x0099, B:40:0x00a0, B:42:0x00aa, B:43:0x00bb, B:45:0x00c1, B:47:0x00d5, B:49:0x00da, B:52:0x00e5, B:54:0x00ef, B:59:0x00fd, B:61:0x0107, B:66:0x0117, B:64:0x0110, B:57:0x00f7, B:34:0x0089, B:19:0x004b, B:12:0x002f), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void k(com.xunmeng.el.v8.core.f r18, com.xunmeng.pinduoduo.lego.v8.core.c r19) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.m2function.z.k(com.xunmeng.el.v8.core.f, com.xunmeng.pinduoduo.lego.v8.core.c):void");
    }

    public static String p(com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        switch (ahVar.aF) {
            case 1:
                if (ahVar.aA) {
                    return "true";
                }
                return "false";
            case 2:
                return ahVar.aO();
            case 3:
                if (ahVar.aB % 1.0d == 0.0d) {
                    return String.valueOf((long) ahVar.aB);
                }
                return String.valueOf(ahVar.aB);
            case 4:
                return String.valueOf(ahVar.aC);
            case 5:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ahVar.aJ; i++) {
                    sb.append(p((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i]));
                    sb.append(",");
                }
                if (sb.length() > 1) {
                    sb.deleteCharAt(sb.length() - 1);
                }
                sb.insert(0, "[");
                sb.append("]");
                return sb.toString();
            case 6:
            case 9:
                return com.xunmeng.el.v8.c.a.f(ahVar, null).toString();
            case 7:
                return "undefined";
            case 8:
            default:
                return ahVar.toString();
            case 10:
                return "null";
            case 11:
                return ahVar.az.toString();
        }
    }

    public static void l(final com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 2) {
            M2Error.f(fVar, 6, "no enough args");
            return;
        }
        int bt = ar.n(0, fVar).bt();
        final com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(1, fVar));
        LePromise br = cVar.br(bt);
        if (br == null) {
            M2Error.f(fVar, 6, "bad lib: " + bt);
            return;
        }
        br.m(new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(fVar, aM) { // from class: com.xunmeng.pinduoduo.m2.m2function.aa
            private final com.xunmeng.el.v8.core.f b;
            private final com.xunmeng.pinduoduo.m2.core.ah c;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
            public void a(Object obj) {
                this.b.Q(this.c, new com.xunmeng.pinduoduo.m2.core.ah[]{com.xunmeng.pinduoduo.m2.core.ah.bn(), new com.xunmeng.pinduoduo.m2.core.ah((String) obj)});
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = fVar;
                this.c = aM;
            }
        }, new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(fVar, aM) { // from class: com.xunmeng.pinduoduo.m2.m2function.ab
            private final com.xunmeng.el.v8.core.f b;
            private final com.xunmeng.pinduoduo.m2.core.ah c;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
            public void a(Object obj) {
                this.b.Q(this.c, new com.xunmeng.pinduoduo.m2.core.ah[]{new com.xunmeng.pinduoduo.m2.core.ah((String) obj), com.xunmeng.pinduoduo.m2.core.ah.bn()});
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = fVar;
                this.c = aM;
            }
        });
        ar.k(fVar);
    }

    public static void q(com.xunmeng.el.v8.core.f fVar) {
        int m = ar.m(fVar);
        String str = com.pushsdk.a.d;
        for (int i = 0; i < m; i++) {
            str = str + " " + p(ar.n(i, fVar));
        }
        com.xunmeng.pinduoduo.lego.log.d.f("lego:", str);
        ar.k(fVar);
    }

    public static void a() {
    }
}
