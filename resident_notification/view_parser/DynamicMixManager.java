package com.xunmeng.pinduoduo.resident_notification.view_parser;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.router.ModuleService;
import java.io.FileInputStream;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DynamicMixManager implements com.xunmeng.pinduoduo.push.a, ModuleService {
    private static String TAG = "pdd.DynamicMixManager";

    public Bitmap getDownloadDynamicBitmap(String str, JsonElement jsonElement) {
        return getTextEnhancedDynamicBitmap(str, jsonElement, null);
    }

    public Bitmap getDynamicMixBitmap(String str, JsonElement jsonElement) {
        return getTextEnhancedDynamicMixBitmap(str, jsonElement, null);
    }

    private static String readFileSdcardFile(String str) {
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    byte[] bArr = new byte[fileInputStream2.available()];
                    fileInputStream2.read(bArr);
                    String str2 = new String(bArr, "UTF-8");
                    try {
                        fileInputStream2.close();
                        return str2;
                    } catch (Exception e) {
                        Logger.logE(TAG, com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
                        return str2;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = fileInputStream2;
                    Logger.logE(TAG, com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e3) {
                            Logger.logE(TAG, com.xunmeng.pinduoduo.aop_defensor.l.s(e3), "0");
                        }
                    }
                    return com.pushsdk.a.d;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e4) {
                            Logger.logE(TAG, com.xunmeng.pinduoduo.aop_defensor.l.s(e4), "0");
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    @Override // com.xunmeng.pinduoduo.push.a
    public Bitmap getTextEnhancedDynamicBitmap(String str, JsonElement jsonElement, JsonElement jsonElement2) {
        String layoutFileFromServer = TemplateDownloadManager.getInstance().getLayoutFileFromServer(str);
        if (TextUtils.isEmpty(layoutFileFromServer)) {
            Logger.logE(TAG, "\u0005\u00074Cm", "0");
            return null;
        }
        TemplateData templateData = (TemplateData) JSONFormatUtils.fromJson(readFileSdcardFile(layoutFileFromServer), TemplateData.class);
        if (templateData == null) {
            Logger.logE(TAG, "\u0005\u00074Cn", "0");
            return null;
        }
        TemplateAttributes attributes = templateData.getAttributes();
        List<PaintElement> elements = templateData.getElements();
        if (attributes != null && com.xunmeng.pinduoduo.aop_defensor.l.u(elements) > 0) {
            TemplateStyle style = attributes.getStyle();
            if (style == null) {
                Logger.logE(TAG, "\u0005\u00074CE", "0");
                return null;
            }
            return k.b(elements, jsonElement, jsonElement2, style, false);
        }
        Logger.logE(TAG, "\u0005\u00074CD", "0");
        return null;
    }

    public Bitmap getTextEnhancedDynamicMixBitmap(String str, JsonElement jsonElement, JsonElement jsonElement2) {
        String layoutFileFromCache = TemplateDownloadManager.getInstance().getLayoutFileFromCache(str);
        if (TextUtils.isEmpty(layoutFileFromCache)) {
            Logger.logE(TAG, "\u0005\u00074Cm", "0");
            return null;
        }
        TemplateData templateData = (TemplateData) JSONFormatUtils.fromJson(readFileSdcardFile(layoutFileFromCache), TemplateData.class);
        if (templateData == null) {
            Logger.logE(TAG, "\u0005\u00074Cn", "0");
            return null;
        }
        TemplateAttributes attributes = templateData.getAttributes();
        List<PaintElement> elements = templateData.getElements();
        if (attributes != null && com.xunmeng.pinduoduo.aop_defensor.l.u(elements) > 0) {
            TemplateStyle style = attributes.getStyle();
            if (style == null) {
                Logger.logE(TAG, "\u0005\u00074CE", "0");
                return null;
            }
            return k.b(elements, jsonElement, jsonElement2, style, false);
        }
        Logger.logE(TAG, "\u0005\u00074CD", "0");
        return null;
    }
}
