package com.xunmeng.pinduoduo.chat.api.entity.chat;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RichText {
    public static final String SINGLE_ELEMENT = "single_element";
    public static final String TEXT_WITH_MENU_ITEMS = "text_with_menu_items";
    private static final long serialVersionUID = -5308753385561736729L;
    private List<RichTextItem> content;
    private String template;
    private float version;

    public void setVersion(int i) {
        this.version = i;
    }

    public boolean containsCallPhone() {
        List<RichTextItem> list = this.content;
        if (list != null && l.u(list) > 0) {
            Iterator V = l.V(this.content);
            while (V.hasNext()) {
                ClickAction click_action = ((RichTextItem) V.next()).getClick_action();
                if (click_action != null && l.R("pop_phone_call", click_action.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<RichTextItem> getContent() {
        if (this.content == null) {
            this.content = new ArrayList(0);
        }
        return this.content;
    }

    public boolean isSupportTemplate() {
        if (!l.R(TEXT_WITH_MENU_ITEMS, this.template) && !l.R(SINGLE_ELEMENT, this.template)) {
            return false;
        }
        return true;
    }

    public boolean isSupportVersion() {
        if (this.version < 2.0f) {
            return true;
        }
        return false;
    }

    public void setContent(List<RichTextItem> list) {
        this.content = list;
    }

    public void setTemplate(String str) {
        this.template = str;
    }
}
