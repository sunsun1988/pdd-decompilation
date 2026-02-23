package com.xunmeng.pinduoduo.popup.container;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q {
    private WeakReference<Activity> b;
    private String c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        Activity activity = this.b.get();
        if (activity == null ? qVar.b.get() != null : !activity.equals(qVar.b.get())) {
            return false;
        }
        String str = this.c;
        String str2 = qVar.c;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2);
        }
        return str2 == null;
    }

    public boolean a(Activity activity) {
        if (this.b.get() == activity) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        Activity activity = this.b.get();
        int i2 = 0;
        if (activity != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.q(activity);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str = this.c;
        if (str != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        }
        return i3 + i2;
    }

    public q(Activity activity, String str) {
        this.b = new WeakReference<>(activity);
        this.c = str;
    }
}
