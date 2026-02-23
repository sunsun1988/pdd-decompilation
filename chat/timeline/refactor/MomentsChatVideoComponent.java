package com.xunmeng.pinduoduo.chat.timeline.refactor;

import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MomentsChatVideoComponent extends AbsUIComponent<MsgPageProps> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public boolean handleSingleEvent(Event event) {
        char c;
        String str = event.name;
        if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == -1886510656 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_chat_card_video_download")) {
            c = 0;
        } else {
            c = 65535;
        }
        if (c != 0) {
            return super.handleSingleEvent(event);
        }
        if (event.object instanceof Message) {
            addDownloadVideoTask((Message) event.object);
            return true;
        }
        return true;
    }

    private void addDownloadVideoTask(Message message) {
        com.xunmeng.pinduoduo.chat.timeline.video.d.a().b(new com.xunmeng.pinduoduo.chat.timeline.video.e(getProps().identifier, message));
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().l(com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()), 0, 3);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "MomentsChatVideoComponent";
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
    }
}
