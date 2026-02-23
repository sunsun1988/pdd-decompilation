package com.xunmeng.pinduoduo.deprecated.chat.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.api.entity.chat.BaseInfo;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CustomerServiceEntranceInfo implements BaseInfo {
    @SerializedName("btn_list")
    private List<BtnInfo> btnList;
    private String hint;
    private String title;
    @SerializedName("title_icon")
    private String titleIcon;

    public List<BtnInfo> getBtnList() {
        if (this.btnList == null) {
            this.btnList = new ArrayList(0);
        }
        return this.btnList;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class BtnInfo {
        public static final int TYPE_ARTIFICIAL_SERVICE = 1;
        public static final int TYPE_HOTSLINE_SERVICE = 2;
        public static final int TYPE_ROBOT_SERVICE = 0;
        @SerializedName("click_action")
        private ClickAction clickAction;
        private String icon;
        @SerializedName("sub_text")
        private String subText;
        private String text;
        private int type;

        public ClickAction getClickAction() {
            return this.clickAction;
        }

        public String getIcon() {
            return this.icon;
        }

        public String getSubText() {
            return this.subText;
        }

        public String getText() {
            return this.text;
        }

        public int getType() {
            return this.type;
        }
    }

    public String getHint() {
        return this.hint;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTitleIcon() {
        return this.titleIcon;
    }
}
