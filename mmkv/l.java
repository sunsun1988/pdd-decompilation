package com.xunmeng.pinduoduo.mmkv;

import android.content.SharedPreferences;
import android.os.Parcelable;
import com.tencent.mmkv.MMKVDataWithCode;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class l implements a {
    private final h A;
    private final String B;
    private final boolean C;
    private final a y = new j();
    private a z = null;

    private a D() {
        if (MMKVCompat.b == null) {
            return this.y;
        }
        if (this.z == null) {
            this.z = MMKVCompat.q(this.A, this.B, this.C);
        }
        return this.z;
    }

    public l(h hVar, String str, boolean z) {
        this.A = hVar;
        this.B = str;
        this.C = z;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public int a(SharedPreferences sharedPreferences) {
        return D().a(sharedPreferences);
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        D().apply();
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public String b(String str) {
        return D().b(str);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public Set<String> c(String str) {
        return D().c(str);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        return D().clear();
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        return D().commit();
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return D().contains(str);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public int d(String str) {
        return D().d(str);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public long e(String str) {
        return D().e(str);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return D().edit();
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public float f(String str) {
        return D().f(str);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public boolean g(String str) {
        return D().g(str);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return D().getAll();
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return D().getBoolean(str, z);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return D().getFloat(str, f);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public int getInt(String str, int i) {
        return D().getInt(str, i);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public long getLong(String str, long j) {
        return D().getLong(str, j);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public String getString(String str, String str2) {
        return D().getString(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return D().getStringSet(str, set);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public double h(String str, double d) {
        return D().h(str, d);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public String[] i() {
        return D().i();
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public SharedPreferences.Editor j(String str, double d) {
        return D().j(str, d);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public <T extends Parcelable> T k(String str, Class<T> cls) {
        return (T) D().k(str, cls);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public long l() {
        return D().l();
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public void m() {
        D().m();
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public boolean n(String str, Parcelable parcelable) {
        return D().n(str, parcelable);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public boolean o(String str, String str2) {
        return D().o(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode p(String str, boolean z) {
        return D().p(str, z);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        return D().putBoolean(str, z);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f) {
        return D().putFloat(str, f);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i) {
        return D().putInt(str, i);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j) {
        return D().putLong(str, j);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        return D().putString(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        return D().putStringSet(str, set);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode q(String str, String str2) {
        return D().q(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode r(String str, boolean z) {
        return D().r(str, z);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        D().registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        return D().remove(str);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode s(String str, String str2) {
        return D().s(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode t(String str, long j) {
        return D().t(str, j);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode u(String str, long j) {
        return D().u(str, j);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        D().unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode v(String str, int i) {
        return D().v(str, i);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode w(String str, int i) {
        return D().w(str, i);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public void x() {
        D().x();
    }
}
