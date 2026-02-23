package com.xunmeng.pinduoduo.mall.c;

import android.content.Context;
import android.os.Bundle;
import com.xunmeng.pinduoduo.api_login.entity.ResultAction;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ai {
    public static void a(String str, Context context) {
        Bundle bundle = new Bundle();
        bundle.putString("mall_id", str);
        com.xunmeng.pinduoduo.api_login.b.a.a().b().g(context, new ResultAction(1111, bundle));
    }

    public static void b(String str, Context context) {
        if (!com.xunmeng.pinduoduo.util.x.a(context)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("mall_id", str);
        com.xunmeng.pinduoduo.api_login.b.a.a().b().g(context, new ResultAction(1, bundle));
    }
}
