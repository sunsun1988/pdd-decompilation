package com.xunmeng.pinduoduo.mmkv;

import android.content.SharedPreferences;
import android.os.Parcelable;
import com.tencent.mmkv.MMKVDataWithCode;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface a extends SharedPreferences, SharedPreferences.Editor {
    int a(SharedPreferences sharedPreferences);

    String b(String str);

    Set<String> c(String str);

    SharedPreferences.Editor clear();

    int d(String str);

    long e(String str);

    float f(String str);

    boolean g(String str);

    @Override // android.content.SharedPreferences
    boolean getBoolean(String str, boolean z);

    @Override // android.content.SharedPreferences
    float getFloat(String str, float f);

    @Override // android.content.SharedPreferences
    int getInt(String str, int i);

    @Override // android.content.SharedPreferences
    long getLong(String str, long j);

    @Override // android.content.SharedPreferences
    String getString(String str, String str2);

    @Override // android.content.SharedPreferences
    Set<String> getStringSet(String str, Set<String> set);

    double h(String str, double d);

    String[] i();

    SharedPreferences.Editor j(String str, double d);

    <T extends Parcelable> T k(String str, Class<T> cls);

    long l();

    void m();

    boolean n(String str, Parcelable parcelable);

    boolean o(String str, String str2);

    MMKVDataWithCode p(String str, boolean z);

    SharedPreferences.Editor putBoolean(String str, boolean z);

    SharedPreferences.Editor putFloat(String str, float f);

    SharedPreferences.Editor putInt(String str, int i);

    SharedPreferences.Editor putLong(String str, long j);

    SharedPreferences.Editor putString(String str, String str2);

    SharedPreferences.Editor putStringSet(String str, Set<String> set);

    MMKVDataWithCode q(String str, String str2);

    MMKVDataWithCode r(String str, boolean z);

    SharedPreferences.Editor remove(String str);

    MMKVDataWithCode s(String str, String str2);

    MMKVDataWithCode t(String str, long j);

    MMKVDataWithCode u(String str, long j);

    MMKVDataWithCode v(String str, int i);

    MMKVDataWithCode w(String str, int i);

    void x();
}
