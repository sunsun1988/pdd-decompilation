package com.xunmeng.pinduoduo.m2.m2function;

import android.content.Context;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q {
    public static void a(final com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.utils.k.y(cVar, 665);
        final String aO = ar.n(0, fVar).aO();
        final Context bI = cVar.bI();
        final com.xunmeng.pinduoduo.m2.core.ah n = ar.n(1, fVar);
        final com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(2, fVar));
        com.xunmeng.pinduoduo.lego.a.a(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.q.1
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                com.xunmeng.pinduoduo.m2.core.ah ahVar;
                if (com.xunmeng.pinduoduo.m2.core.ah.this.aF == 6 && (ahVar = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(com.xunmeng.pinduoduo.m2.core.ah.this.aQ(), "recursive")) != null) {
                    z = ahVar.bq();
                } else {
                    z = true;
                }
                String str = aO;
                String str2 = "/";
                if (str != null && str.startsWith("/")) {
                    str2 = com.pushsdk.a.d;
                }
                Context context = bI;
                final String a2 = com.xunmeng.el.v8.function.h.a(context, "legoV8" + str2 + aO, z);
                com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.q.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (a2.equals(com.pushsdk.a.d)) {
                                ArrayList arrayList = new ArrayList();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("code", -1);
                                jSONObject.put("stack", "mkdir error");
                                arrayList.add(com.xunmeng.el.v8.c.a.d(jSONObject));
                                fVar.Q(aM, new com.xunmeng.pinduoduo.m2.core.ah[]{com.xunmeng.el.v8.c.a.e(arrayList)});
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(Parser.Node.undefinedNode());
                                fVar.Q(aM, new com.xunmeng.pinduoduo.m2.core.ah[]{com.xunmeng.el.v8.c.a.e(arrayList2)});
                            }
                        } catch (Exception e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                    }
                });
            }
        });
        ar.k(fVar);
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.utils.k.y(cVar, 666);
        com.xunmeng.el.v8.function.f.m(fVar, cVar);
    }

    public static void c(final com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.utils.k.y(cVar, 667);
        final Context bI = cVar.bI();
        final String aO = ar.n(0, fVar).aO();
        final com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(1, fVar));
        com.xunmeng.pinduoduo.lego.a.a(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.q.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String a2 = com.xunmeng.el.v8.function.h.a(bI, "legoV8", true);
                    String str = aO;
                    String str2 = "/";
                    if (str != null && str.startsWith("/")) {
                        str2 = com.pushsdk.a.d;
                    }
                    FileInputStream fileInputStream = new FileInputStream(new File(a2 + str2 + aO));
                    byte[] bArr = new byte[fileInputStream.available()];
                    fileInputStream.read(bArr);
                    final String str3 = new String(bArr, "UTF-8");
                    fileInputStream.close();
                    com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.q.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                fVar.Q(aM, new com.xunmeng.pinduoduo.m2.core.ah[]{com.xunmeng.pinduoduo.m2.core.ah.bk(), new com.xunmeng.pinduoduo.m2.core.ah(str3)});
                            } catch (Exception e) {
                                ThrowableExtension.printStackTrace(e);
                            }
                        }
                    });
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                    com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.q.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ArrayList arrayList = new ArrayList();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("code", -1);
                                jSONObject.put("stack", e.getMessage());
                                arrayList.add(com.xunmeng.el.v8.c.a.d(jSONObject));
                                arrayList.add(Parser.Node.undefinedNode());
                                fVar.Q(aM, new com.xunmeng.pinduoduo.m2.core.ah[]{com.xunmeng.el.v8.c.a.e(arrayList)});
                            } catch (Exception e2) {
                                ThrowableExtension.printStackTrace(e2);
                            }
                        }
                    });
                }
            }
        });
        ar.k(fVar);
    }

    public static void d(final com.xunmeng.el.v8.core.f fVar, final com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.utils.k.y(cVar, 668);
        final Context bI = cVar.bI();
        final String aO = ar.n(0, fVar).aO();
        final String aO2 = ar.n(1, fVar).aO();
        final com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(2, fVar));
        com.xunmeng.pinduoduo.lego.a.a(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.q.3
            @Override // java.lang.Runnable
            public void run() {
                int i;
                String str;
                String str2;
                String str3;
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        try {
                            String a2 = com.xunmeng.el.v8.function.h.a(bI, "legoV8/", true);
                            if (aO.contains("/")) {
                                String str4 = aO;
                                str = str4.substring(0, str4.lastIndexOf("/"));
                            } else {
                                str = com.pushsdk.a.d;
                            }
                            if (aO.contains("/")) {
                                String str5 = aO;
                                str2 = str5.substring(str5.lastIndexOf("/"), aO.length());
                            } else {
                                str2 = aO;
                            }
                            str3 = a2 + str;
                        } catch (IOException e) {
                            ThrowableExtension.printStackTrace(e);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                    if (!new File(str3).exists()) {
                        ar.f(false, fVar);
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            return;
                        } catch (IOException e3) {
                            ThrowableExtension.printStackTrace(e3);
                            return;
                        }
                    }
                    FileOutputStream fileOutputStream2 = new FileOutputStream(new File(str3 + str2));
                    try {
                        for (byte b : aO2.getBytes("UTF-8")) {
                            fileOutputStream2.write(b);
                        }
                        com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.q.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(Parser.Node.undefinedNode());
                                    fVar.Q(aM, new com.xunmeng.pinduoduo.m2.core.ah[]{com.xunmeng.el.v8.c.a.e(arrayList)});
                                } catch (Exception e4) {
                                    ThrowableExtension.printStackTrace(e4);
                                }
                            }
                        });
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                    } catch (Exception e4) {
                        fileOutputStream = fileOutputStream2;
                        e = e4;
                        cVar.bw().e("Lego.Functions", "writeFile fail", e);
                        com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.q.3.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    ArrayList arrayList = new ArrayList();
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("code", -1);
                                    jSONObject.put("stack", e.getMessage());
                                    arrayList.add(com.xunmeng.el.v8.c.a.d(jSONObject));
                                    fVar.Q(aM, new com.xunmeng.pinduoduo.m2.core.ah[]{com.xunmeng.el.v8.c.a.e(arrayList)});
                                } catch (Exception e5) {
                                    ThrowableExtension.printStackTrace(e5);
                                }
                            }
                        });
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Throwable th) {
                        fileOutputStream = fileOutputStream2;
                        th = th;
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            ThrowableExtension.printStackTrace(e5);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        });
        ar.k(fVar);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.utils.k.y(cVar, 669);
        com.xunmeng.el.v8.function.f.o(fVar, cVar);
    }

    public static void f(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.utils.k.y(cVar, 670);
        Context bI = cVar.bI();
        String aO = ar.n(0, fVar).aO();
        if (com.xunmeng.pinduoduo.aop_defensor.l.G(new File(com.xunmeng.el.v8.function.h.a(bI, "legoV8", true) + "/" + aO))) {
            ar.f(true, fVar);
        } else {
            ar.f(false, fVar);
        }
    }

    public static void g(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.utils.k.y(cVar, 691);
        com.xunmeng.el.v8.function.f.q(fVar, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(com.xunmeng.el.v8.core.f r8, com.xunmeng.pinduoduo.lego.v8.core.c r9) {
        /*
            r0 = 692(0x2b4, float:9.7E-43)
            com.xunmeng.pinduoduo.lego.v8.utils.k.y(r9, r0)
            r0 = 0
            com.xunmeng.pinduoduo.m2.core.ah r1 = com.xunmeng.pinduoduo.m2.core.ar.n(r0, r8)
            java.lang.String r1 = r1.aO()
            android.content.Context r9 = r9.bI()
            int r2 = com.xunmeng.pinduoduo.m2.core.ar.m(r8)
            r3 = 1
            r4 = 2
            if (r2 != r4) goto L36
            com.xunmeng.pinduoduo.m2.core.ah r2 = com.xunmeng.pinduoduo.m2.core.ar.n(r3, r8)
            int r4 = r2.aF
            r5 = 6
            if (r4 != r5) goto L36
            java.util.Map r2 = r2.aQ()
            java.lang.String r4 = "recursive"
            java.lang.Object r2 = com.xunmeng.pinduoduo.aop_defensor.l.h(r2, r4)
            com.xunmeng.pinduoduo.m2.core.ah r2 = (com.xunmeng.pinduoduo.m2.core.ah) r2
            if (r2 == 0) goto L36
            boolean r2 = r2.bq()
            goto L37
        L36:
            r2 = 1
        L37:
            java.lang.String r4 = ""
            java.lang.String r5 = "/"
            if (r1 == 0) goto L44
            boolean r6 = r1.startsWith(r5)
            if (r6 == 0) goto L44
            r5 = r4
        L44:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "legoV8"
            r6.append(r7)
            r6.append(r5)
            r6.append(r1)
            java.lang.String r1 = r6.toString()
            java.lang.String r9 = com.xunmeng.el.v8.function.h.a(r9, r1, r2)
            boolean r9 = com.xunmeng.pinduoduo.aop_defensor.l.R(r9, r4)
            if (r9 == 0) goto L66
            com.xunmeng.pinduoduo.m2.core.ar.f(r0, r8)
            goto L69
        L66:
            com.xunmeng.pinduoduo.m2.core.ar.f(r3, r8)
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.m2function.q.h(com.xunmeng.el.v8.core.f, com.xunmeng.pinduoduo.lego.v8.core.c):void");
    }

    public static void i(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.utils.k.y(cVar, 693);
        Context bI = cVar.bI();
        String aO = ar.n(0, fVar).aO();
        try {
            String a2 = com.xunmeng.el.v8.function.h.a(bI, "legoV8", true);
            String str = "/";
            if (aO != null && aO.startsWith("/")) {
                str = com.pushsdk.a.d;
            }
            FileInputStream fileInputStream = new FileInputStream(new File(a2 + str + aO));
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            String str2 = new String(bArr, "UTF-8");
            fileInputStream.close();
            ar.e(str2, fVar);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            ar.e(com.pushsdk.a.d, fVar);
        }
    }

    public static void j(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String str;
        String str2;
        com.xunmeng.pinduoduo.lego.v8.utils.k.y(cVar, 694);
        Context bI = cVar.bI();
        String aO = ar.n(0, fVar).aO();
        String aO2 = ar.n(1, fVar).aO();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    String a2 = com.xunmeng.el.v8.function.h.a(bI, "legoV8/", true);
                    if (aO.contains("/")) {
                        str = aO.substring(0, aO.lastIndexOf("/"));
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    if (aO.contains("/")) {
                        aO = aO.substring(aO.lastIndexOf("/"), aO.length());
                    }
                    str2 = a2 + str;
                } catch (Exception unused) {
                }
                if (!new File(str2).exists()) {
                    ar.f(false, fVar);
                    return;
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(str2 + aO));
                try {
                    for (byte b : aO2.getBytes("UTF-8")) {
                        fileOutputStream2.write(b);
                    }
                    ar.f(true, fVar);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (Exception unused2) {
                    fileOutputStream = fileOutputStream2;
                    ar.f(false, fVar);
                    if (fileOutputStream != null) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (IOException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                ThrowableExtension.printStackTrace(e2);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void k(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.utils.k.y(cVar, 695);
        com.xunmeng.el.v8.function.f.s(fVar, cVar);
    }

    public static void l(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.utils.k.y(cVar, 954);
        ar.f(com.xunmeng.pinduoduo.lego.dependency.a.g().W(ar.n(0, fVar).aO()), fVar);
    }
}
