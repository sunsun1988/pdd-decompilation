package com.xunmeng.pinduoduo.adapter_sdk.utils;

import android.net.Uri;
import com.xunmeng.pinduoduo.web_url_handler.b.a;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class UrlUtils {
    public static String appendQueryParamToUrl(String str, String str2, String str3) {
        return a.d(str, str2, str3);
    }

    public static String getHostAndPath(String str) {
        return a.b(str);
    }

    public static String getPathWithQueryParams(String str) {
        return a.f(str);
    }

    public static String getQueryFromUrl(String str) {
        return a.i(str);
    }

    public static String getScheme(String str) {
        return a.a(str);
    }

    public static String getUrlWithoutParam(String str) {
        return a.l(str);
    }

    public static String getUrlWithoutParamAndProtocol(String str) {
        return a.j(str);
    }

    public static String mergeQueryToOriginUrl(String str, String str2) {
        return a.e(str, str2);
    }

    public static String mergeQueryToUrl(String str, JSONObject jSONObject) {
        return a.h(str, jSONObject);
    }

    public static Uri parseUrl(String str) {
        return a.c(str);
    }

    public static String replacePathToOriginUrl(String str, String str2) {
        return a.g(str, str2);
    }
}
