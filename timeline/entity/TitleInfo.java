package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;
import com.pushsdk.a;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TitleInfo implements Serializable {
    @SerializedName("main_title")
    private List<ContentInfo> mainTitle;
    @SerializedName("new_sub_title")
    public List<ContentInfo> newSubTitle;
    @SerializedName("sub_title")
    private List<ContentInfo> subTitle;

    public String getMainDes() {
        return getTitleDes(this.mainTitle);
    }

    public String getTitleDes(List<ContentInfo> list) {
        String content;
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                ContentInfo contentInfo = (ContentInfo) V.next();
                if (contentInfo != null) {
                    if (contentInfo.getContent() == null) {
                        content = a.d;
                    } else {
                        content = contentInfo.getContent();
                    }
                    sb.append(content);
                }
            }
            return sb.toString();
        }
        return null;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class ContentInfo implements Serializable {
        @SerializedName("color")
        private String color;
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
        private String content;

        public String getColor() {
            return this.color;
        }

        public String getContent() {
            return this.content;
        }
    }

    public List<ContentInfo> getMainTitle() {
        return this.mainTitle;
    }

    public List<ContentInfo> getNewSubTitle() {
        return this.newSubTitle;
    }

    public List<ContentInfo> getSubTitle() {
        return this.subTitle;
    }
}
