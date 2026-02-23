package com.xunmeng.pinduoduo.permission.scene_manager;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r {
    @SerializedName("permission_relations")

    /* renamed from: a  reason: collision with root package name */
    public List<b> f19067a;
    @SerializedName("scene_relations")
    public List<c> b;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("description")

        /* renamed from: a  reason: collision with root package name */
        public String f19068a;
        @SerializedName(BaseFragment.EXTRA_KEY_SCENE)
        public String b;
        @SerializedName("devices")
        public List<String> c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("permission_id")

        /* renamed from: a  reason: collision with root package name */
        public String f19069a;
        @SerializedName("permissions")
        public List<d> b;
        @SerializedName("scenes")
        public List<a> c;
        @SerializedName("default_switch")
        public boolean d;
        @SerializedName("min_sdk_version")
        public int e;
        @SerializedName("popup_title")
        public String f;
        @SerializedName("popup_icon")
        public String g;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {
        @SerializedName(BaseFragment.EXTRA_KEY_SCENE)

        /* renamed from: a  reason: collision with root package name */
        public String f19070a;
        @SerializedName("sub_scenes")
        public List<String> b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class d {
        @SerializedName("min_version")

        /* renamed from: a  reason: collision with root package name */
        public int f19071a;
        @SerializedName("max_version")
        public int b;
        @SerializedName("permission")
        public String c;
    }
}
