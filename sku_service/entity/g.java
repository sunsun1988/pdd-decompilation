package com.xunmeng.pinduoduo.sku_service.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21748a;
    @SerializedName("type")
    public String b;
    @SerializedName("sku_id")
    public String c;
    @SerializedName("spec_key_name")
    public String d;
    public String e;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    public String f;
    @SerializedName("trans_datas")
    public JsonElement g;
    @SerializedName("show_content")
    private List<k> j;
    @SerializedName("imp_tracks")
    private List<a> k;

    public a i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21748a, false, 13520);
        if (c.f1422a) {
            return (a) c.b;
        }
        List<a> list = this.k;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            return (a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, 0);
        }
        return null;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("page_el_sn")

        /* renamed from: a  reason: collision with root package name */
        public String f21749a;
        @SerializedName("extra")
        private Map<String, JsonElement> c;

        public Map<String, JsonElement> b() {
            return this.c;
        }
    }

    public List<k> h() {
        return this.j;
    }
}
