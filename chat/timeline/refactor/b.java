package com.xunmeng.pinduoduo.chat.timeline.refactor;

import android.content.Context;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private MsgPageProps c;

    public boolean a(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_avatar_click", event.name)) {
            b(event);
            return true;
        }
        return false;
    }

    public void b(Event event) {
        boolean z;
        Group group;
        String str;
        Integer num;
        Message message = (Message) event.object;
        String from = message.getFrom();
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.chat.timeline.b.b.g(this.c.identifier), message.getFrom())) {
            from = com.xunmeng.pinduoduo.timeline.extension.b.b.b();
        }
        String str2 = from;
        if (6 == com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(this.c.identifier)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            group = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(this.c.identifier).o(this.c.uid);
            if (com.xunmeng.pinduoduo.chat.base.c.b.b((List) m.b.a(group).g(c.f12976a).b())) {
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_chat_group_dissolved_cant_view_group_member));
                return;
            }
        } else {
            group = null;
        }
        MsgPageProps msgPageProps = this.c;
        if (msgPageProps != null && msgPageProps.fragment != null && this.c.fragment.getContext() != null) {
            Context context = this.c.fragment.getContext();
            String str3 = this.c.identifier;
            String str4 = com.pushsdk.a.d;
            if (group != null) {
                str = group.getGroupName();
            } else {
                str = com.pushsdk.a.d;
            }
            if (group != null) {
                str4 = group.getGroupId();
            }
            String str5 = str4;
            if (group != null && group.getGroupExt() != null) {
                num = Integer.valueOf(group.getGroupExt().tag);
            } else {
                num = null;
            }
            com.xunmeng.pinduoduo.chat.timeline.a.b.a(context, str3, str, str5, str2, com.pushsdk.a.d, com.pushsdk.a.d, num);
        }
    }

    public b(MsgPageProps msgPageProps) {
        this.c = msgPageProps;
    }
}
