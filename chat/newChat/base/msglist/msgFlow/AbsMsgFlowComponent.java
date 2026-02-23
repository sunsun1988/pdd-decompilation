package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow;

import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class AbsMsgFlowComponent extends AbsUIComponent<MsgPageProps> {
    public abstract boolean couldCoverWithPageBanner(int i);

    public abstract List<Message> getMessageList();

    public abstract RecyclerView getRecyclerView();
}
