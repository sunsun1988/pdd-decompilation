package com.xunmeng.pinduoduo.secure_interface;

import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static volatile a d;

    /* renamed from: a  reason: collision with root package name */
    b f20559a = new C0839a();

    public static void b(b bVar) {
        if (bVar != null) {
            e().f20559a = bVar;
        }
    }

    private static a e() {
        if (d == null) {
            synchronized (a.class) {
                if (d == null) {
                    d = new a();
                }
            }
        }
        return d;
    }

    private a() {
    }

    public static b c() {
        return e().f20559a;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.secure_interface.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static class C0839a implements b {
        @Override // com.xunmeng.pinduoduo.secure_interface.b
        public void a(MotionEvent motionEvent) {
        }

        C0839a() {
        }
    }
}
