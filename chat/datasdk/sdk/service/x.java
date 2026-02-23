package com.xunmeng.pinduoduo.chat.datasdk.sdk.service;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class x extends w<Message> {
    public abstract Message k(long j, String str);

    public abstract List<Message> l(List<Long> list);

    public abstract Message m(String str, String str2);

    public abstract Message n(String str);

    public abstract List<Message> o(String str, Message message, int i);

    public abstract List<Message> p(String str, String str2, String str3, int i);

    public abstract List<Message> r(String str, Message message, int i);

    public abstract List<Message> s(String str, String str2);

    public abstract void t(Message message);

    public abstract boolean u(String str);

    public abstract void v(Message message, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar);

    public abstract void w(Message message, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar);

    public abstract void x(Message message);

    public abstract void y(String str, Message message);

    public abstract void z(Message message);

    public List<Message> q(String str, int i, int i2) {
        return new ArrayList();
    }
}
