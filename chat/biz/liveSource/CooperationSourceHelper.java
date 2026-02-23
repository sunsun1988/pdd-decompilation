package com.xunmeng.pinduoduo.chat.biz.liveSource;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CooperationSourceHelper {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class CooperationContext implements Serializable {
        private String content;
        public String sourceMallId;
        public String token;
        public int type;

        public String getContent() {
            return CooperationSourceHelper.a(this.type);
        }
    }

    public static String a(int i) {
        if (i == 1) {
            return "[个人名片]";
        }
        return "[商家名片]";
    }
}
