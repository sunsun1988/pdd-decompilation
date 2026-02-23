package com.xunmeng.pinduoduo.chat.unifylayer.config.a;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends e {
    private String l;

    public static int j() {
        JsonObject m = m();
        if (m.has("group_max_num")) {
            return m.get("group_max_num").getAsInt();
        }
        return CommandConfig.VIDEO_DUMP;
    }

    public static int k() {
        JsonObject m = m();
        if (m.has("group_add_max_num")) {
            return m.get("group_add_max_num").getAsInt();
        }
        return 50;
    }

    private static JsonObject m() {
        JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.apollo.a.l().y("moments_group_config", com.pushsdk.a.d), JsonObject.class);
        if (jsonObject == null) {
            return new JsonObject();
        }
        return jsonObject;
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.config.a.e, com.xunmeng.pinduoduo.chat.unifylayer.config.a
    public String c() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_liaoliao_group_use_new_bucket", true)) {
            return new b("app_liaoliao_group").b(0, "chat-pic-circle-group-v1");
        }
        return super.c();
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.config.a.e, com.xunmeng.pinduoduo.chat.unifylayer.config.c
    public String i() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_config_set_default_identifier", true)) {
            if (com.aimi.android.common.auth.b.K()) {
                String str = com.aimi.android.common.auth.b.N() + "_timeline_group_";
                this.l = str;
                return str;
            } else if (!TextUtils.isEmpty(this.l)) {
                return this.l;
            } else {
                return com.aimi.android.common.auth.b.N() + "_timeline_group_";
            }
        }
        return com.aimi.android.common.auth.b.N() + "_timeline_group_";
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.config.a.e, com.xunmeng.pinduoduo.chat.unifylayer.config.c
    public int e() {
        return 16;
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.config.a.e, com.xunmeng.pinduoduo.chat.unifylayer.config.c
    public int f() {
        return 4;
    }
}
