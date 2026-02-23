package com.xunmeng.pinduoduo.basekit.util;

import android.os.Build;
import android.os.Environment;
import android.os.PddSystemProperties;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotRomOsUtil;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    private final ab d;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static class a implements ab {
        private static volatile Map<String, String> c = new ConcurrentHashMap();
        private Properties d;

        private Properties e() {
            FileInputStream fileInputStream;
            Exception e;
            Properties properties = this.d;
            if (properties == null) {
                properties = new Properties();
                FileInputStream fileInputStream2 = null;
                try {
                    try {
                        fileInputStream = new FileInputStream(new File(Environment.getRootDirectory(), "build.prop"));
                    } catch (Exception e2) {
                        fileInputStream = null;
                        e = e2;
                    } catch (Throwable th) {
                        th = th;
                        com.aimi.android.common.util.g.d(fileInputStream2);
                        throw th;
                    }
                    try {
                        properties.load(fileInputStream);
                    } catch (Exception e3) {
                        e = e3;
                        Logger.e("getProperties", e);
                        com.aimi.android.common.util.g.d(fileInputStream);
                        this.d = properties;
                        return properties;
                    }
                    com.aimi.android.common.util.g.d(fileInputStream);
                    this.d = properties;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    com.aimi.android.common.util.g.d(fileInputStream2);
                    throw th;
                }
            }
            return properties;
        }

        private void f() {
            if (c.isEmpty()) {
                synchronized (a.class) {
                    if (c.isEmpty()) {
                        g();
                    }
                }
            }
        }

        private String h(String str) {
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(c, str);
        }

        private a() {
            f();
        }

        private void g() {
            Properties e = e();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(Arrays.asList(BotRomOsUtil.KEY_VERSION_MIUI, "ro.build.version.emui", BotRomOsUtil.KEY_VERSION_OPPO, "ro.build.version.oplusrom", BotRomOsUtil.KEY_VERSION_SMARTISAN, BotRomOsUtil.KEY_VERSION_VIVO, "ro.miui.ui.version.code", "ro.miui.internal.storage", "ro.build.version.incremental"));
            while (V.hasNext()) {
                String str = (String) V.next();
                String property = e.getProperty(str);
                if (TextUtils.equals("ro.build.version.emui", str) && property == null) {
                    property = PddSystemProperties.get(str, null);
                }
                if (property != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(c, str, property);
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.util.ab
        public String a(String str) {
            String h = h(str);
            if (h == null) {
                return e().getProperty(str);
            }
            return h;
        }

        @Override // com.xunmeng.pinduoduo.basekit.util.ab
        public String b(String str, String str2) {
            String h = h(str);
            if (h == null) {
                return e().getProperty(str, str2);
            }
            return h;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static class b implements ab {
        @Override // com.xunmeng.pinduoduo.basekit.util.ab
        public String a(String str) {
            return PddSystemProperties.get(str);
        }

        @Override // com.xunmeng.pinduoduo.basekit.util.ab
        public String b(String str, String str2) {
            return PddSystemProperties.get(str, str2);
        }

        private b() {
        }
    }

    public static e a() {
        return new e();
    }

    public String b(String str) {
        return this.d.a(str);
    }

    public String c(String str, String str2) {
        return this.d.b(str, str2);
    }

    private e() {
        ab bVar;
        if (Build.VERSION.SDK_INT < 26) {
            bVar = new a();
        } else {
            bVar = new b();
        }
        this.d = bVar;
    }
}
