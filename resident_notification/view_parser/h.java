package com.xunmeng.pinduoduo.resident_notification.view_parser;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    public static boolean b(String str, JsonElement jsonElement) {
        return a(str, jsonElement, null);
    }

    public static void d(String str, JsonElement jsonElement) {
        c(str, jsonElement, null);
    }

    private static String g(String str) {
        String str2 = com.pushsdk.a.d;
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            String str3 = new String(bArr, "UTF-8");
            try {
                fileInputStream.close();
                return str3;
            } catch (Exception e) {
                e = e;
                str2 = str3;
                ThrowableExtension.printStackTrace(e);
                return str2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static boolean a(String str, JsonElement jsonElement, JsonElement jsonElement2) {
        String layoutFileFromCache = TemplateDownloadManager.getInstance().getLayoutFileFromCache(str);
        if (TextUtils.isEmpty(layoutFileFromCache)) {
            Logger.logE("Pdd.PreLoadUtils", "layout file path is null, url: " + str, "0");
            return false;
        }
        TemplateData templateData = (TemplateData) JSONFormatUtils.fromJson(g(layoutFileFromCache), TemplateData.class);
        if (templateData == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074C8", "0");
            return false;
        }
        TemplateAttributes attributes = templateData.getAttributes();
        if (attributes != null && com.xunmeng.pinduoduo.aop_defensor.l.u(templateData.getElements()) > 0) {
            TemplateStyle style = attributes.getStyle();
            if (style == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074C9", "0");
                return false;
            }
            int width = style.getWidth();
            int height = style.getHeight();
            if (width > 0 && height > 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(templateData.getElements());
                while (V.hasNext()) {
                    PaintElement paintElement = (PaintElement) V.next();
                    if (com.xunmeng.pinduoduo.aop_defensor.l.S("Image", paintElement.getType())) {
                        f fVar = (f) JSONFormatUtils.fromJson(paintElement.getParams(), f.class);
                        if (fVar == null) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Cb", "0");
                            return false;
                        } else if (!a.b(jsonElement, fVar, jsonElement2)) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Cc", "0");
                            return false;
                        } else if (!e.a().e(fVar.d())) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Cd\u0005\u0007%s", "0", fVar.d());
                            return false;
                        }
                    }
                }
                return true;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ca", "0");
            return false;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074C8", "0");
        return false;
    }

    public static void c(String str, JsonElement jsonElement, JsonElement jsonElement2) {
        e(str);
        String layoutFileFromCache = TemplateDownloadManager.getInstance().getLayoutFileFromCache(str);
        if (TextUtils.isEmpty(layoutFileFromCache)) {
            Logger.logE("Pdd.PreLoadUtils", "template path is empty, url: " + str, "0");
            return;
        }
        TemplateData templateData = (TemplateData) JSONFormatUtils.fromJson(g(layoutFileFromCache), TemplateData.class);
        if (templateData == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074C8", "0");
            return;
        }
        TemplateAttributes attributes = templateData.getAttributes();
        if (attributes != null && com.xunmeng.pinduoduo.aop_defensor.l.u(templateData.getElements()) > 0) {
            TemplateStyle style = attributes.getStyle();
            if (style == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Dj", "0");
                return;
            } else {
                f(templateData.getElements(), jsonElement, style, jsonElement2);
                return;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074C8", "0");
    }

    private static void e(String str) {
        TemplateDownloadManager.getInstance().getLayoutFileFromServer(str);
    }

    private static void f(List<PaintElement> list, JsonElement jsonElement, TemplateStyle templateStyle, JsonElement jsonElement2) {
        int width = templateStyle.getWidth();
        int height = templateStyle.getHeight();
        if (width > 0 && height > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                PaintElement paintElement = (PaintElement) V.next();
                if (com.xunmeng.pinduoduo.aop_defensor.l.S("Image", paintElement.getType())) {
                    f fVar = (f) JSONFormatUtils.fromJson(paintElement.getParams(), f.class);
                    if (fVar == null) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Cb", "0");
                        return;
                    } else if (!a.a(jsonElement, fVar)) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Cc", "0");
                        return;
                    } else {
                        e.a().b(fVar.d());
                    }
                }
            }
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ca", "0");
    }
}
