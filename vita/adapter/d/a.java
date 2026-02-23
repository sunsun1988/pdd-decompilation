package com.xunmeng.pinduoduo.vita.adapter.d;

import android.content.SharedPreferences;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.pinduoduo.arch.vita.p.a {
    private final com.xunmeng.pinduoduo.mmkv.a g;

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a
    public String a(String str) {
        return this.g.b(str);
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        this.g.apply();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a
    public String[] b() {
        return this.g.i();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a
    public Set<String> c(String str) {
        return this.g.c(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        return this.g.clear();
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        return this.g.commit();
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return this.g.contains(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a
    public int d(String str) {
        return this.g.d(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a
    public long e(String str) {
        return this.g.e(str);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this.g.edit();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a
    public boolean f(String str) {
        return this.g.g(str);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return this.g.getAll();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return this.g.getBoolean(str, z);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return this.g.getFloat(str, f);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences
    public int getInt(String str, int i) {
        return this.g.getInt(str, i);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences
    public long getLong(String str, long j) {
        return this.g.getLong(str, j);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences
    public String getString(String str, String str2) {
        return this.g.getString(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return this.g.getStringSet(str, set);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        return this.g.putBoolean(str, z);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f) {
        return this.g.putFloat(str, f);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i) {
        return this.g.putInt(str, i);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j) {
        return this.g.putLong(str, j);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        return this.g.putString(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        return this.g.putStringSet(str, set);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.g.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.p.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        return this.g.remove(str);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.g.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    public a(com.xunmeng.pinduoduo.mmkv.a aVar) {
        this.g = aVar;
    }
}
