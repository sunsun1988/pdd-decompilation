package com.xunmeng.pinduoduo.router.i;

import cc.suitalk.ipcinvoker.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements j<String, String> {
    @Override // cc.suitalk.ipcinvoker.j
    /* renamed from: b */
    public String a(String str) {
        if (l.R("boot_url", str)) {
            return com.xunmeng.pinduoduo.router.c.c;
        }
        if (l.R("source_application", str)) {
            return com.xunmeng.pinduoduo.router.c.d;
        }
        if (l.R("last_page_stack", str)) {
            return JSONFormatUtils.toJson(com.xunmeng.pinduoduo.api_router.a.a.a().p());
        }
        return null;
    }
}
