package com.xunmeng.pinduoduo.popup.d.a;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static a c;

    public static a a() {
        if (c == null) {
            c = d();
            com.xunmeng.pinduoduo.apollo.a.l().w("popwindow.pdd_password_regex_list", c.f19408a);
        }
        return c;
    }

    private static a d() {
        a aVar = (a) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("popwindow.pdd_password_regex_list", "{\"regex_list\": [\"⇥\\\\\\w{13}⇤\"],\"password_switch\":true,\"max_clipboard_content_length\":512,\"image_cipher_timeout\":300}"), a.class);
        if (aVar == null) {
            return new a();
        }
        return aVar;
    }
}
