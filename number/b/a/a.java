package com.xunmeng.pinduoduo.number.b.a;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends b {
    @SerializedName(BaseFragment.EXTRA_KEY_SCENE)
    private int k;
    @SerializedName("device_id")
    private String l;
    @SerializedName("operator_code")
    private String m;

    public a b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.l = str;
        }
        return this;
    }

    public a c(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.m = str;
        }
        return this;
    }

    @Override // com.xunmeng.pinduoduo.number.b.a.b
    public /* bridge */ /* synthetic */ String g() {
        return super.g();
    }

    public a a(int i) {
        this.k = i;
        return this;
    }

    public a d(boolean z) {
        super.h(z);
        return this;
    }

    public a e(int i) {
        super.i(i);
        return this;
    }

    public a f(String str) {
        super.j(str);
        return this;
    }
}
