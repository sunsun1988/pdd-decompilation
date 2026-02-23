package com.xunmeng.pinduoduo.deprecated.chat.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatSuggestionResponse {
    @SerializedName("click_action_list")
    private List<ClickAction> clickActionList;
    private List<String> list;
    private List<List<Integer>> mark;

    public List<String> getList() {
        if (this.list == null) {
            this.list = new ArrayList(0);
        }
        return this.list;
    }

    public List<List<Integer>> getMark() {
        if (this.mark == null) {
            this.mark = new ArrayList(0);
        }
        return this.mark;
    }

    public boolean isValid() {
        int u = l.u(getList());
        if (u > 0 && u == l.u(getMark())) {
            return true;
        }
        return false;
    }

    public List<ClickAction> getClickActionList() {
        return this.clickActionList;
    }
}
