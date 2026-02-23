package com.xunmeng.pinduoduo.social.common.entity;

import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CommentDetailEntity {
    private String finalConversation;
    private List<ConversationInfo> goodsInfos;
    private List<ConversationInfo> textInfos;

    public static CommentDetailEntity newInstance(String str, List<ConversationInfo> list, List<ConversationInfo> list2) {
        return new CommentDetailEntity(str, list, list2);
    }

    public List<ConversationInfo> getGoodsInfos() {
        if (this.goodsInfos == null) {
            this.goodsInfos = new ArrayList();
        }
        return this.goodsInfos;
    }

    public List<ConversationInfo> getTextInfos() {
        if (this.textInfos == null) {
            this.textInfos = new ArrayList();
        }
        return this.textInfos;
    }

    private CommentDetailEntity(String str, List<ConversationInfo> list, List<ConversationInfo> list2) {
        this.finalConversation = str;
        this.goodsInfos = list;
        this.textInfos = list2;
    }

    public String getFinalConversation() {
        return this.finalConversation;
    }
}
