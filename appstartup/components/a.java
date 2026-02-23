package com.xunmeng.pinduoduo.appstartup.components;

import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.h;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static InterfaceC0443a d = new InterfaceC0443a() { // from class: com.xunmeng.pinduoduo.appstartup.components.a.1
        @Override // com.xunmeng.pinduoduo.appstartup.components.a.InterfaceC0443a
        public void b(String str, String str2) {
            Log.d(str, str2);
        }

        @Override // com.xunmeng.pinduoduo.appstartup.components.a.InterfaceC0443a
        public void c(String str, String str2) {
            Log.i(str, str2);
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.appstartup.components.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0443a {
        void b(String str, String str2);

        void c(String str, String str2);
    }

    public static void b(String str, String str2, Object... objArr) {
        if (d != null) {
            if (objArr != null && objArr.length > 0) {
                str2 = h.h(str2, objArr);
            }
            d.b(str, str2);
        }
    }

    public static void c(String str, String str2, Object... objArr) {
        if (d != null) {
            if (objArr != null && objArr.length > 0) {
                str2 = h.h(str2, objArr);
            }
            d.c(str, str2);
        }
    }

    public static void a(InterfaceC0443a interfaceC0443a) {
        d = interfaceC0443a;
    }
}
