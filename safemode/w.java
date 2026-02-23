package com.xunmeng.pinduoduo.safemode;

import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class w {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(final String str, final String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            HashSet hashSet = new HashSet();
            hashSet.add("java.util.concurrent.TimeoutException");
            hashSet.add("android.app.RemoteServiceException");
            hashSet.add("android.os.DeadObjectException");
            hashSet.add("android.os.DeadSystemException");
            hashSet.add("android.content.res.Resources$NotFoundException");
            hashSet.add("java.lang.SecurityException");
            hashSet.add("java.lang.OutOfMemoryError");
            hashSet.add("java.lang.NoSuchMethodError");
            hashSet.add("java.lang.NoSuchFieldError");
            hashSet.add("java.lang.ClassNotFoundException");
            hashSet.add("java.lang.VerifyError");
            if (!RomOsUtil.d() || Build.VERSION.SDK_INT != 27) {
                hashSet.add("java.lang.NoClassDefFoundError");
            }
            hashSet.add("android.database.sqlite.SQLiteDatabaseLockedException");
            hashSet.add("android.database.sqlite.SQLiteDiskIOException");
            hashSet.add("android.content.ActivityNotFoundException");
            hashSet.add("android.view.InflateException");
            hashSet.add("java.lang.IncompatibleClassChangeError");
            hashSet.add("java.util.ConcurrentModificationException");
            if (Build.VERSION.SDK_INT < 21) {
                hashSet.add("xmg.mobilebase.kenit.loader.KenitRuntimeException");
            }
            HashSet hashSet2 = new HashSet();
            hashSet2.add("com.xunmeng");
            hashSet2.add("com.aimi");
            hashSet2.add("xmg.mobilebase");
            hashSet2.add("meco");
            hashSet2.add("com.bumptech");
            hashSet2.add("com.tencent");
            hashSet2.add("com.google.gson");
            hashSet2.add("com.google.protobuf");
            hashSet2.add("com.airbnb");
            hashSet2.add("okhttp");
            hashSet2.add("com.alipay");
            hashSet2.add("com.alibaba");
            hashSet2.add("com.facebook");
            if (hashSet.contains(str)) {
                Logger.logE("PDD.SafeModeCrash", "ignoreJavaCrash  " + str, "0");
                ac.a(new Runnable(str, str2) { // from class: com.xunmeng.pinduoduo.safemode.x

                    /* renamed from: a  reason: collision with root package name */
                    private final String f20098a;
                    private final String b;

                    @Override // java.lang.Runnable
                    public void run() {
                        ab.j(this.f20098a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20098a = str;
                        this.b = str2;
                    }
                });
                return true;
            }
            Iterator it = hashSet2.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (!TextUtils.isEmpty(str3) && str2.contains(str3)) {
                    ac.a(new Runnable(str2) { // from class: com.xunmeng.pinduoduo.safemode.y

                        /* renamed from: a  reason: collision with root package name */
                        private final String f20099a;

                        @Override // java.lang.Runnable
                        public void run() {
                            ab.p(this.f20099a, true);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f20099a = str2;
                        }
                    });
                    return false;
                }
            }
            ac.a(new Runnable(str2) { // from class: com.xunmeng.pinduoduo.safemode.z

                /* renamed from: a  reason: collision with root package name */
                private final String f20100a;

                @Override // java.lang.Runnable
                public void run() {
                    ab.p(this.f20100a, false);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20100a = str2;
                }
            });
        }
        return true;
    }
}
