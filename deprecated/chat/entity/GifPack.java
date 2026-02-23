package com.xunmeng.pinduoduo.deprecated.chat.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.submsg.GifMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GifPack {
    @SerializedName("group_list")
    private List<GifGroup> groupList;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class GifGroup {
        @SerializedName("emotion_list")
        private List<GifMessage> gifList;
        @SerializedName("group_icon_url")
        private String groupIconUrl;
        @SerializedName("group_id")
        private String groupId;

        public List<GifMessage> getGifList() {
            List<GifMessage> list = this.gifList;
            if (list == null) {
                this.gifList = new ArrayList();
            } else {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    GifMessage gifMessage = (GifMessage) V.next();
                    if (gifMessage != null) {
                        gifMessage.setId(this.groupId);
                    }
                }
            }
            return this.gifList;
        }

        public GifMessage findGifWidthDescription(String str) {
            if (!TextUtils.isEmpty(str)) {
                Iterator V = l.V(this.gifList);
                while (V.hasNext()) {
                    GifMessage gifMessage = (GifMessage) V.next();
                    if (gifMessage != null && l.S(str, gifMessage.getDescription())) {
                        return gifMessage;
                    }
                }
            }
            return null;
        }

        public void setGifList(List<GifMessage> list) {
            this.gifList = list;
        }

        public void setGroupIconUrl(String str) {
            this.groupIconUrl = str;
        }

        public void setGroupId(String str) {
            this.groupId = str;
        }

        public String getGroupIconUrl() {
            return this.groupIconUrl;
        }

        public String getGroupId() {
            return this.groupId;
        }
    }

    public List<GifGroup> getGroup() {
        if (this.groupList == null) {
            this.groupList = new ArrayList();
        }
        return this.groupList;
    }
}
