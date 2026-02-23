package com.xunmeng.pinduoduo.arch.foundation.internal;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.WindowManager;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.arch.foundation.c;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import java.io.UnsupportedEncodingException;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class q implements com.xunmeng.pinduoduo.arch.foundation.b {
    private final com.xunmeng.pinduoduo.arch.foundation.a i;
    private final com.xunmeng.pinduoduo.arch.foundation.a.e<Pair<String, String>> j;
    private final c.b k;

    private static String l(String str) {
        try {
            return com.xunmeng.pinduoduo.aop_defensor.r.d(str, "utf-8");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public /* synthetic */ Pair h(String str) {
        return Pair.create("PDD-X-INFO", "deviceId=" + l(this.i.a()) + "&appId=" + str + "&model=" + l(c()) + "&brand=" + l(d()) + "&platform=" + a() + "&osVersion=" + l(b()) + "&osVersionCode=" + Build.VERSION.SDK_INT + "&channel=" + l(this.i.k()) + "&network=" + g() + "&operator=" + l(f()) + "&buildNo=" + this.i.f() + "&version=" + l(this.i.e()) + "&subType=" + l(this.i.c()) + "&internalNo=" + Long.toString(this.i.d()) + "&screen=" + e());
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.b
    public String e() {
        Display defaultDisplay = ((WindowManager) this.i.g("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            com.xunmeng.pinduoduo.aop_defensor.d.e(defaultDisplay, displayMetrics);
            return displayMetrics.widthPixels + LivePlayUrlEntity.PLUS_SIGN + displayMetrics.heightPixels;
        }
        return EBizType.UNKNOWN_BIZCODE;
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.b
    public String f() {
        String str;
        try {
            str = ((TelephonyManager) this.i.g("phone")).getSimOperator();
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            return EBizType.UNKNOWN_BIZCODE;
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.b
    public String g() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.i.g("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type != 1) {
                        return String.valueOf(activeNetworkInfo.getTypeName()).toLowerCase();
                    }
                    return "wifi";
                }
                return "cellular";
            }
            return "none";
        } catch (Exception unused) {
            return "none";
        }
    }

    public q(com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.arch.foundation.a> eVar, c.b bVar) {
        final String e;
        com.xunmeng.pinduoduo.arch.foundation.a aVar = eVar.get();
        this.i = aVar;
        this.k = bVar;
        if (TextUtils.isEmpty(bVar.e())) {
            e = aVar.b();
        } else {
            e = bVar.e();
        }
        this.j = new com.xunmeng.pinduoduo.arch.foundation.a.e(this, e) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.r

            /* renamed from: a  reason: collision with root package name */
            private final q f8323a;
            private final String b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            public Object get() {
                return this.f8323a.h(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8323a = this;
                this.b = e;
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.b
    public String a() {
        return "Android";
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.b
    public String b() {
        return Build.VERSION.RELEASE;
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.b
    public String c() {
        return Build.MODEL;
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.b
    public String d() {
        return Build.BRAND;
    }
}
