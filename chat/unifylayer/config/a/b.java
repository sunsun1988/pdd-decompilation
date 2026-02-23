package com.xunmeng.pinduoduo.chat.unifylayer.config.a;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static String c;

    /* renamed from: a  reason: collision with root package name */
    String f13026a;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f13027a;
        public String b;
        public String c;

        public String toString() {
            return com.xunmeng.pinduoduo.aop_defensor.h.h("{\"business_id\":\"%s\",\"image_bucket_tag\":\"%s\",\"video_bucket_tag\":\"%s\"}", this.f13027a, this.b, this.c);
        }

        public a(String str, String str2, String str3) {
            this.f13027a = str;
            this.b = str2;
            this.c = str3;
        }
    }

    private String d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a("app_mall_chat_new", "chat-pic-mall-user-v1", "idaho-api-video"));
        arrayList.add(new a("app_platform_chat_new", "chat-pic-platform-user-v1", "idaho-api-video"));
        arrayList.add(new a("app_logistics_chat_new", "chat-pic-logistics-user-v1", "idaho-api-video"));
        if (com.xunmeng.pinduoduo.chat.base.c.a.l()) {
            arrayList.add(new a("app_liaoliao_chat_new", "chat-pic-circle-user-v1", "chat-video-circle-user-v1"));
        } else {
            arrayList.add(new a("app_liaoliao_chat_new", "chat-pic-circle-user-v1", "idaho-api-video"));
        }
        arrayList.add(new a("app_liaoliao_group_new", "chat-pic-circle-group-v1", "idaho-api-video"));
        arrayList.add(new a("app_daren_chat_new", "chat-pic-private-user-v1", "idaho-api-video"));
        arrayList.add(new a("app_doctor_chat_new", "chat-pic-medical-user-v1", "idaho-api-video"));
        StringBuilder sb = new StringBuilder("{\"bucket_tag_array\":[");
        for (int i = 0; i < l.u(arrayList); i++) {
            sb.append(((a) l.y(arrayList, i)).toString());
            if (i != l.u(arrayList) - 1) {
                sb.append(",");
            }
        }
        sb.append("]}");
        return sb.toString();
    }

    public b(String str) {
        this.f13026a = str + "_new";
        if (TextUtils.isEmpty(c)) {
            c = d();
        }
    }

    public String b(int i, String str) {
        String asString;
        String str2 = null;
        try {
            com.google.gson.g asJsonArray = ((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.apollo.a.l().y("chat.upload_bucket_config", c), JsonObject.class)).getAsJsonArray("bucket_tag_array");
            if (asJsonArray != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= asJsonArray.f()) {
                        break;
                    }
                    JsonElement g = asJsonArray.g(i2);
                    if (g instanceof JsonObject) {
                        JsonObject jsonObject = (JsonObject) g;
                        if (TextUtils.equals(jsonObject.get("business_id").getAsString(), this.f13026a)) {
                            if (i == 0) {
                                asString = jsonObject.get("image_bucket_tag").getAsString();
                            } else if (i == 1) {
                                asString = jsonObject.get("video_bucket_tag").getAsString();
                            }
                            str2 = asString;
                        }
                    }
                    i2++;
                }
            }
        } catch (Throwable th) {
            PLog.e("BucketTagCenter", "jsonObject error ", th);
        }
        if (!TextUtils.isEmpty(str2) && !l.S("null", str2)) {
            str = str2;
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007335", "0");
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007336\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", this.f13026a, Integer.valueOf(i), str);
        return str;
    }
}
