package com.xunmeng.pinduoduo.api_login.interfaces;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface c {
    void a(Context context);

    void b(Context context, int i, Bundle bundle);

    void c(boolean z);

    JSONObject d(Context context, String str);

    void e(boolean z, String str);

    void f();

    boolean g(Context context, ILoginAction iLoginAction);

    boolean h(Context context, Intent intent);

    void i(Context context, ForwardProps forwardProps);

    void j(Context context, ForwardProps forwardProps, Map<String, String> map);

    void k(Context context);

    int l();

    void m(JSONObject jSONObject);

    void n(String str, String str2, String str3, String str4);

    void o(Message0 message0);

    boolean p(boolean z);

    d q();

    void r(Context context, String str, boolean z);

    List<com.xunmeng.pinduoduo.api_login.entity.b> s();

    void t(Context context, com.xunmeng.pinduoduo.api_login.entity.a aVar);
}
