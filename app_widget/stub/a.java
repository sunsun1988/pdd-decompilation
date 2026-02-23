package com.xunmeng.pinduoduo.app_widget.stub;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.aimi.android.common.util.g;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_widget.stub.entity.StubItemData;
import com.xunmeng.pinduoduo.app_widget.stub.entity.TemplateDataWidget;
import com.xunmeng.pinduoduo.app_widget.stub.entity.TemplateEntity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.resident_notification.view_parser.TemplateAttributes;
import com.xunmeng.pinduoduo.resident_notification.view_parser.TemplateData;
import com.xunmeng.pinduoduo.resident_notification.view_parser.TemplateDownloadManager;
import com.xunmeng.pinduoduo.resident_notification.view_parser.TemplateStyle;
import com.xunmeng.pinduoduo.resident_notification.view_parser.k;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f8037a = new Object();
    public static final Map<String, InterfaceC0439a> b = new HashMap();
    private static final Object g = new Object();
    private static final Map<String, Object> h = new HashMap();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_widget.stub.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0439a {
        void a(Bitmap bitmap, TemplateDataWidget templateDataWidget);

        void b();
    }

    public static void e(String str) {
        Logger.logI("BitmapMaker", "clearRefresh " + str, "0");
        synchronized (f8037a) {
            b.remove(str);
        }
        synchronized (g) {
            h.remove(str);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072jT", "0");
    }

    public static void f(final String str, final TemplateEntity templateEntity, final InterfaceC0439a interfaceC0439a) {
        Logger.logI("BitmapMaker", "getBitmap result " + interfaceC0439a + " template " + templateEntity + " sessionId " + str, "0");
        if (interfaceC0439a == null) {
            return;
        }
        if (templateEntity != null && !TextUtils.isEmpty(templateEntity.getUrl())) {
            synchronized (f8037a) {
                l.I(b, str, interfaceC0439a);
            }
            Logger.logI("BitmapMaker", "getBitmap put " + str, "0");
            ThreadPool.getInstance().ioTask(ThreadBiz.CS, "BitmapMaker#getBitmap", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.stub.a.1
                @Override // java.lang.Runnable
                public void run() {
                    TemplateStyle style;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072jN", "0");
                    String layoutFileFromCache = TemplateDownloadManager.getInstance().getLayoutFileFromCache(TemplateEntity.this.getUrl());
                    if (TextUtils.isEmpty(layoutFileFromCache)) {
                        layoutFileFromCache = TemplateDownloadManager.getInstance().getLayoutFileFromServer(TemplateEntity.this.getUrl());
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072jO", "0");
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072jP", "0");
                    }
                    Logger.logI("BitmapMaker", "templatePath " + layoutFileFromCache, "0");
                    if (TextUtils.isEmpty(layoutFileFromCache)) {
                        synchronized (a.f8037a) {
                            if (l.h(a.b, str) == interfaceC0439a) {
                                a.b.remove(str);
                            }
                        }
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("BitmapMaker#getBitmap", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.stub.a.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072jL", "0");
                                interfaceC0439a.b();
                            }
                        });
                        return;
                    }
                    String f = g.f(new File(layoutFileFromCache));
                    TemplateData templateData = (TemplateData) JSONFormatUtils.fromJson(f, TemplateData.class);
                    final TemplateDataWidget templateDataWidget = (TemplateDataWidget) JSONFormatUtils.fromJson(f, TemplateDataWidget.class);
                    if (templateData != null && templateData.getAttributes() != null && templateData.getElements() != null && l.u(templateData.getElements()) > 0) {
                        TemplateAttributes attributes = templateData.getAttributes();
                        if (attributes != null && (style = attributes.getStyle()) != null) {
                            final Bitmap a2 = k.a(templateData.getElements(), TemplateEntity.this.getParams(), style, false);
                            synchronized (a.f8037a) {
                                if (l.h(a.b, str) == interfaceC0439a) {
                                    a.b.remove(str);
                                    Logger.logI("BitmapMaker", "getBitmap " + str, "0");
                                    ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("BitmapMaker#getBitmap", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.stub.a.1.4
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (a2 != null) {
                                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072k6", "0");
                                                interfaceC0439a.a(a2, templateDataWidget);
                                                return;
                                            }
                                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072k7", "0");
                                            interfaceC0439a.b();
                                        }
                                    });
                                    return;
                                }
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072jQ", "0");
                                return;
                            }
                        }
                        synchronized (a.f8037a) {
                            if (l.h(a.b, str) == interfaceC0439a) {
                                a.b.remove(str);
                            }
                        }
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("BitmapMaker#getBitmap", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.stub.a.1.3
                            @Override // java.lang.Runnable
                            public void run() {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072jD", "0");
                                interfaceC0439a.b();
                            }
                        });
                        return;
                    }
                    synchronized (a.f8037a) {
                        if (l.h(a.b, str) == interfaceC0439a) {
                            a.b.remove(str);
                        }
                    }
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("BitmapMaker#getBitmap", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.stub.a.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072jI", "0");
                            interfaceC0439a.b();
                        }
                    });
                }
            });
            return;
        }
        interfaceC0439a.b();
    }

    public static String c(StubItemData stubItemData) {
        return d(stubItemData.getBiz(), stubItemData.getWidgetId());
    }

    public static String d(String str, String str2) {
        return str2;
    }
}
