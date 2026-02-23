package com.xunmeng.pinduoduo.number.b.b;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("auth")

    /* renamed from: a  reason: collision with root package name */
    public int f18599a;
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
    public List<C0762a> b = new ArrayList();
    @SerializedName("grey")
    private b h = new b();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.number.b.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0762a {
        @SerializedName("ticket")

        /* renamed from: a  reason: collision with root package name */
        public String f18600a;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        public String b;
        @SerializedName("params")
        public Map<String, String> c;
        @SerializedName("decrypt_algo")
        public String d;
        @SerializedName("decrypt_key")
        public String e;
        @SerializedName("target_code")
        public String f;
        @SerializedName("response_result_pattern")
        public String g;
        @SerializedName("response_data_pattern")
        public String h;
        @SerializedName("decrypt_data_pattern")
        public String i;
        @SerializedName("decrypt_operator_type_pattern")
        public String j;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("login")

        /* renamed from: a  reason: collision with root package name */
        public int f18601a;
        @SerializedName("local_fill")
        public int b = 1;
        @SerializedName("bind")
        public int c;
    }

    public boolean c() {
        if (this.f18599a == 1) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.h.f18601a == 1) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.h.c == 1) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.h.b == 1) {
            return true;
        }
        return false;
    }

    public boolean f() {
        if (c() && (d() || e())) {
            return true;
        }
        return false;
    }
}
