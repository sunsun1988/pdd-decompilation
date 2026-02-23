package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MultiSelectBottomEntity {
    public static final int TYPE_ALL = 1;
    public static final int TYPE_DELETE = 2;
    public static final int TYPE_ONE_BY_ONE = 0;
    private String content;
    private int type;

    public MultiSelectBottomEntity(int i, String str) {
        this.type = i;
        this.content = str;
    }

    public String getContent() {
        return this.content;
    }

    public int getType() {
        return this.type;
    }
}
