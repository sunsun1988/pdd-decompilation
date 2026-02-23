package com.xunmeng.pinduoduo.api_login.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    @SerializedName("last_active_time")
    private long A;
    @SerializedName("mobile_id")
    private String B;
    @SerializedName("mobile_des")
    private String C;
    @SerializedName("change_login_type")
    private int D = 2;
    @SerializedName("logged_msg")
    private String E;
    @SerializedName(GroupMemberFTSPO.UID)
    private String u;
    @SerializedName("uin")
    private String v;
    @SerializedName("avatar")
    private String w;
    @SerializedName("nick_name")
    private String x;
    @SerializedName("login_app_id")
    private int y;
    @SerializedName("access_token")
    private String z;

    public String c() {
        if (this.E == null) {
            this.E = com.pushsdk.a.d;
        }
        return this.E;
    }

    public String e() {
        if (this.u == null) {
            this.u = com.pushsdk.a.d;
        }
        return this.u;
    }

    public String f() {
        if (this.v == null) {
            this.v = com.pushsdk.a.d;
        }
        return this.v;
    }

    public String h() {
        if (this.w == null) {
            this.w = com.pushsdk.a.d;
        }
        return this.w;
    }

    public String j() {
        if (this.x == null) {
            this.x = com.pushsdk.a.d;
        }
        return this.x;
    }

    public String k() {
        if (this.z == null) {
            this.z = com.pushsdk.a.d;
        }
        return this.z;
    }

    public String p() {
        if (this.B == null) {
            this.B = com.pushsdk.a.d;
        }
        return this.B;
    }

    public String r() {
        if (this.C == null) {
            this.C = com.pushsdk.a.d;
        }
        return this.C;
    }

    public b(String str, String str2, String str3, String str4, String str5, long j, int i) {
        this.u = str;
        this.v = str2;
        this.w = str3;
        this.x = str4;
        this.z = str5;
        this.A = j;
        this.y = i;
    }

    public void a(long j) {
        this.A = j;
    }

    public void b(String str) {
        this.z = str;
    }

    public void d(String str) {
        this.E = str;
    }

    public void g(String str) {
        this.w = str;
    }

    public void i(String str) {
        this.x = str;
    }

    public void n(int i) {
        this.y = i;
    }

    public void o(String str) {
        this.B = str;
    }

    public void q(String str) {
        this.C = str;
    }

    public void s(int i) {
        this.D = i;
    }

    public long l() {
        return this.A;
    }

    public int m() {
        return this.y;
    }

    public int t() {
        return this.D;
    }
}
