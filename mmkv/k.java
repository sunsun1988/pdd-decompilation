package com.xunmeng.pinduoduo.mmkv;

import android.content.SharedPreferences;
import android.os.Parcelable;
import android.os.SystemClock;
import com.tencent.mmkv.MMKV;
import com.tencent.mmkv.MMKVDataWithCode;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.o;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k implements a {
    private MMKV C;
    private h D;
    private boolean E = true;
    private d F;
    private f G;
    private c H;

    private void I(String str, String str2) {
        c cVar = this.H;
        if (cVar != null) {
            cVar.a(this.D, str, str2);
        }
    }

    private void J(String str, Set<String> set) {
        c cVar = this.H;
        if (cVar != null) {
            cVar.b(this.D, str, set);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        try {
            this.C.apply();
        } catch (Throwable th) {
            d dVar = this.F;
            if (dVar != null) {
                dVar.a(this.D, th, 270, null);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public Set<String> c(String str) {
        try {
            return o.c(this.C.decodeStringSet(str));
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
            }
            return new HashSet();
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        try {
            this.C.clear();
        } catch (Throwable th) {
            d dVar = this.F;
            if (dVar != null) {
                dVar.a(this.D, th, 230, null);
            }
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        try {
            return this.C.commit();
        } catch (Throwable th) {
            d dVar = this.F;
            if (dVar != null) {
                dVar.a(this.D, th, 260, null);
                return false;
            }
            return false;
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        try {
            return this.C.contains(str);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, 240, hashMap);
                return false;
            }
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public int d(String str) {
        try {
            return this.C.decodeInt(str);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
                return 0;
            }
            return 0;
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public long e(String str) {
        try {
            return this.C.decodeLong(str);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
                return 0L;
            }
            return 0L;
        }
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        try {
            this.C.edit();
        } catch (Throwable th) {
            d dVar = this.F;
            if (dVar != null) {
                dVar.a(this.D, th, 250, null);
            }
        }
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public float f(String str) {
        try {
            return this.C.decodeFloat(str);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
                return 0.0f;
            }
            return 0.0f;
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public boolean g(String str) {
        try {
            return this.C.decodeBool(str);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
                return false;
            }
            return false;
        }
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("getAll Not implement in MMKV");
        if (!MMKVCompat.g) {
            d dVar = this.F;
            if (dVar != null) {
                dVar.a(this.D, unsupportedOperationException, 280, null);
            }
            return new HashMap();
        }
        throw unsupportedOperationException;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        try {
            return this.C.decodeFloat(str, f);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
            }
            return f;
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public int getInt(String str, int i) {
        try {
            return this.C.decodeInt(str, i);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
            }
            return i;
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public long getLong(String str, long j) {
        try {
            return this.C.decodeLong(str, j);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
            }
            return j;
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public String getString(String str, String str2) {
        try {
            return o.a(this.C.decodeString(str, str2));
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
            }
            return o.a(str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        try {
            return o.c(this.C.decodeStringSet(str, set));
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
            }
            return o.c(set);
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public double h(String str, double d) {
        try {
            return this.C.decodeDouble(str, d);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
            }
            return d;
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public String[] i() {
        try {
            return this.C.allKeys();
        } catch (Throwable th) {
            d dVar = this.F;
            if (dVar != null) {
                dVar.a(this.D, th, 360, null);
            }
            return new String[0];
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public SharedPreferences.Editor j(String str, double d) {
        if (!this.E) {
            return this;
        }
        try {
            this.C.encode(str, d);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, 2101, hashMap);
            }
        }
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public <T extends Parcelable> T k(String str, Class<T> cls) {
        try {
            return (T) this.C.decodeParcelable(str, cls);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, 330, hashMap);
                return null;
            }
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public long l() {
        try {
            return this.C.totalSize();
        } catch (Throwable th) {
            d dVar = this.F;
            if (dVar != null) {
                dVar.a(this.D, th, 310, null);
                return -1L;
            }
            return -1L;
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public void m() {
        try {
            this.C.close();
        } catch (Throwable th) {
            d dVar = this.F;
            if (dVar != null) {
                dVar.a(this.D, th, 350, null);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public boolean n(String str, Parcelable parcelable) {
        try {
            return this.C.encode(str, parcelable);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, 320, hashMap);
                return false;
            }
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public boolean o(String str, String str2) {
        boolean z = false;
        try {
            z = this.C.encode(str, str2);
            if (!z) {
                Logger.logE("MMKVProxy", "moduleInfo : " + this.D.toString() + " key : " + str + " put String failed", "0");
                if (this.F != null) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("key", str);
                    hashMap.put("type", "String");
                    this.F.a(this.D, null, 2102, hashMap);
                }
            }
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap2 = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "key", str);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "type", "String");
                this.F.a(this.D, th, 2101, hashMap2);
            }
        }
        return z;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode p(String str, boolean z) {
        try {
            return this.C.encodeBoolWithCode(str, z);
        } catch (Throwable unused) {
            Logger.logE("MMKVProxy", "moduleInfo : " + this.D.toString() + " key : " + str + " encodeBoolWithCode", "0");
            return new MMKVDataWithCode();
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        if (!this.E) {
            return this;
        }
        try {
            this.C.putBoolean(str, z);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, 2101, hashMap);
            }
        }
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f) {
        if (!this.E) {
            return this;
        }
        try {
            this.C.putFloat(str, f);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, 2101, hashMap);
            }
        }
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i) {
        if (!this.E) {
            return this;
        }
        try {
            this.C.putInt(str, i);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, 2101, hashMap);
            }
        }
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j) {
        if (!this.E) {
            return this;
        }
        try {
            this.C.putLong(str, j);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, 2101, hashMap);
            }
        }
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        if (!this.E) {
            Logger.logE("MMKVProxy", "moduleInfo :" + this.D.toString() + " putSting forbid", "0");
            return this;
        }
        I(str, str2);
        try {
            if (!this.C.encode(str, str2) && this.F != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("key", str);
                this.F.a(this.D, null, 2102, hashMap);
            }
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap2 = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "key", str);
                this.F.a(this.D, th, 2101, hashMap2);
            }
        }
        return this;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        if (!this.E) {
            return this;
        }
        J(str, set);
        try {
            this.C.putStringSet(str, set);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, 2101, hashMap);
            }
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0049, code lost:
        if (r4 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004c, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
        if (r4 != null) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
        r4.d(r2.D, r3);
     */
    @Override // com.xunmeng.pinduoduo.mmkv.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mmkv.MMKVDataWithCode q(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            com.tencent.mmkv.MMKV r0 = r2.C     // Catch: java.lang.Throwable -> L17
            com.tencent.mmkv.MMKVDataWithCode r3 = r0.encodeStringWithCode(r3, r4)     // Catch: java.lang.Throwable -> L17
            if (r3 != 0) goto Ld
            com.tencent.mmkv.MMKVDataWithCode r3 = new com.tencent.mmkv.MMKVDataWithCode
            r3.<init>()
        Ld:
            com.xunmeng.pinduoduo.mmkv.c r4 = r2.H
            if (r4 == 0) goto L4c
        L11:
            com.xunmeng.pinduoduo.mmkv.h r0 = r2.D
            r4.d(r0, r3)
            goto L4c
        L17:
            java.lang.String r4 = "MMKVProxy"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4d
            r0.<init>()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r1 = "moduleInfo : "
            r0.append(r1)     // Catch: java.lang.Throwable -> L4d
            com.xunmeng.pinduoduo.mmkv.h r1 = r2.D     // Catch: java.lang.Throwable -> L4d
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L4d
            r0.append(r1)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r1 = " key : "
            r0.append(r1)     // Catch: java.lang.Throwable -> L4d
            r0.append(r3)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = " encodeStringWithCode"
            r0.append(r3)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = r0.toString()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = "0"
            com.xunmeng.core.log.Logger.logE(r4, r3, r0)     // Catch: java.lang.Throwable -> L4d
            com.tencent.mmkv.MMKVDataWithCode r3 = new com.tencent.mmkv.MMKVDataWithCode
            r3.<init>()
            com.xunmeng.pinduoduo.mmkv.c r4 = r2.H
            if (r4 == 0) goto L4c
            goto L11
        L4c:
            return r3
        L4d:
            r3 = move-exception
            com.tencent.mmkv.MMKVDataWithCode r4 = new com.tencent.mmkv.MMKVDataWithCode
            r4.<init>()
            com.xunmeng.pinduoduo.mmkv.c r0 = r2.H
            if (r0 == 0) goto L5c
            com.xunmeng.pinduoduo.mmkv.h r1 = r2.D
            r0.d(r1, r4)
        L5c:
            goto L5e
        L5d:
            throw r3
        L5e:
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mmkv.k.q(java.lang.String, java.lang.String):com.tencent.mmkv.MMKVDataWithCode");
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode r(String str, boolean z) {
        try {
            return this.C.decodeBoolWithCode(str, z);
        } catch (Throwable unused) {
            Logger.logE("MMKVProxy", "moduleInfo : " + this.D.toString() + " key : " + str + " decodeBoolWithCode", "0");
            return new MMKVDataWithCode();
        }
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("registerOnSharedPreferenceChangeListener Not implement in MMKV");
        if (!MMKVCompat.g) {
            d dVar = this.F;
            if (dVar != null) {
                dVar.a(this.D, unsupportedOperationException, 280, null);
                return;
            }
            return;
        }
        throw unsupportedOperationException;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        try {
            this.C.remove(str);
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, 220, hashMap);
            }
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0049, code lost:
        if (r4 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004c, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
        if (r4 != null) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
        r4.c(r2.D, r3);
     */
    @Override // com.xunmeng.pinduoduo.mmkv.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mmkv.MMKVDataWithCode s(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            com.tencent.mmkv.MMKV r0 = r2.C     // Catch: java.lang.Throwable -> L17
            com.tencent.mmkv.MMKVDataWithCode r3 = r0.decodeStringWithCode(r3, r4)     // Catch: java.lang.Throwable -> L17
            if (r3 != 0) goto Ld
            com.tencent.mmkv.MMKVDataWithCode r3 = new com.tencent.mmkv.MMKVDataWithCode
            r3.<init>()
        Ld:
            com.xunmeng.pinduoduo.mmkv.c r4 = r2.H
            if (r4 == 0) goto L4c
        L11:
            com.xunmeng.pinduoduo.mmkv.h r0 = r2.D
            r4.c(r0, r3)
            goto L4c
        L17:
            java.lang.String r4 = "MMKVProxy"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4d
            r0.<init>()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r1 = "moduleInfo : "
            r0.append(r1)     // Catch: java.lang.Throwable -> L4d
            com.xunmeng.pinduoduo.mmkv.h r1 = r2.D     // Catch: java.lang.Throwable -> L4d
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L4d
            r0.append(r1)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r1 = " key : "
            r0.append(r1)     // Catch: java.lang.Throwable -> L4d
            r0.append(r3)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = " decodeStringWithCode"
            r0.append(r3)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = r0.toString()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = "0"
            com.xunmeng.core.log.Logger.logE(r4, r3, r0)     // Catch: java.lang.Throwable -> L4d
            com.tencent.mmkv.MMKVDataWithCode r3 = new com.tencent.mmkv.MMKVDataWithCode
            r3.<init>()
            com.xunmeng.pinduoduo.mmkv.c r4 = r2.H
            if (r4 == 0) goto L4c
            goto L11
        L4c:
            return r3
        L4d:
            r3 = move-exception
            com.tencent.mmkv.MMKVDataWithCode r4 = new com.tencent.mmkv.MMKVDataWithCode
            r4.<init>()
            com.xunmeng.pinduoduo.mmkv.c r0 = r2.H
            if (r0 == 0) goto L5c
            com.xunmeng.pinduoduo.mmkv.h r1 = r2.D
            r0.c(r1, r4)
        L5c:
            goto L5e
        L5d:
            throw r3
        L5e:
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mmkv.k.s(java.lang.String, java.lang.String):com.tencent.mmkv.MMKVDataWithCode");
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode t(String str, long j) {
        try {
            return this.C.encodeLongWithCode(str, j);
        } catch (Throwable unused) {
            Logger.logE("MMKVProxy", "moduleInfo : " + this.D.toString() + " key : " + str + " encodeLongWithCode", "0");
            return new MMKVDataWithCode();
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode u(String str, long j) {
        try {
            return this.C.decodeLongWithCode(str, j);
        } catch (Throwable unused) {
            Logger.logE("MMKVProxy", "moduleInfo : " + this.D.toString() + " key : " + str + " decodeLongWithCode", "0");
            return new MMKVDataWithCode();
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("unregisterOnSharedPreferenceChangeListener Not implement in MMKV");
        if (!MMKVCompat.g) {
            d dVar = this.F;
            if (dVar != null) {
                dVar.a(this.D, unsupportedOperationException, 280, null);
                return;
            }
            return;
        }
        throw unsupportedOperationException;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode v(String str, int i) {
        try {
            return this.C.encodeIntWithCode(str, i);
        } catch (Throwable unused) {
            Logger.logE("MMKVProxy", "moduleInfo : " + this.D.toString() + " key : " + str + " encodeIntWithCode", "0");
            return new MMKVDataWithCode();
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public MMKVDataWithCode w(String str, int i) {
        try {
            return this.C.decodeIntWithCode(str, i);
        } catch (Throwable unused) {
            Logger.logE("MMKVProxy", "moduleInfo : " + this.D.toString() + " key : " + str + " decodeIntWithCode", "0");
            return new MMKVDataWithCode();
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public void x() {
        try {
            this.C.trim();
        } catch (Throwable unused) {
            Logger.logE("MMKVProxy", "moduleInfo : " + this.D.toString() + " trim ", "0");
        }
    }

    public k(MMKV mmkv, h hVar) {
        this.C = mmkv;
        this.D = hVar;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public int a(SharedPreferences sharedPreferences) {
        Map<String, ?> all = sharedPreferences.getAll();
        if (all != null && com.xunmeng.pinduoduo.aop_defensor.l.M(all) > 0) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && value != null) {
                    if (value instanceof Boolean) {
                        putBoolean(key, p.g((Boolean) value));
                    } else if (value instanceof Integer) {
                        putInt(key, p.b((Integer) value));
                    } else if (value instanceof Long) {
                        putLong(key, p.c((Long) value));
                    } else if (value instanceof Float) {
                        putFloat(key, p.d((Float) value));
                    } else if (value instanceof Double) {
                        j(key, p.e((Double) value));
                    } else if (value instanceof String) {
                        putString(key, (String) value);
                    } else if (value instanceof Set) {
                        putStringSet(key, (Set) value);
                    } else {
                        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("importFromSharedPreferences unknown type: " + value.getClass());
                        if (!MMKVCompat.g) {
                            if (this.F != null) {
                                HashMap hashMap = new HashMap();
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", key);
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "value", value + com.pushsdk.a.d);
                                this.F.a(this.D, unsupportedOperationException, 280, hashMap);
                            }
                        } else {
                            throw unsupportedOperationException;
                        }
                    }
                }
            }
            return com.xunmeng.pinduoduo.aop_defensor.l.M(all);
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a
    public String b(String str) {
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            String a2 = o.a(this.C.decodeString(str));
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            f fVar = this.G;
            if (fVar != null) {
                fVar.a(this.D, 62, elapsedRealtime2 - elapsedRealtime, null);
            }
            return a2;
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
                return com.pushsdk.a.d;
            }
            return com.pushsdk.a.d;
        }
    }

    @Override // com.xunmeng.pinduoduo.mmkv.a, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean decodeBool = this.C.decodeBool(str, z);
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            f fVar = this.G;
            if (fVar != null) {
                fVar.a(this.D, 63, elapsedRealtime2 - elapsedRealtime, null);
            }
            return decodeBool;
        } catch (Throwable th) {
            if (this.F != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "key", str);
                this.F.a(this.D, th, CommandConfig.VIDEO_DUMP, hashMap);
            }
            return z;
        }
    }

    public void A(f fVar) {
        this.G = fVar;
    }

    public void B(boolean z) {
        this.E = z;
    }

    public void y(c cVar) {
        this.H = cVar;
    }

    public void z(d dVar) {
        this.F = dVar;
    }
}
