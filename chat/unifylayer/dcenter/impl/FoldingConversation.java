package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FoldingConversation extends Conversation {
    private List<Conversation> childConv;
    private String foldName;
    private boolean folded;

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public int getAllUnreadCount() {
        Iterator V = l.V(this.childConv);
        int i = 0;
        while (V.hasNext()) {
            i += ((Conversation) V.next()).getAllUnreadCount();
        }
        return i;
    }

    public void setChildConv(List<Conversation> list) {
        this.childConv = list;
    }

    public void setFoldName(String str) {
        this.foldName = str;
    }

    public void setFolded(boolean z) {
        this.folded = z;
    }

    public List<Conversation> getChildConv() {
        return this.childConv;
    }

    public String getFoldName() {
        return this.foldName;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String getIdentifier() {
        return null;
    }

    public boolean isFolded() {
        return this.folded;
    }
}
