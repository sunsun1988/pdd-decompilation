package com.xunmeng.pinduoduo.threadpool;

import android.util.Log;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f22800a = File.separator + EditAndPublishJsService.LEGO_REQUEST_NAME_DATA + File.separator + EditAndPublishJsService.LEGO_REQUEST_NAME_DATA + File.separator + "com.xunmeng.pinduoduo/files/apm/thread_ab";
    private static volatile boolean d = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.threadpool.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0897a {

        /* renamed from: a  reason: collision with root package name */
        static final ConcurrentHashMap<String, Boolean> f22801a = d(a.f22800a + aw.h());
        static final ConcurrentHashMap<String, Boolean> b = new ConcurrentHashMap<>();

        static void c() {
            b.putAll(d(a.f22800a));
        }

        static ConcurrentHashMap<String, Boolean> d(String str) {
            String property;
            ConcurrentHashMap<String, Boolean> concurrentHashMap = new ConcurrentHashMap<>();
            File file = new File(str);
            if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                return concurrentHashMap;
            }
            Properties properties = new Properties();
            FileInputStream fileInputStream = null;
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        properties.load(fileInputStream2);
                        for (String str2 : properties.stringPropertyNames()) {
                            if (str2 != null && (property = properties.getProperty(str2)) != null) {
                                concurrentHashMap.put(str2, Boolean.valueOf(Boolean.parseBoolean(property)));
                            }
                        }
                        fileInputStream2.close();
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        try {
                            Log.e("TP.AbUtil", "initThreadAbMap", th);
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return concurrentHashMap;
                        } catch (Throwable th2) {
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e) {
                                    Log.e("TP.AbUtil", "initThreadAbMap", e);
                                }
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e2) {
                Log.e("TP.AbUtil", "initThreadAbMap", e2);
            }
            return concurrentHashMap;
        }
    }

    public static boolean b(String str, boolean z) {
        Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.g(C0897a.f22801a, str);
        if (bool != null) {
            return com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
        }
        return z;
    }

    private static void e() {
        if (!d && !ThreadPool.isMainThread()) {
            d = true;
            C0897a.c();
        }
    }

    public static Boolean c(String str) {
        e();
        return (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.g(C0897a.b, str);
    }
}
