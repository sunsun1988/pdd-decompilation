package com.xunmeng.pinduoduo.secure;

import android.app.ActivityManager;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.secure.d.d;
import com.xunmeng.pinduoduo.secure.d.e;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ab {

    /* renamed from: a  reason: collision with root package name */
    public static a f20514a = new a() { // from class: com.xunmeng.pinduoduo.secure.ab.1
        @Override // com.xunmeng.pinduoduo.secure.ab.a
        public boolean d() {
            ActivityManager activityManager = (ActivityManager) com.xunmeng.pinduoduo.aop_defensor.l.P(NewBaseApplication.getContext(), "activity");
            if (activityManager == null) {
                return false;
            }
            String F = com.xunmeng.pinduoduo.aop_defensor.l.F(NewBaseApplication.getContext());
            List<ActivityManager.RunningAppProcessInfo> list = null;
            try {
                list = activityManager.getRunningAppProcesses();
            } catch (Exception unused) {
            }
            if (list != null && !list.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) V.next();
                    if (TextUtils.equals(runningAppProcessInfo.processName, F) && runningAppProcessInfo.importance == 100) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.secure.ab.a
        public boolean c(String str, boolean z) {
            return z;
        }

        @Override // com.xunmeng.pinduoduo.secure.ab.a
        public boolean e(String str, String str2) {
            return false;
        }

        @Override // com.xunmeng.pinduoduo.secure.ab.a
        public boolean a() {
            return false;
        }

        @Override // com.xunmeng.pinduoduo.secure.ab.a
        public String g() {
            return null;
        }

        @Override // com.xunmeng.pinduoduo.secure.ab.a
        public boolean h() {
            return false;
        }

        @Override // com.xunmeng.pinduoduo.secure.ab.a
        public Object b(String str) {
            return null;
        }

        @Override // com.xunmeng.pinduoduo.secure.ab.a
        public int f(String str) {
            return 0;
        }
    };
    private static boolean f = false;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        boolean a();

        Object b(String str);

        boolean c(String str, boolean z);

        boolean d();

        boolean e(String str, String str2);

        int f(String str);

        String g();

        boolean h();
    }

    public static void b(a aVar) {
        f20514a = aVar;
        f = true;
    }

    public static void e(List<String> list) {
        o.b(list);
        try {
            SecureNative.sb(list);
        } catch (Throwable unused) {
        }
    }

    public static void c(e.a aVar) {
        com.xunmeng.pinduoduo.secure.d.e.a(aVar);
    }

    public static void d(d.a aVar) {
        com.xunmeng.pinduoduo.secure.d.d.a(aVar);
    }
}
