package com.xunmeng.pinduoduo.chat.mall.base.component.a.a;

import com.aimi.android.common.mvp.MvpBasePresenter;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface a extends MvpBasePresenter<com.xunmeng.pinduoduo.deprecated.chat.b>, com.xunmeng.pinduoduo.chat.foundation.baseComponent.e {
    void b(com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<Boolean> aVar);

    void c();

    void d(Message message, boolean z);

    void e(Message0 message0);

    void f(String str, String str2, String str3, String str4, JsonObject jsonObject);

    void g(Event event);
}
