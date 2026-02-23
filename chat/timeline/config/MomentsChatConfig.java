package com.xunmeng.pinduoduo.chat.timeline.config;

import com.xunmeng.pinduoduo.chat.unifylayer.config.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MomentsChatConfig {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public enum PushSettingStatus {
        DEFAULT(1, "每1条提醒1次"),
        FIVE(2, "每5条提醒1次"),
        TEN(3, "每10条提醒1次"),
        TWENTY(4, "每20条提醒1次"),
        MUTE(5, "不提醒");
        
        public String desc;
        public int status;

        PushSettingStatus(int i, String str) {
            this.status = i;
            this.desc = str;
        }
    }

    public static String a() {
        return b.a().f(1).i();
    }

    public static String b() {
        return b.a().f(6).i();
    }
}
