package com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.sendmsgmodel;

import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video.VideoInfoEntity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SendMessageBean {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class ExternalSendMessageModel<T> {
        public String fromId;
        public T info;
        public int msgType;
        public String toId;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Goods {
        public String goodsHDThumbUrl;
        public String goodsId;
        public String goodsName;
        public long goodsPrice;
        public String linkUrl;
        public String salesTip;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Image {
        public int height;
        public boolean isLocalPath;
        public String photoPath;
        public int width;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class ShopCard {
        public String avatar;
        public String focus_num;
        public String goods_num;
        public String have_ping_num;
        public boolean is_brand;
        public String link_url;
        public long mall_id;
        public String title;
        public int type;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Video {
        public VideoInfoEntity infoEntity;
        public boolean isLocalPath;
        public String videoPath;
    }
}
