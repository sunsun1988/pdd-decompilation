package com.xunmeng.pinduoduo.deprecated.chat.entity;

import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class TopAction {
    private ClickAction click_action;
    private int hide;
    private boolean high_light;
    private String icon;
    private String text;
    private String type;

    public ClickAction getClick_action() {
        if (this.click_action == null) {
            this.click_action = new ClickAction();
        }
        return this.click_action;
    }

    public void setClick_action(ClickAction clickAction) {
        this.click_action = clickAction;
    }

    public void setHide(int i) {
        this.hide = i;
    }

    public void setHigh_light(boolean z) {
        this.high_light = z;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public int getHide() {
        return this.hide;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getText() {
        return this.text;
    }

    public String getType() {
        return this.type;
    }

    public boolean isHighLightStatus() {
        return this.high_light;
    }

    public boolean isHigh_light() {
        return this.high_light;
    }
}
