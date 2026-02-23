package com.xunmeng.pinduoduo.push_plugin_init.interfaces.adpter.notification_dynamic_painter;

import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.resident_notification.view_parser.h;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PluginPreLoadUtils {
    public static boolean isPreLoadDone(String str, JsonElement jsonElement) {
        return isPreLoadDone(str, jsonElement, null);
    }

    public static boolean isPreLoadDone(String str, JsonElement jsonElement, JsonElement jsonElement2) {
        return h.a(str, jsonElement, jsonElement2);
    }

    public static void preLoadTemplateAndPic(String str, JsonElement jsonElement, JsonElement jsonElement2) {
        h.c(str, jsonElement, jsonElement2);
    }

    public static void preLoadTemplateAndPic(String str, JsonElement jsonElement) {
        h.d(str, jsonElement);
    }
}
