package com.xunmeng.pinduoduo.xlog_upload;

import android.text.TextUtils;
import com.xunmeng.core.a.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static volatile int f26254a = 10;
    private static volatile e k;
    private final ConcurrentHashMap<String, i> h = new ConcurrentHashMap<>();
    private final CopyOnWriteArraySet<i> i = new CopyOnWriteArraySet<>();
    private final a.InterfaceC0181a j = k.a();

    public synchronized void f() {
        if (this.j == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076d9", "0");
        } else if (this.i.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076fb", "0");
        } else {
            int i = 0;
            Iterator<i> it = this.i.iterator();
            while (it.hasNext()) {
                i next = it.next();
                if (next != null) {
                    XlogUploadManager.a(next);
                    i++;
                }
            }
            this.i.clear();
            Logger.logI("XlogUpload.Recorder", "retry " + i + " requests.", "0");
        }
    }

    public static e b() {
        if (k == null) {
            synchronized (e.class) {
                if (k == null) {
                    k = new e();
                }
            }
        }
        return k;
    }

    public void c(i iVar) {
        if (this.j == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076d9", "0");
            return;
        }
        String i = iVar.i();
        if (!TextUtils.isEmpty(i)) {
            l.J(this.h, i, iVar);
            a.InterfaceC0181a interfaceC0181a = this.j;
            interfaceC0181a.a("data-" + i, k.b().toJson(iVar));
        }
        Logger.logI("XlogUpload.Recorder", "recordTaskStart:" + i, "0");
    }

    public void d(String str, String str2) {
        if (this.j == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076d9", "0");
        } else if (TextUtils.isEmpty(str)) {
            Logger.logI("XlogUpload.Recorder", "recordPartEnd: illegal uuid：" + str, "0");
        } else {
            i iVar = (i) l.g(this.h, str);
            if (iVar != null) {
                iVar.t().add(str2);
                a.InterfaceC0181a interfaceC0181a = this.j;
                interfaceC0181a.a("data-" + str, iVar.c());
                Logger.logI("XlogUpload.Recorder", "recordPart:" + l.u(iVar.t()) + "/" + iVar.g().size(), "0");
                return;
            }
            Logger.logI("XlogUpload.Recorder", "not found request of :" + str, "0");
        }
    }

    public void e(String str) {
        if (this.j == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076d9", "0");
        } else if (TextUtils.isEmpty(str)) {
            Logger.logI("XlogUpload.Recorder", "recordPartEnd: illegal uuid：" + str, "0");
        } else {
            a.InterfaceC0181a interfaceC0181a = this.j;
            interfaceC0181a.e("data-" + str);
            this.i.remove(this.h.remove(str));
            Logger.logI("XlogUpload.Recorder", "recordTaskEnd: uuid:" + str, "0");
        }
    }

    public void g() {
        a.InterfaceC0181a interfaceC0181a = this.j;
        if (interfaceC0181a == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076d9", "0");
            return;
        }
        String[] j = interfaceC0181a.j();
        if (j == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        for (String str : j) {
            if (str.startsWith("data-")) {
                String b = this.j.b(str, com.pushsdk.a.d);
                if (TextUtils.isEmpty(b)) {
                    arrayList.add(str);
                } else {
                    i iVar = (i) k.b().fromJson(b, (Class<Object>) i.class);
                    if (currentTimeMillis - iVar.s() >= f26254a * 86400000) {
                        arrayList.add(str);
                    } else {
                        XlogUploadManager.a(iVar);
                        i++;
                    }
                }
            }
        }
        Iterator V = l.V(arrayList);
        while (V.hasNext()) {
            this.j.e((String) V.next());
        }
        Logger.logI("XlogUpload.Recorder", "init: retry " + i + " request", "0");
    }

    private e() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076d8", "0");
    }
}
