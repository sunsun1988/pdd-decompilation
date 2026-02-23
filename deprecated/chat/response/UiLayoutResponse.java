package com.xunmeng.pinduoduo.deprecated.chat.response;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a;
import com.xunmeng.pinduoduo.deprecated.chat.entity.TopAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class UiLayoutResponse {
    private int request_id;
    private String response;
    private String result;
    private UI ui;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class UI {
        private List<TopAction> bottom_button;
        private int version;

        public List<TopAction> getBottom_button() {
            List<TopAction> list = this.bottom_button;
            if (list == null) {
                this.bottom_button = new ArrayList(0);
            } else if (l.u(list) > 0) {
                Iterator V = l.V(this.bottom_button);
                do {
                    TopAction topAction = (TopAction) V.next();
                    if (topAction != null && !a.c(topAction.getClick_action().getName())) {
                        V.remove();
                    }
                } while (V.hasNext());
            }
            return this.bottom_button;
        }

        public void setBottom_button(List<TopAction> list) {
            this.bottom_button = list;
        }

        public void setVersion(int i) {
            this.version = i;
        }

        public int getVersion() {
            return this.version;
        }
    }

    public UI getUi() {
        if (this.ui == null) {
            this.ui = new UI();
        }
        return this.ui;
    }

    public void setRequest_id(int i) {
        this.request_id = i;
    }

    public void setResponse(String str) {
        this.response = str;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public void setUi(UI ui) {
        this.ui = ui;
    }

    public int getRequest_id() {
        return this.request_id;
    }

    public String getResponse() {
        return this.response;
    }

    public String getResult() {
        return this.result;
    }
}
