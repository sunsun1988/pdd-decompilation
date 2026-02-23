package com.xunmeng.pinduoduo.checkout_core.data;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static String f13177a = "oversae";
    @SerializedName("un_selected_text")
    public String b;
    @SerializedName("disable_default_select")
    public boolean c;
    @SerializedName("disable_force_select")
    public boolean d;
    @SerializedName("cell_bar_key")
    public String e;
    @SerializedName("un_select_dialog_vo")
    public JsonElement f;
    @SerializedName("switch_color")
    public String g;
    @SerializedName("is_pay_channel")
    public boolean h;
    @SerializedName("protocol_v2")
    private List<a> k;
    @SerializedName("pay_channels")
    private List<String> l;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("color")

        /* renamed from: a  reason: collision with root package name */
        public String f13179a;
        @SerializedName("title")
        public String b;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        public String c;
        @SerializedName("dialog_title")
        public String d;
    }

    public List<a> i() {
        return this.k;
    }

    public List<String> j() {
        return this.l;
    }
}
