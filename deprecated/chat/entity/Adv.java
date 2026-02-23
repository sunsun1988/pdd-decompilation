package com.xunmeng.pinduoduo.deprecated.chat.entity;

import com.xunmeng.pinduoduo.deprecated.chat.a;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Adv implements a, Serializable {
    public String link;
    public String slogan;

    public String toString() {
        return "Adv{slogan='" + this.slogan + "', link='" + this.link + "'}";
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.a
    public String getText() {
        return this.slogan;
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.a
    public int getType() {
        return 1;
    }
}
