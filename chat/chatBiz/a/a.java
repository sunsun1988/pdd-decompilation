package com.xunmeng.pinduoduo.chat.chatBiz.a;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static volatile a o;
    private com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.l p;

    public void i() {
        this.p = null;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Wv", "0");
    }

    public static a b() {
        if (o == null) {
            synchronized (a.class) {
                if (o == null) {
                    o = new a();
                }
            }
        }
        return o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(String str, PageStack pageStack) {
        if (TextUtils.equals(pageStack.page_type, str)) {
            Message0 message0 = new Message0(BotMessageConstants.PAGE_REMOVE_MESSAGE);
            message0.put("page_hash", Integer.valueOf(pageStack.page_hash));
            message0.put("page_remove_direct", true);
            MessageCenter.getInstance().send(message0);
        }
    }

    public void h(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.l lVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Wu", "0");
        this.p = lVar;
    }

    public void j() {
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.l lVar = this.p;
        if (lVar != null) {
            lVar.onChatPageDestroy();
        }
    }

    public JsonObject m() {
        JsonObject jsonObject = new JsonObject();
        List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(b);
        if (u > 1) {
            PageStack pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b, u - 2);
            jsonObject.addProperty("page_id", pageStack.getPageId());
            jsonObject.addProperty("page_sn", pageStack.getPageSn());
            jsonObject.addProperty("page_type", pageStack.getPageType());
            jsonObject.addProperty("page_url", pageStack.getPageUrl());
        }
        return jsonObject;
    }

    public static void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals(str, "chat_list.html")) {
            q();
        } else if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_remove_killPage_config_5650", true)) {
            d(str);
        } else {
            for (String str2 : com.xunmeng.pinduoduo.aop_defensor.l.k(com.xunmeng.pinduoduo.apollo.a.l().y("chat.target_back_page_url_list", "chat_detail_logistics.html;express_service.html"), ";")) {
                if (TextUtils.equals(str2, str)) {
                    d(str);
                    return;
                }
            }
        }
    }

    public static void d(String str) {
        List<PageStack> b;
        int u;
        String path;
        if (TextUtils.isEmpty(str) || (u = com.xunmeng.pinduoduo.aop_defensor.l.u((b = com.xunmeng.pinduoduo.api_router.a.a.b()))) <= 2) {
            return;
        }
        int i = u - 2;
        while (true) {
            if (i >= 0) {
                PageStack pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b, i);
                if (pageStack != null) {
                    String str2 = pageStack.page_url;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072VQ\u0005\u0007%s\u0005\u0007%s", "0", pageStack.page_type, str2);
                    if (!TextUtils.isEmpty(str2) && (path = com.xunmeng.pinduoduo.aop_defensor.r.a(str2).getPath()) != null && path.contains(str)) {
                        break;
                    }
                }
                i--;
            } else {
                i = -1;
                break;
            }
        }
        if (i != -1) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b.subList(i + 1, u - 1));
            while (V.hasNext()) {
                PageStack pageStack2 = (PageStack) V.next();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072VR\u0005\u0007%s", "0", pageStack2.page_url);
                Message0 message0 = new Message0(BotMessageConstants.PAGE_REMOVE_MESSAGE);
                message0.put("page_hash", Integer.valueOf(pageStack2.page_hash));
                message0.put("page_remove_direct", true);
                MessageCenter.getInstance().send(message0);
            }
        }
    }

    public static void e(String str) {
        List<PageStack> b;
        int u;
        if (TextUtils.isEmpty(str) || (u = com.xunmeng.pinduoduo.aop_defensor.l.u((b = com.xunmeng.pinduoduo.api_router.a.a.b()))) <= 2) {
            return;
        }
        int i = u - 2;
        while (true) {
            if (i >= 0) {
                PageStack pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b, i);
                if (pageStack != null) {
                    String str2 = pageStack.page_type;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072VQ\u0005\u0007%s\u0005\u0007%s", "0", pageStack.page_type, pageStack.page_url);
                    if (!TextUtils.isEmpty(str2) && com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2)) {
                        break;
                    }
                }
                i--;
            } else {
                i = -1;
                break;
            }
        }
        if (i != -1) {
            List<PageStack> subList = b.subList(i + 1, u - 1);
            for (int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(subList) - 1; u2 >= 0; u2--) {
                PageStack pageStack2 = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(subList, u2);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072VR\u0005\u0007%s", "0", pageStack2.page_type);
                Message0 message0 = new Message0(BotMessageConstants.PAGE_REMOVE_MESSAGE);
                message0.put("page_hash", Integer.valueOf(pageStack2.page_hash));
                MessageCenter.getInstance().send(message0);
            }
        }
    }

    public static void f(final String str) {
        List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(b) == 0) {
            return;
        }
        m.b.i(b).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.a.b

            /* renamed from: a  reason: collision with root package name */
            private final String f9762a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                a.n(this.f9762a, (PageStack) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9762a = str;
            }
        });
    }

    public static void g(String str) {
        List<PageStack> b;
        int u;
        if (TextUtils.isEmpty(str) || (u = com.xunmeng.pinduoduo.aop_defensor.l.u((b = com.xunmeng.pinduoduo.api_router.a.a.b()))) <= 2) {
            return;
        }
        int i = u - 2;
        while (true) {
            if (i >= 1) {
                PageStack pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b, i);
                if (pageStack != null) {
                    String str2 = pageStack.page_type;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072VQ\u0005\u0007%s\u0005\u0007%s", "0", pageStack.page_type, pageStack.page_url);
                    if (!TextUtils.isEmpty(str2) && com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2)) {
                        break;
                    }
                }
                i--;
            } else {
                i = -1;
                break;
            }
        }
        if (i != -1) {
            List<PageStack> subList = b.subList(i + 1, u);
            for (int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(subList) - 1; u2 >= 0; u2--) {
                PageStack pageStack2 = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(subList, u2);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072VR\u0005\u0007%s", "0", pageStack2.page_type);
                Message0 message0 = new Message0(BotMessageConstants.PAGE_REMOVE_MESSAGE);
                message0.put("page_hash", Integer.valueOf(pageStack2.page_hash));
                MessageCenter.getInstance().send(message0);
            }
        }
    }

    private static void q() {
        List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(b);
        if (u <= 2) {
            return;
        }
        int i = 0;
        int i2 = u - 1;
        int i3 = -1;
        int i4 = -1;
        while (true) {
            if (i2 < 0) {
                break;
            }
            PageStack pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b, i2);
            if (TextUtils.equals(pageStack.page_type, "chat") || TextUtils.equals(pageStack.page_type, "mall_chat") || TextUtils.equals(pageStack.page_type, "official_chat")) {
                i++;
                if (i4 == -1) {
                    i4 = i2;
                } else {
                    i3 = i2;
                    break;
                }
            }
            i2--;
        }
        if (i >= 2 && i3 > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b.subList(i3, i4));
            while (V.hasNext()) {
                Message0 message0 = new Message0(BotMessageConstants.PAGE_REMOVE_MESSAGE);
                message0.put("page_hash", Integer.valueOf(((PageStack) V.next()).page_hash));
                MessageCenter.getInstance().send(message0);
            }
        }
    }

    public boolean k(String str, String str2) {
        List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
        for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(b) - 1; u >= 0; u--) {
            PageStack pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b, u);
            if (pageStack != null && TextUtils.equals(pageStack.page_type, str)) {
                if (TextUtils.equals(pageStack.page_id, str2)) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public boolean l(String str) {
        String path;
        List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(b);
        if (u <= 1) {
            return false;
        }
        PageStack pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b, u - 2);
        String str2 = pageStack.page_url;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072VQ\u0005\u0007%s\u0005\u0007%s", "0", pageStack.page_type, str2);
        if (TextUtils.isEmpty(str2) || (path = com.xunmeng.pinduoduo.aop_defensor.r.a(str2).getPath()) == null || !path.contains(str)) {
            return false;
        }
        return true;
    }

    private a() {
    }

    public static void a() {
        b();
    }
}
