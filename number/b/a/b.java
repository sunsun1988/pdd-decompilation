package com.xunmeng.pinduoduo.number.b.a;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class b {
    @SerializedName("ext")

    /* renamed from: a  reason: collision with root package name */
    private a f18597a = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z) {
        this.f18597a.f18598a = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(int i) {
        this.f18597a.b = i;
    }

    public String g() {
        return JSONFormatUtils.toJson(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f18597a.c = str;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class a {
        @SerializedName("data_switch")

        /* renamed from: a  reason: collision with root package name */
        boolean f18598a;
        @SerializedName("network")
        int b;
        @SerializedName("cellular_type")
        String c;

        private a() {
        }
    }
}
