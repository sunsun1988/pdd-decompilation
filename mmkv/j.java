package com.xunmeng.pinduoduo.mmkv;

import android.content.SharedPreferences;
import android.os.Parcelable;
import com.tencent.mmkv.MMKVDataWithCode;
import com.xunmeng.pinduoduo.basekit.util.o;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j implements a {
    @Override // com.xunmeng.pinduoduo.mmkv.a
    public String[] i() {
        return new String[0];
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public Set<String> c(String str) {
        return new HashSet();
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        if (!MMKVCompat.g) {
            return new HashMap();
        }
        throw new UnsupportedOperationException("getAll Not implement in MMKV");
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public String getString(String str, String str2) {
        return o.a(str2);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return o.c(set);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode p(String str, boolean z) {
        return b.f(this, str, z);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode q(String str, String str2) {
        return b.g(this, str, str2);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode r(String str, boolean z) {
        return b.h(this, str, z);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode s(String str, String str2) {
        return b.i(this, str, str2);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode t(String str, long j) {
        return b.j(this, str, j);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode u(String str, long j) {
        return b.k(this, str, j);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode v(String str, int i) {
        return b.l(this, str, i);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode w(String str, int i) {
        return b.m(this, str, i);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return 0.0f;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public int getInt(String str, int i) {
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public long getLong(String str, long j) {
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public double h(String str, double d) {
        return 0.0d;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public SharedPreferences.Editor j(String str, double d) {
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public <T extends Parcelable> T k(String str, Class<T> cls) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public boolean n(String str, Parcelable parcelable) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public boolean o(String str, String str2) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f) {
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i) {
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j) {
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        return false;
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public long l() {
        return -1L;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public void m() {
        b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public void x() {
        b.n(this);
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public int a(SharedPreferences sharedPreferences) {
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public String b(String str) {
        return com.pushsdk.a.d;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public int d(String str) {
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public long e(String str) {
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public float f(String str) {
        return 0.0f;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public boolean g(String str) {
        return false;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        return this;
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }
}
