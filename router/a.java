package com.xunmeng.pinduoduo.router;

import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static void a(ForwardProps forwardProps, String str) {
        JSONObject a2;
        if (forwardProps != null && !TextUtils.isEmpty(forwardProps.getUrl())) {
            forwardProps.setUrl(b(forwardProps.getUrl(), str));
            try {
                if (forwardProps.getProps() == null) {
                    a2 = new JSONObject();
                } else {
                    a2 = k.a(forwardProps.getProps());
                }
                a2.putOpt("pr_page_from", str);
                forwardProps.setProps(a2.toString());
            } catch (JSONException e) {
                Logger.e("PageSourceUtils", "appendPageSourceToUrl error", e);
            }
        }
    }

    public static void c(ForwardProps forwardProps, String str) {
        if (forwardProps != null && !TextUtils.isEmpty(forwardProps.getUrl())) {
            forwardProps.setUrl(d(forwardProps.getUrl(), str));
            if (forwardProps.getProps() == null) {
                return;
            }
            try {
                JSONObject a2 = k.a(forwardProps.getProps());
                a2.remove("pr_page_from");
                forwardProps.setProps(a2.toString());
            } catch (JSONException e) {
                Logger.e("PageSourceUtils", "removePageSourceToUrl error", e);
            }
        }
    }

    public static void e(ForwardProps forwardProps) {
        JSONObject a2;
        if (forwardProps != null) {
            String url = forwardProps.getUrl();
            if (!TextUtils.isEmpty(url)) {
                String a3 = q.a(r.a(com.xunmeng.pinduoduo.api_router.interfaces.c.b(url)), "pr_page_from");
                if (TextUtils.isEmpty(a3)) {
                    return;
                }
                try {
                    if (forwardProps.getProps() == null) {
                        a2 = new JSONObject();
                    } else {
                        a2 = k.a(forwardProps.getProps());
                    }
                    Logger.logI("PageSourceUtils", "adjustPageSource, pageProps = " + forwardProps, "0");
                    a2.putOpt("pr_page_from", a3);
                    forwardProps.setProps(a2.toString());
                } catch (JSONException e) {
                    Logger.e("PageSourceUtils", "adjustPageSource error", e);
                }
            }
        }
    }

    public static String b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        if (str.contains("pr_page_from=")) {
            return str;
        }
        return PageUrlJoint.pageUrlWithSuffix(str) + "pr_page_from=" + str2;
    }

    public static String d(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        String str3 = "pr_page_from=" + str2;
        if (str.contains("?" + str3)) {
            return str.replace("?" + str3, com.pushsdk.a.d);
        }
        if (str.contains("&" + str3)) {
            return str.replace("&" + str3, com.pushsdk.a.d);
        }
        return str;
    }
}
