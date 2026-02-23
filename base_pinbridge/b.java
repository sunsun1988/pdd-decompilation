package com.xunmeng.pinduoduo.base_pinbridge;

import android.app.PddActivityThread;
import android.content.SharedPreferences;
import android.os.Parcelable;
import com.tencent.mmkv.MMKVDataWithCode;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static com.xunmeng.pinduoduo.mmkv.a b;
    private static volatile boolean c;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a implements com.xunmeng.pinduoduo.mmkv.a {
        private final com.xunmeng.pinduoduo.mmkv.a y;
        private final com.xunmeng.pinduoduo.mmkv.a z;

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
            return this.y.b(str);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a
        public Set<String> c(String str) {
            return this.y.c(str);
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
            return this.y.contains(str);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a
        public int d(String str) {
            return this.y.d(str);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a
        public long e(String str) {
            return this.y.e(str);
        }

        @Override // android.content.SharedPreferences
        public SharedPreferences.Editor edit() {
            return this.y.edit();
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a
        public float f(String str) {
            return this.y.f(str);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a
        public boolean g(String str) {
            return this.y.g(str);
        }

        @Override // android.content.SharedPreferences
        public Map<String, ?> getAll() {
            return this.y.getAll();
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
        public boolean getBoolean(String str, boolean z) {
            return this.y.getBoolean(str, z);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
        public float getFloat(String str, float f) {
            return this.y.getFloat(str, f);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
        public int getInt(String str, int i) {
            return this.y.getInt(str, i);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
        public long getLong(String str, long j) {
            return this.y.getLong(str, j);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
        public String getString(String str, String str2) {
            return this.y.getString(str, str2);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
        public Set<String> getStringSet(String str, Set<String> set) {
            return this.y.getStringSet(str, set);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a
        public double h(String str, double d) {
            return this.y.h(str, d);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a
        public String[] i() {
            return this.y.i();
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a
        public SharedPreferences.Editor j(String str, double d) {
            return this.y.j(str, d);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z) {
            return this.y.putBoolean(str, z);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f) {
            return this.y.putFloat(str, f);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i) {
            return this.y.putInt(str, i);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j) {
            return this.y.putLong(str, j);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            try {
                if (str.equals("setting_background_play_setting")) {
                    this.z.putInt(str, Integer.parseInt(str2));
                } else if (str.equals("setting_auto_save_album_enable") || str.equals("setting_improve_call_quality")) {
                    com.xunmeng.pinduoduo.mmkv.a aVar = this.z;
                    boolean z = true;
                    if (Integer.parseInt(str2) != 1) {
                        z = false;
                    }
                    aVar.putBoolean(str, z);
                }
            } catch (Throwable unused) {
                Logger.logE("MigrationMMKV", "putString failed key:" + str + " value:" + str2, "0");
            }
            return this.y.putString(str, str2);
        }

        @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            return this.y.putStringSet(str, set);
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

        public a(com.xunmeng.pinduoduo.mmkv.a aVar, com.xunmeng.pinduoduo.mmkv.a aVar2) {
            this.y = aVar2;
            this.z = aVar;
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

    public static com.xunmeng.pinduoduo.mmkv.a a(String str) {
        com.xunmeng.pinduoduo.mmkv.a c2 = com.xunmeng.pinduoduo.ag.a.c(str, true, PddActivityThread.currentApplication().getFilesDir().getAbsolutePath() + "/HybridMMKV", "HX");
        if (l.R("Live", str)) {
            d(c2);
            com.xunmeng.pinduoduo.mmkv.a aVar = b;
            if (aVar != null) {
                return new a(aVar, c2);
            }
        }
        return c2;
    }

    private static synchronized void d(com.xunmeng.pinduoduo.mmkv.a aVar) {
        String str;
        String str2;
        synchronized (b.class) {
            if (!c) {
                com.xunmeng.pinduoduo.mmkv.a o = MMKVCompat.o(MMKVModuleSource.Live, "live_setting");
                int i = o.getInt("setting_background_play_setting", 1);
                boolean z = o.getBoolean("setting_auto_save_album_enable", true);
                boolean z2 = o.getBoolean("setting_improve_call_quality", true);
                aVar.putString("setting_background_play_setting", i + com.pushsdk.a.d);
                if (z) {
                    str = "1";
                } else {
                    str = "0";
                }
                aVar.putString("setting_auto_save_album_enable", str);
                if (z2) {
                    str2 = "1";
                } else {
                    str2 = "0";
                }
                aVar.putString("setting_improve_call_quality", str2);
                c = true;
                b = o;
            }
        }
    }
}
