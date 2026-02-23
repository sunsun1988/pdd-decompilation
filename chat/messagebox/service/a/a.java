package com.xunmeng.pinduoduo.chat.messagebox.service.a;

import com.xunmeng.pinduoduo.chat.api.foundation.g;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxConversation;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a extends com.xunmeng.pinduoduo.chat.base.b.a<MsgboxConversation> {
    public abstract List<MsgboxConversation> l();

    public abstract MsgboxConversation m(String str);

    public abstract List<MsgboxConversation> n(List<String> list);

    public abstract int o();

    public abstract boolean p(MsgboxConversation msgboxConversation);

    public abstract boolean q(MsgboxConversation msgboxConversation);

    public abstract void r(MsgboxConversation msgboxConversation, g<Boolean> gVar);

    public abstract boolean s(MsgboxConversation msgboxConversation);

    public abstract boolean t(List<MsgboxConversation> list);

    public abstract void u(String str);

    public abstract void v(String str, boolean z, g<Boolean> gVar);

    public abstract void w();
}
