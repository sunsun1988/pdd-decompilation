package com.xunmeng.pinduoduo.effect_plgx;

import android.content.SharedPreferences;
import com.xunmeng.effect_core_api.foundation.d;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EMMKV {

    /* renamed from: a  reason: collision with root package name */
    private final String f14524a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EMMKV(String str) {
        this.f14524a = str;
    }

    public void clear() {
        d.a().MMKV(this.f14524a).m();
    }

    public String[] getAllKeys() {
        return d.a().MMKV(this.f14524a).g();
    }

    public boolean getBoolean(String str, boolean z) {
        return d.a().MMKV(this.f14524a).f(str, z);
    }

    public int getInt(String str, int i) {
        return d.a().MMKV(this.f14524a).c(str, i);
    }

    public long getLong(String str) {
        return d.a().MMKV(this.f14524a).d(str);
    }

    public String getString(String str, String str2) {
        return d.a().MMKV(this.f14524a).a(str, str2);
    }

    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        return d.a().MMKV(this.f14524a).k(str, z);
    }

    public SharedPreferences.Editor putInt(String str, int i) {
        return d.a().MMKV(this.f14524a).i(str, i);
    }

    public void putLong(String str, long j) {
        d.a().MMKV(this.f14524a).j(str, j);
    }

    public SharedPreferences.Editor putString(String str, String str2) {
        return d.a().MMKV(this.f14524a).h(str, str2);
    }

    public void remove(String str) {
        d.a().MMKV(this.f14524a).l(str);
    }
}
