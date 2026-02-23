package com.xunmeng.pinduoduo.ak;

import android.database.ContentObserver;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sa.e.c;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private final CopyOnWriteArrayList<InterfaceC0334a> e;
    private ContentObserver f;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.ak.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0334a {
        void b(boolean z);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f6180a = new a();
    }

    private boolean h() {
        if (!TextUtils.isEmpty(Build.BRAND)) {
            return Build.BRAND.toLowerCase().contains("nokia");
        }
        return false;
    }

    public void b(InterfaceC0334a interfaceC0334a) {
        if (this.f == null) {
            this.f = new ContentObserver(null) { // from class: com.xunmeng.pinduoduo.ak.a.1
                @Override // android.database.ContentObserver
                public void onChange(boolean z) {
                    super.onChange(z);
                    a.this.d(z);
                }
            };
            String g = g();
            com.xunmeng.pinduoduo.aop_defensor.b.a(c.a(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.notch.a_3"), Settings.Secure.getUriFor(g), true, this.f, "com.xunmeng.pinduoduo.notch.a_3");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074cp\u0005\u0007%s", "0", g);
        }
        if (!this.e.contains(interfaceC0334a)) {
            this.e.add(interfaceC0334a);
        }
    }

    public void c(InterfaceC0334a interfaceC0334a) {
        this.e.remove(interfaceC0334a);
    }

    public void d(boolean z) {
        Logger.logI("Pdd.DisplayNotchStatusListener", "notifyNotchStatusOnChange:" + z, "0");
        Iterator<InterfaceC0334a> it = this.e.iterator();
        while (it.hasNext()) {
            InterfaceC0334a next = it.next();
            if (next != null) {
                next.b(z);
            }
        }
    }

    private a() {
        this.e = new CopyOnWriteArrayList<>();
        this.f = null;
    }

    private String g() {
        if (RomOsUtil.a()) {
            return "display_notch_status";
        }
        if (h()) {
            return "notch_full_bezel";
        }
        return com.pushsdk.a.d;
    }

    public static a a() {
        return b.f6180a;
    }
}
