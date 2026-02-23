package com.xunmeng.pinduoduo.chat.service.chatInfo.bean;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.chat.service.chatInfo.ChatInfo;
import com.xunmeng.pinduoduo.chat.service.chatInfo.ChatMallInfo;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatMallTag;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatInfoListItem {
    public long chat_type_id;
    public ChatInfoListItemExtra extra;
    public long id;
    public String logo;
    public String name;
    public List<PinyinResponse> pinyins;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class ChatInfoListItemExtra {
        public ChatMallTag brand_logo;
        public boolean has_full_back;
        public boolean has_merchant_coupons;
        public int mall_show_type;
        public String pdd_route;
        public String pdd_route_name;

        public ChatInfoListItemExtra() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class PinyinResponse {
        @SerializedName(alternate = {"is_chinese"}, value = "isChinese")
        public boolean isChinese;
        public List<String> pinyin;
    }

    private ChatMallInfo toChatMallInfo() {
        ChatMallInfo chatMallInfo = new ChatMallInfo();
        chatMallInfo.setMall_id(String.valueOf(this.id));
        chatMallInfo.setMallName(this.name);
        chatMallInfo.setLogo(this.logo);
        ChatInfoListItemExtra chatInfoListItemExtra = this.extra;
        if (chatInfoListItemExtra != null) {
            chatMallInfo.setMallShowType(chatInfoListItemExtra.mall_show_type);
            chatMallInfo.setBrandMallUrl(this.extra.pdd_route);
            chatMallInfo.setEntranceName(this.extra.pdd_route_name);
            chatMallInfo.setChatMallTag(this.extra.brand_logo);
        }
        chatMallInfo.setPinyins(f.e(this.pinyins));
        return chatMallInfo;
    }

    public ChatInfo toChatInfo() {
        ChatInfo chatInfo = new ChatInfo();
        ChatMallInfo chatMallInfo = toChatMallInfo();
        chatInfo.setMallId(chatMallInfo.getMallId());
        chatInfo.setMallInfo(chatMallInfo);
        return chatInfo;
    }
}
