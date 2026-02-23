package com.xunmeng.pinduoduo.market_base_page.bean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    @SerializedName("amount")

    /* renamed from: a  reason: collision with root package name */
    public int f18088a;
    @SerializedName("red_packet_type")
    public int b;
    @SerializedName("payment_process_tips")
    public List<c> c;
    @SerializedName("bizDesc")
    public String d;
    @SerializedName("receiveTime")
    public int e;
    @SerializedName("manuId")
    public String f;
    @SerializedName("payment_icon")
    public String g;
    @SerializedName("receive_status")
    public int h;
    @SerializedName("red_packet_type_text")
    public String i;
    @SerializedName("payment_tips")
    public String j;
    @SerializedName("jump_url")
    public String k;
    @SerializedName("payment_channel_value")
    public String l;
    @SerializedName("timestamp")
    public int m;
    @SerializedName("receiving_account_text")
    private String r;
    @SerializedName("receiving_channel_text")
    private String s;

    public List<c> n() {
        List<c> list = this.c;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public String o() {
        String str = this.r;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String p() {
        String str = this.s;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean q() {
        /*
            r3 = this;
            int r0 = r3.f18088a
            r1 = 1
            if (r0 == 0) goto L48
            java.lang.String r0 = r3.l
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L48
            java.lang.String r0 = r3.j
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L48
            java.lang.String r0 = r3.g
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L1e
            goto L48
        L1e:
            java.lang.String r0 = r3.j
            if (r0 == 0) goto L48
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L48
            java.util.List<com.xunmeng.pinduoduo.market_base_page.bean.c> r0 = r3.c
            if (r0 != 0) goto L2d
            goto L48
        L2d:
            java.util.Iterator r0 = com.xunmeng.pinduoduo.aop_defensor.l.V(r0)
        L31:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L46
            java.lang.Object r2 = r0.next()
            com.xunmeng.pinduoduo.market_base_page.bean.c r2 = (com.xunmeng.pinduoduo.market_base_page.bean.c) r2
            if (r2 == 0) goto L45
            boolean r2 = r2.f()
            if (r2 == 0) goto L31
        L45:
            return r1
        L46:
            r0 = 0
            return r0
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.market_base_page.bean.e.q():boolean");
    }
}
