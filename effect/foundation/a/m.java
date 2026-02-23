package com.xunmeng.pinduoduo.effect.foundation.a;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xunmeng.effect_core_api.foundation.y;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m implements y {
    private String n;
    private com.xunmeng.pinduoduo.mmkv.a o;

    public m(String str) {
        this(MMKVModuleSource.Effect.toString(), str);
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public String a(String str, String str2) {
        return this.o.getString(str, str2);
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public int b(String str) {
        return this.o.d(str);
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public int c(String str, int i) {
        return this.o.getInt(str, i);
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public long d(String str) {
        return this.o.e(str);
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public long e(String str, long j) {
        return this.o.getLong(str, j);
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public boolean f(String str, boolean z) {
        return this.o.getBoolean(str, z);
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public String[] g() {
        return this.o.i();
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public SharedPreferences.Editor h(String str, String str2) {
        return this.o.putString(str, str2);
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public SharedPreferences.Editor i(String str, int i) {
        return this.o.putInt(str, i);
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public SharedPreferences.Editor j(String str, long j) {
        return this.o.putLong(str, j);
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public SharedPreferences.Editor k(String str, boolean z) {
        return this.o.putBoolean(str, z);
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public SharedPreferences.Editor l(String str) {
        return this.o.remove(str);
    }

    @Override // com.xunmeng.effect_core_api.foundation.y
    public SharedPreferences.Editor m() {
        return this.o.clear();
    }

    public m(String str, String str2) {
        MMKVModuleSource mMKVModuleSource;
        this.n = str2;
        if (!TextUtils.isEmpty(str)) {
            mMKVModuleSource = MMKVModuleSource.valueOf(str);
        } else {
            mMKVModuleSource = null;
        }
        if (mMKVModuleSource == null) {
            if (!com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().f()) {
                mMKVModuleSource = MMKVModuleSource.Effect;
            } else {
                throw new RuntimeException("MMKV Module source set Error !");
            }
        }
        this.o = MMKVCompat.m(mMKVModuleSource, str2, false);
    }
}
