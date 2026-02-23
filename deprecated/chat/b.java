package com.xunmeng.pinduoduo.deprecated.chat;

import android.content.Context;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatOrderInfo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface b extends com.aimi.android.common.mvp.a {
    void aK(ChatOrderInfo chatOrderInfo, String str, String str2, JsonElement jsonElement);

    void aX();

    boolean af(Event event);

    boolean ag(Event event);

    void ak(Event event);

    boolean ao();

    void ap();

    void aw();

    void ax();

    Context bm();

    List<Message> bp();

    void bq(boolean z);

    int br();

    void cH();

    void cg();

    void ci(LstMessage lstMessage);
}
