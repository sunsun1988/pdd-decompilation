package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.c;

import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.biz.multiMedia.bd;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.utils.o;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.MultiMediaStatusEntity;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.Photo;
import com.xunmeng.pinduoduo.deprecated.chat.b.b;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a(View view, Message message, MessageFlowProps messageFlowProps, MultiMediaStatusEntity multiMediaStatusEntity, long j) {
        messageFlowProps.msgFlowComponent.broadcastEvent(Event.obtain("msg_inputpanel_hide_panel", null));
        PLog.logI("MomentsChatSoundVideoShareViewHolder", "itemViewOnClickListener, status: " + multiMediaStatusEntity.getMultiMediaStatus(), "0");
        b(view, message, messageFlowProps);
    }

    private static void b(View view, Message message, MessageFlowProps messageFlowProps) {
        LstMessage lstMessage = message.getLstMessage();
        Photo h = b.h(lstMessage);
        ArrayList<Photo> arrayList = new ArrayList<>();
        if (h != null) {
            h.setCouldSave(true);
            arrayList.add(h);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(lstMessage.getMsg_id());
        bd.a().e(messageFlowProps.pageProps.uid, new com.xunmeng.pinduoduo.chat.biz.multiMedia.c.a(messageFlowProps.pageProps.selfUserId, messageFlowProps.pageProps.uid, messageFlowProps.pageProps.identifier, null));
        o.a(messageFlowProps.pageProps.fragment.getActivity(), messageFlowProps.pageProps.uid).p(EasyTransitionOptions.a(view)).l(arrayList2).e(0).o(arrayList).i(true).j(false).m(false).q(true).g(messageFlowProps.identifier).r();
    }
}
