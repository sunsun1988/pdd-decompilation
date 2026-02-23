package com.xunmeng.pinduoduo.msmr;

import android.content.Context;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import com.xunmeng.pinduoduo.aop_defensor.b;
import com.xunmeng.pinduoduo.sa.e.c;
import com.xunmeng.pinduoduo.secure.EU;
import com.xunmeng.pinduoduo.secure.SecureNative;
import com.xunmeng.pinduoduo.secure.ak;
import com.xunmeng.pinduoduo.secure.g;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static a e;
    private volatile boolean f = false;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.msmr.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0741a {
        void a(String str);
    }

    public static a a() {
        a aVar;
        a aVar2 = e;
        if (aVar2 == null) {
            synchronized (g.class) {
                if (e == null) {
                    e = new a();
                }
                aVar = e;
            }
            return aVar;
        }
        return aVar2;
    }

    public void b(final Context context, final String str, final InterfaceC0741a interfaceC0741a) {
        Uri uriFor;
        try {
            if (!str.isEmpty() && (uriFor = Settings.System.getUriFor(str)) != null) {
                b.a(c.a(context, "com.xunmeng.pinduoduo.msmr.a_2"), uriFor, false, new ContentObserver(HandlerBuilder.shareHandler(ThreadBiz.SECURE).getOriginHandler()) { // from class: com.xunmeng.pinduoduo.msmr.a.1
                    @Override // android.database.ContentObserver
                    public void onChange(boolean z) {
                        try {
                            super.onChange(z);
                            int i = Settings.System.getInt(c.a(context, "com.xunmeng.pinduoduo.msmr.a_2$1"), str, -1);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(str, String.valueOf(i));
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("page", ak.c());
                            jSONObject2.put("prop", jSONObject);
                            jSONObject2.put("into_type", "2");
                            interfaceC0741a.a(jSONObject2.toString());
                        } catch (Throwable unused) {
                        }
                    }
                }, "com.xunmeng.pinduoduo.msmr.a_2");
            }
        } catch (Throwable unused) {
        }
    }

    public void d(Context context, InterfaceC0741a interfaceC0741a) {
        if (context == null || interfaceC0741a == null || this.f) {
            return;
        }
        try {
            MReceiver mReceiver = new MReceiver();
            mReceiver.a(interfaceC0741a);
            IntentFilter intentFilter = new IntentFilter();
            c(intentFilter, EU.emptyAction1);
            c(intentFilter, EU.emptyAction2);
            c(intentFilter, EU.emptyAction3);
            context.registerReceiver(mReceiver, intentFilter);
            b(context, EU.emptyUri1, interfaceC0741a);
            b(context, EU.emptyUri2, interfaceC0741a);
            b(context, EU.emptyUri3, interfaceC0741a);
        } catch (Throwable unused) {
        }
        this.f = true;
    }

    public a() {
        try {
            SecureNative.itst();
        } catch (Throwable unused) {
        }
    }

    public void c(IntentFilter intentFilter, String str) {
        if (!str.isEmpty()) {
            intentFilter.addAction(str);
        }
    }
}
