package com.xunmeng.pinduoduo.app_widget.utils;

import android.app.Application;
import android.app.PddActivityThread;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.widget.RemoteViews;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    private static Field c;
    private static Class d;
    private static Method e;
    private static Object f;

    public static boolean b(RemoteViews remoteViews) {
        Class<?> cls;
        Class<?> cls2;
        boolean z;
        boolean z2;
        if (remoteViews == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kO", "0");
            return true;
        }
        boolean z3 = false;
        if (remoteViews.getLayoutId() != R.layout.app_widget_stub_layout) {
            return false;
        }
        try {
            Field declaredField = RemoteViews.class.getDeclaredField("mActions");
            declaredField.setAccessible(true);
            List list = (List) declaredField.get(remoteViews);
            if (list == null) {
                return false;
            }
            Class<?> cls3 = null;
            try {
                cls = Class.forName("android.widget.RemoteViews$SetOnClickResponse");
            } catch (Throwable unused) {
                cls = null;
            }
            try {
                cls2 = Class.forName("android.widget.RemoteViews$RemoteResponse");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            try {
                cls3 = Class.forName("android.widget.RemoteViews$SetOnClickPendingIntent");
            } catch (Throwable unused3) {
            }
            try {
                if (cls == null && cls3 == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072l6", "0");
                    return false;
                } else if (cls != null && cls2 == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072l7", "0");
                    return false;
                } else {
                    boolean z4 = false;
                    for (Object obj : list) {
                        try {
                            Logger.logI("RemoteViewsUtils", "action " + obj, "0");
                            if (cls != null && cls.isInstance(obj)) {
                                Logger.logI("RemoteViewsUtils", "SetOnClickResponse obj " + obj, "0");
                                if (obj != null) {
                                    Class<? super Object> superclass = cls.getSuperclass();
                                    if (superclass == null) {
                                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072lm", "0");
                                    } else {
                                        Field declaredField2 = superclass.getDeclaredField("viewId");
                                        declaredField2.setAccessible(true);
                                        int intValue = ((Integer) declaredField2.get(obj)).intValue();
                                        if (intValue == R.id.widget_root) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        Logger.logI("RemoteViewsUtils", "isSet R.id.widget_root " + z2, "0");
                                        Field declaredField3 = cls.getDeclaredField("mResponse");
                                        declaredField3.setAccessible(true);
                                        Object obj2 = declaredField3.get(obj);
                                        Field declaredField4 = cls2.getDeclaredField("mPendingIntent");
                                        declaredField4.setAccessible(true);
                                        PendingIntent pendingIntent = (PendingIntent) declaredField4.get(obj2);
                                        Logger.logI("RemoteViewsUtils", "setViewId " + intValue + " " + pendingIntent, "0");
                                        if (z2 && pendingIntent == null) {
                                            z4 = true;
                                        }
                                    }
                                }
                            } else if (cls3 != null && cls3.isInstance(obj)) {
                                Logger.logI("RemoteViewsUtils", "SetOnClickPendingIntent obj " + obj, "0");
                                if (obj != null) {
                                    Field declaredField5 = cls3.getSuperclass().getDeclaredField("viewId");
                                    declaredField5.setAccessible(true);
                                    int intValue2 = ((Integer) declaredField5.get(obj)).intValue();
                                    if (intValue2 == R.id.widget_root) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    Logger.logI("RemoteViewsUtils", "isSet R.id.widget_root " + z, "0");
                                    Field declaredField6 = cls3.getDeclaredField("pendingIntent");
                                    declaredField6.setAccessible(true);
                                    PendingIntent pendingIntent2 = (PendingIntent) declaredField6.get(obj);
                                    Logger.logI("RemoteViewsUtils", "setViewId " + intValue2 + " " + pendingIntent2, "0");
                                    if (z) {
                                        if (pendingIntent2 != null) {
                                        }
                                        z4 = true;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            z3 = z4;
                            Logger.w("RemoteViewsUtils", th);
                            return z3;
                        }
                    }
                    return z4;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            z3 = false;
        }
    }

    private static synchronized RemoteViews g(int i) {
        synchronized (f.class) {
            Application application = PddActivityThread.getApplication();
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(application);
            if (c == null) {
                Field declaredField = AppWidgetManager.class.getDeclaredField("mService");
                c = declaredField;
                declaredField.setAccessible(true);
            }
            if (f == null) {
                f = c.get(appWidgetManager);
            }
            if (f == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072kz", "0");
                return null;
            }
            if (d == null) {
                d = Class.forName("com.android.internal.appwidget.IAppWidgetService");
            }
            if (e == null) {
                e = d.getMethod("getAppWidgetViews", String.class, Integer.TYPE);
            }
            Object invoke = e.invoke(f, application.getPackageName(), Integer.valueOf(i));
            if (invoke instanceof RemoteViews) {
                return (RemoteViews) invoke;
            }
            Logger.logW("RemoteViewsUtils", "obj not remoteView " + invoke, "0");
            return null;
        }
    }

    public static RemoteViews a(String str) {
        Class<? extends AppWidgetProvider> b = com.xunmeng.pinduoduo.api_widget.d.b(str);
        if (b == null) {
            b = com.xunmeng.pinduoduo.app_widget.stub.e.a(str);
        }
        if (b == null) {
            Logger.logI("RemoteViewsUtils", "widgetId getClass failed " + str, "0");
            return null;
        }
        Application application = PddActivityThread.getApplication();
        int[] appWidgetIds = AppWidgetManager.getInstance(application).getAppWidgetIds(new ComponentName(application, b));
        if (appWidgetIds == null || appWidgetIds.length <= 0) {
            return null;
        }
        return g(com.xunmeng.pinduoduo.aop_defensor.l.b(appWidgetIds, 0));
    }
}
