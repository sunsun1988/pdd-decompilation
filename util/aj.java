package com.xunmeng.pinduoduo.util;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Printer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class aj implements Printer {
    private static volatile aj d;
    private List<Printer> e = new ArrayList();

    public static aj a() {
        if (d != null) {
            return d;
        }
        synchronized (aj.class) {
            if (d != null) {
                return d;
            }
            d = new aj();
            return d;
        }
    }

    public void b(Printer printer) {
        synchronized (this.e) {
            if (this.e.isEmpty()) {
                Looper.getMainLooper().setMessageLogging(this);
            }
            this.e.add(printer);
        }
    }

    public void c(Printer printer) {
        synchronized (this.e) {
            this.e.remove(printer);
            if (this.e.isEmpty()) {
                Looper.getMainLooper().setMessageLogging(null);
            }
        }
    }

    private aj() {
    }

    @Override // android.util.Printer
    public void println(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!str.startsWith("<") && !str.startsWith(">")) {
            return;
        }
        synchronized (this.e) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.e);
            while (V.hasNext()) {
                ((Printer) V.next()).println(str);
            }
        }
    }
}
