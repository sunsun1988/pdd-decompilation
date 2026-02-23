package com.xunmeng.pinduoduo.deprecated.chat.entity;

import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.response.SuccessResponse;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatSopRunnableResponse extends SuccessResponse {
    private SopResult result;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class AlertEntity {
        private Item item;
        private String text;

        public AlertEntity() {
        }

        public Item getItem() {
            return this.item;
        }

        public String getText() {
            return this.text;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class Item {
        private ClickAction click_action;
        private String text;

        public Item() {
        }

        public ClickAction getClick_action() {
            return this.click_action;
        }

        public String getText() {
            return this.text;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class SopResult {
        private AlertEntity alert;
        private boolean runnable;
        private int show_type;

        public SopResult() {
        }

        public AlertEntity getAlert() {
            return this.alert;
        }

        public int getShow_type() {
            return this.show_type;
        }

        public boolean isRunnable() {
            return this.runnable;
        }
    }

    public SopResult getResult() {
        return this.result;
    }
}
