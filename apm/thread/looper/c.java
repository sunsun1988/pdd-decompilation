package com.xunmeng.pinduoduo.apm.thread.looper;

import android.text.TextUtils;
import android.util.Printer;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    public Printer c;

    /* renamed from: a  reason: collision with root package name */
    public String f6730a = com.pushsdk.a.d;
    private long f = -1;
    final com.xunmeng.pinduoduo.apm.thread.looper.a b = new com.xunmeng.pinduoduo.apm.thread.looper.a();
    public final Printer d = new a();
    private final Printer g = new Printer() { // from class: com.xunmeng.pinduoduo.apm.thread.looper.c.1
        @Override // android.util.Printer
        public void println(String str) {
            if (c.this.c != null) {
                c.this.c.println(str);
            }
            c.this.d.println(str);
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private class a implements Printer {
        private a() {
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (str.startsWith(">")) {
                    c.this.b.a();
                } else if (str.startsWith("<")) {
                    c.this.b.b();
                }
            }
        }
    }

    public Map<String, Long> e() {
        return this.b.c();
    }
}
