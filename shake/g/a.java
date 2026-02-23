package com.xunmeng.pinduoduo.shake.g;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.interfaces.c;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.util.ac;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static boolean b(String str, List<String> list) {
        return c(str, list, null);
    }

    public static boolean c(String str, List<String> list, List<String> list2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qs\u0005\u0007%s\u0005\u0007%s", "0", str, list);
        if (!ac.d(str) && !ac.a(list)) {
            if (list2 == null) {
                list2 = new ArrayList<>();
            }
            try {
                Uri parse = Uri.parse(str);
                for (String str2 : list) {
                    Uri parse2 = Uri.parse(str2);
                    if (TextUtils.equals(g(parse.getPath()), g(parse2.getPath()))) {
                        Set<String> queryParameterNames = parse2.getQueryParameterNames();
                        if (ac.a(queryParameterNames)) {
                            return true;
                        }
                        for (String str3 : queryParameterNames) {
                            if (!list2.contains(str3) && !TextUtils.equals(parse.getQueryParameter(str3), parse2.getQueryParameter(str3))) {
                                return false;
                            }
                        }
                        return true;
                    }
                }
            } catch (Exception e) {
                Logger.e("ShakeActivityUtil", "error when match url", e);
            }
        }
        return false;
    }

    public static boolean a(Activity activity, List<String> list) {
        if ((activity instanceof c) && !ac.a(list)) {
            return list.contains((String) l.h(((c) activity).getPageContext(), "page_sn"));
        }
        return false;
    }

    public static Map<String, String> e() {
        HashMap hashMap = new HashMap();
        Activity b = com.xunmeng.pinduoduo.aa.a.a().b();
        if (b instanceof BaseActivity) {
            hashMap.putAll(((BaseActivity) b).getPageContext());
        }
        return hashMap;
    }

    public static PageStack d() {
        Activity b = com.xunmeng.pinduoduo.aa.a.a().b();
        if (b instanceof BaseActivity) {
            return ((BaseActivity) b).getPageStack();
        }
        return null;
    }

    public static String f() {
        PageStack d = d();
        if (d != null) {
            return d.page_url;
        }
        return com.pushsdk.a.d;
    }

    private static String g(String str) {
        if (ac.d(str)) {
            return str;
        }
        if (str.startsWith("/")) {
            return i.a(str, 1);
        }
        return str;
    }
}
