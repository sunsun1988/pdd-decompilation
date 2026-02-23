package com.xunmeng.pinduoduo.web.thirdparty;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    public static String c(String str, boolean z) {
        Uri.Builder path = new Uri.Builder().scheme("https").authority(f(com.xunmeng.pinduoduo.web_url_handler.a.a().g())).path("middle_verify_link.html");
        path.appendQueryParameter("verifyUrl", str);
        path.appendQueryParameter("firstVisit", Boolean.toString(z));
        String uri = path.build().toString();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000767q\u0005\u0007%s", "0", uri);
        return uri;
    }

    public static String d(ForwardProps forwardProps) {
        String url = forwardProps.getUrl();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000767W\u0005\u0007%s", "0", url);
        try {
            if (!TextUtils.isEmpty(forwardProps.getProps())) {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                if (!TextUtils.isEmpty(jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL))) {
                    url = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007684\u0005\u0007%s", "0", url);
                    return url;
                }
                return url;
            }
            return url;
        } catch (Throwable th) {
            Logger.e("TPW.ThirdPartyWebUtil", "processUrl fail, exception: %s", th);
            return url;
        }
    }

    public static boolean a(String str) {
        Uri e = e(str);
        if (e != null && !TextUtils.isEmpty(e.getHost()) && !TextUtils.isEmpty(e.getPath())) {
            String host = e.getHost();
            if ((NewAppConfig.c() && TextUtils.equals("m.hutaojie.com", host)) || (NewAppConfig.d() && TextUtils.equals("m-staging.yangkeduo.com", host))) {
                return i(str, e);
            }
            List<String> i = com.xunmeng.pinduoduo.web_url_handler.a.a().i();
            if (i != null && i.contains(host)) {
                return i(str, e);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765K\u0005\u0007%s", "0", str);
        }
        return false;
    }

    public static String b(String str, int i) {
        String f = f(str);
        if (TextUtils.isEmpty(f)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766J", "0");
            return com.pushsdk.a.d;
        } else if (i <= 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766P\u0005\u0007%d", "0", Integer.valueOf(i));
            return f;
        } else {
            String[] k = l.k(f, "\\.");
            if (k == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000767k\u0005\u0007%s\u0005\u0007%d", "0", f, Integer.valueOf(i));
                return f;
            } else if (k.length < i) {
                return f;
            } else {
                StringBuilder sb = new StringBuilder();
                for (int length = k.length - i; length < k.length; length++) {
                    sb.append(".");
                    sb.append(k[length]);
                }
                return sb.toString();
            }
        }
    }

    public static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Uri.parse(str);
        } catch (Exception e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000768w\u0005\u0007%s", "0", Log.getStackTraceString(e));
            return null;
        }
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        return r.a(str).getHost();
    }

    public static boolean g(String str) {
        Uri e = e(str);
        if (e != null && !TextUtils.isEmpty(e.getHost())) {
            String host = e.getHost();
            Logger.logI(com.pushsdk.a.d, "\u0005\u000768E\u0005\u0007%s", "0", host);
            List<String> j = j();
            if (j != null) {
                Iterator V = l.V(j);
                while (V.hasNext()) {
                    String str2 = (String) V.next();
                    if (!TextUtils.isEmpty(str2) && host.endsWith(str2)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000768F\u0005\u0007%s\u0005\u0007%s", "0", str2, str);
                        return true;
                    }
                }
            }
            List<String> i = com.xunmeng.pinduoduo.web_url_handler.a.a().i();
            if (i != null && i.contains(host)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000769a\u0005\u0007%s", "0", str);
                return true;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000769b\u0005\u0007%s", "0", str);
        }
        return false;
    }

    public static void h(String str, ForwardProps forwardProps) {
        forwardProps.setUrl(str);
        if (!TextUtils.isEmpty(forwardProps.getProps())) {
            try {
                JSONObject a2 = k.a(forwardProps.getProps());
                a2.put(BaseFragment.EXTRA_KEY_PUSH_URL, str);
                forwardProps.setProps(a2.toString());
            } catch (JSONException unused) {
            }
        }
    }

    private static boolean i(String str, Uri uri) {
        String path = uri.getPath();
        if (path.startsWith("/")) {
            path = i.a(path, 1);
        }
        boolean equals = TextUtils.equals(path, "middle_verify_link.html");
        Logger.logI(com.pushsdk.a.d, "\u0005\u000765T\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(equals), str);
        return equals;
    }

    private static List<String> j() {
        String[] k;
        String configuration = Configuration.getInstance().getConfiguration("base.url_host_list", ".yangkeduo.com,.pinduoduo.com,.hutaojie.com,.pinduoduo.net");
        if (!TextUtils.isEmpty(configuration) && (k = l.k(configuration, ",")) != null && k.length > 0) {
            return Arrays.asList(k);
        }
        return null;
    }
}
