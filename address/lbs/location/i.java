package com.xunmeng.pinduoduo.address.lbs.location;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.common.track.a;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {
    private static i f;

    /* renamed from: a  reason: collision with root package name */
    public boolean f6156a;
    public volatile boolean b;
    private final boolean g = com.xunmeng.pinduoduo.address.lbs.h.G();
    public final BroadcastReceiver c = new BroadcastReceiver() { // from class: com.xunmeng.pinduoduo.address.lbs.location.i_1$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean b = com.xunmeng.pinduoduo.address.lbs.d.b(context);
            if (b != i.this.f6156a) {
                i.this.f6156a = b;
                Message0 message0 = new Message0("location_service_status_notification");
                message0.put("location_service_enable", Boolean.valueOf(i.this.f6156a));
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("location_service_enable", i.this.f6156a);
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                MessageCenter.getInstance().send(message0);
                AMNotification.get().broadcast("location_service_status_notification", jSONObject);
            }
        }
    };

    public static i d() {
        if (f == null) {
            f = new i();
        }
        return f;
    }

    public void e(String str) {
        Logger.logI("Pdd.LocationServiceManager", "registerLocationServiceReceiver.scene = " + str + ", register: " + this.b, "0");
        if (!this.g) {
            return;
        }
        h(str, true);
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            Context context = NewBaseApplication.getContext();
            this.f6156a = com.xunmeng.pinduoduo.address.lbs.d.b(context);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.location.PROVIDERS_CHANGED");
            try {
                context.registerReceiver(this.c, intentFilter);
            } catch (Exception e) {
                Logger.logI("Pdd.LocationServiceManager", Log.getStackTraceString(e), "0");
            }
        }
    }

    private void h(String str, boolean z) {
        int i;
        if (com.xunmeng.pinduoduo.address.lbs.h.I()) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, str);
            a.C0599a b = com.xunmeng.pinduoduo.common.track.a.a().e(30098).b(true);
            if (z) {
                i = 500;
            } else {
                i = 501;
            }
            a.C0599a g = b.d(i).g(hashMap);
            if (g != null) {
                g.l();
            }
        }
    }
}
