package com.xunmeng.pinduoduo.p.a;

import android.content.SharedPreferences;
import android.os.Parcelable;
import android.text.TextUtils;
import com.aimi.android.common.e.d;
import com.tencent.mmkv.MMKVDataWithCode;
import com.xunmeng.core.log.Logger;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.pinduoduo.mmkv.a {
    private final com.xunmeng.pinduoduo.mmkv.a y = com.xunmeng.pinduoduo.ag.a.d("app_chat", true, "CS");

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public Set<String> c(String str) {
        A(str, null);
        return this.y.c(str);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public int d(String str) {
        B(str, 0);
        return this.y.d(str);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public float f(String str) {
        D(str, 0.0f);
        return this.y.f(str);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public boolean g(String str) {
        E(str, false);
        return this.y.g(str);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public String[] i() {
        return new String[0];
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f) {
        D(str, 0.0f);
        return this.y.putFloat(str, f);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i) {
        B(str, 0);
        return this.y.putInt(str, i);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        A(str, null);
        return this.y.putStringSet(str, set);
    }

    private void A(String str, Set<String> set) {
        if (!this.y.contains(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Q3", "0", str);
            if (d.a().c(str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Q4", "0", str);
                Set<String> k = d.a().k(str, set);
                if (k != null && k.size() > 0) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Qr", "0", k.toString());
                    this.y.putStringSet(str, k);
                }
                d.a().l().remove(str).apply();
            }
        }
    }

    private void B(String str, int i) {
        if (!this.y.contains(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Qs", "0", str);
            if (d.a().c(str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072QB", "0", str);
                this.y.putInt(str, d.a().h(str, i));
                d.a().l().remove(str).apply();
            }
        }
    }

    private void C(String str, long j) {
        if (!this.y.contains(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072QC", "0", str);
            if (d.a().c(str)) {
                this.y.putLong(str, d.a().e(str, j));
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072QD", "0", str);
                d.a().l().remove(str).apply();
            }
        }
    }

    private void D(String str, float f) {
        if (!this.y.contains(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072QX", "0", str);
            if (d.a().c(str)) {
                this.y.putFloat(str, d.a().g(str, f));
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072QY", "0", str);
                d.a().l().remove(str).apply();
            }
        }
    }

    private void E(String str, boolean z) {
        if (!this.y.contains(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072R6", "0", str);
            if (d.a().c(str)) {
                this.y.putBoolean(str, d.a().f(str, z));
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072R7", "0", str);
                d.a().l().remove(str).apply();
            }
        }
    }

    private void z(String str, String str2) {
        if (!this.y.contains(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072PS", "0", str);
            if (d.a().c(str)) {
                String i = d.a().i(str, str2);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Q2", "0", i);
                if (!TextUtils.isEmpty(i)) {
                    this.y.putString(str, i);
                }
                d.a().l().remove(str).apply();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public int a(SharedPreferences sharedPreferences) {
        return this.y.a(sharedPreferences);
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        this.y.apply();
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public String b(String str) {
        z(str, com.pushsdk.a.d);
        return this.y.b(str);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        return this.y.clear();
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        return this.y.commit();
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return this.y.g(str);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public long e(String str) {
        C(str, 0L);
        return this.y.e(str);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this.y.edit();
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return this.y.getAll();
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public long getLong(String str, long j) {
        C(str, 0L);
        return this.y.getLong(str, j);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public double h(String str, double d) {
        return this.y.h(str, d);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public SharedPreferences.Editor j(String str, double d) {
        return this.y.j(str, d);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j) {
        C(str, 0L);
        return this.y.putLong(str, j);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        z(str, com.pushsdk.a.d);
        return this.y.putString(str, str2);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.y.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        return this.y.remove(str);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.y.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        E(str, z);
        return this.y.getBoolean(str, z);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        D(str, f);
        return this.y.getFloat(str, f);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public int getInt(String str, int i) {
        B(str, i);
        return this.y.getInt(str, i);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public String getString(String str, String str2) {
        z(str, str2);
        return this.y.getString(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        A(str, set);
        return this.y.getStringSet(str, set);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public Parcelable k(String str, Class cls) {
        return com.xunmeng.pinduoduo.mmkv.b.a(this, str, cls);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public long l() {
        return com.xunmeng.pinduoduo.mmkv.b.b(this);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public boolean n(String str, Parcelable parcelable) {
        return com.xunmeng.pinduoduo.mmkv.b.d(this, str, parcelable);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public boolean o(String str, String str2) {
        return com.xunmeng.pinduoduo.mmkv.b.e(this, str, str2);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode p(String str, boolean z) {
        return com.xunmeng.pinduoduo.mmkv.b.f(this, str, z);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        E(str, z);
        return this.y.putBoolean(str, z);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode q(String str, String str2) {
        return com.xunmeng.pinduoduo.mmkv.b.g(this, str, str2);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode r(String str, boolean z) {
        return com.xunmeng.pinduoduo.mmkv.b.h(this, str, z);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode s(String str, String str2) {
        return com.xunmeng.pinduoduo.mmkv.b.i(this, str, str2);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode t(String str, long j) {
        return com.xunmeng.pinduoduo.mmkv.b.j(this, str, j);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode u(String str, long j) {
        return com.xunmeng.pinduoduo.mmkv.b.k(this, str, j);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode v(String str, int i) {
        return com.xunmeng.pinduoduo.mmkv.b.l(this, str, i);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode w(String str, int i) {
        return com.xunmeng.pinduoduo.mmkv.b.m(this, str, i);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public void m() {
        com.xunmeng.pinduoduo.mmkv.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public void x() {
        com.xunmeng.pinduoduo.mmkv.b.n(this);
    }
}
