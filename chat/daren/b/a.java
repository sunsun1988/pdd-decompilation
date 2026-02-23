package com.xunmeng.pinduoduo.chat.daren.b;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private MsgPageProps b;

    public boolean a(Event event) {
        l.R("inputpanel_grid_item_event", event.name);
        return false;
    }

    public a(MsgPageProps msgPageProps) {
        this.b = msgPageProps;
    }
}
