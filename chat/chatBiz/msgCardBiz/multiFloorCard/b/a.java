package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity.BaseFloor;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface a<T extends BaseFloor> {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC0525a {
        public abstract void c(ClickAction clickAction);
    }

    void d(LifecycleOwner lifecycleOwner);

    void m(LifecycleOwner lifecycleOwner);

    int n(boolean z, int i);

    void o(Context context, View view);

    void p(Message message, T t, AbstractC0525a abstractC0525a);
}
