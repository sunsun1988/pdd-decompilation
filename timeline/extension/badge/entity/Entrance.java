package com.xunmeng.pinduoduo.timeline.extension.badge.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class Entrance {
    @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
    private List<EntranceBriefElement> content;
    @SerializedName("status")
    private int status;
    @SerializedName("type")
    private int type;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String url;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Entrance entrance = (Entrance) obj;
        if (this.status != entrance.status) {
            return false;
        }
        List<EntranceBriefElement> list = this.content;
        List<EntranceBriefElement> list2 = entrance.content;
        if (list != null) {
            return list.equals(list2);
        }
        return list2 == null;
    }

    public static Entrance patchDefaultEntrance() {
        Entrance entrance = new Entrance();
        ArrayList arrayList = new ArrayList(0);
        EntranceBriefElement entranceBriefElement = new EntranceBriefElement();
        entranceBriefElement.setType(PayChannel.IconContentVO.TYPE_TEXT);
        entranceBriefElement.setText(ImString.get(R.string.app_timeline_entry_app_not_login_desc));
        entranceBriefElement.setFontSize(14);
        entranceBriefElement.setFontWeight("regular");
        entranceBriefElement.setFontColor("#9c9c9c");
        arrayList.add(entranceBriefElement);
        entrance.setContent(arrayList);
        return entrance;
    }

    public int hashCode() {
        int i;
        int i2 = this.status;
        int i3 = (i2 ^ (i2 >>> 32)) * 31;
        List<EntranceBriefElement> list = this.content;
        if (list != null) {
            i = list.hashCode();
        } else {
            i = 0;
        }
        return i3 + i;
    }

    public void setContent(List<EntranceBriefElement> list) {
        this.content = list;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public List<EntranceBriefElement> getContent() {
        return this.content;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }
}
