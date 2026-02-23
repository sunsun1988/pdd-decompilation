package com.xunmeng.pinduoduo.sensitive_api_impl.k;

import android.os.Parcelable;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements f {
    protected final Map<String, Object> e = new ConcurrentHashMap();
    private com.xunmeng.pinduoduo.mmkv.a g;
    private com.xunmeng.pinduoduo.mmkv.a h;
    private String i;
    private Boolean j;

    private com.xunmeng.pinduoduo.mmkv.a k() {
        com.xunmeng.pinduoduo.mmkv.a aVar = this.h;
        if (aVar != null) {
            return aVar;
        }
        if (f()) {
            MMKVModuleSource mMKVModuleSource = MMKVModuleSource.HX;
            com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(mMKVModuleSource, "module_sensitive_api_disk_cache_encrypt" + this.i).a(MMKVCompat.ProcessMode.multiProcess).d(com.xunmeng.pinduoduo.secure_interface.d.a().y(11)).f();
            this.h = f;
            return f;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public String a(String str, a<String> aVar, String str2) {
        Object obj = this.e.get(str);
        if (!(obj instanceof String)) {
            String m = m(str);
            if (m == null) {
                String e = aVar.e();
                if (e != null) {
                    String str3 = e;
                    if (!n(str3)) {
                        l(str, str3);
                    }
                    str2 = e;
                }
            } else {
                str2 = m;
            }
            this.e.put(str, str2);
            obj = str2;
        }
        return (String) obj;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public void c() {
        this.g.clear();
        this.e.clear();
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public <T extends Parcelable> List<T> d(String str, a<List<T>> aVar) {
        Object obj = this.e.get(str);
        if (obj == null) {
            obj = aVar.e();
            if (obj == null) {
                return null;
            }
            this.e.put(str, obj);
        }
        try {
            return (List) obj;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public boolean f() {
        if (this.j == null) {
            this.j = Boolean.valueOf(AbTest.isTrue("ab_app_sa_encode_mmkv_6930", false));
        }
        return this.j.booleanValue();
    }

    public d(String str) {
        this.i = str;
        MMKVModuleSource mMKVModuleSource = MMKVModuleSource.HX;
        this.g = new MMKVCompat.a(mMKVModuleSource, "module_sensitive_api_disk_cache" + str).a(MMKVCompat.ProcessMode.multiProcess).f();
    }

    private void l(String str, String str2) {
        com.xunmeng.pinduoduo.mmkv.a k = k();
        if (k == null) {
            this.g.putString(str, str2);
            return;
        }
        k.putString(str, str2);
        this.g.remove(str);
    }

    private String m(String str) {
        com.xunmeng.pinduoduo.mmkv.a k = k();
        if (k == null) {
            if (!this.g.contains(str)) {
                return null;
            }
            String string = this.g.getString(str, com.pushsdk.a.d);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return string;
        }
        String b = k.b(str);
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        if (!this.g.contains(str)) {
            return null;
        }
        String string2 = this.g.getString(str, com.pushsdk.a.d);
        if (TextUtils.isEmpty(string2)) {
            return null;
        }
        this.g.remove(str);
        k.putString(str, string2);
        return string2;
    }

    private boolean n(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public String b(String str, String str2) {
        if (k() == null) {
            return this.g.getString(str, str2);
        }
        Object obj = this.e.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        String m = m(str);
        if (TextUtils.isEmpty(m)) {
            return str2;
        }
        this.e.put(str, m);
        return m;
    }
}
