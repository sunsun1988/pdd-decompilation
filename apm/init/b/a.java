package com.xunmeng.pinduoduo.apm.init.b;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.apm.common.c;
import com.xunmeng.pinduoduo.apm.common.utils.d;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f6625a = "#data#user#0#com.xunmeng.pinduoduo#files#papm#".replace("#", File.separator);
    private static volatile a f;

    public static a b() {
        if (f != null) {
            return f;
        }
        synchronized (a.class) {
            if (f != null) {
                return f;
            }
            f = new a();
            return f;
        }
    }

    public String d() {
        return f6625a + "tombstone" + File.separator + "nss".replace("/", File.separator);
    }

    public static void e() {
        if (!com.aimi.android.common.build.b.k()) {
            return;
        }
        File file = new File(f6625a, "data_for_nss");
        String str = c.h().n().getApplicationInfo().nativeLibraryDir;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Nss.CrashPlugin", "saveNativeLibDir2File nativeLibDir:" + str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("nativeLibDir", str);
            String jSONObject2 = jSONObject.toString();
            if (TextUtils.isEmpty(jSONObject2)) {
                return;
            }
            d.b(jSONObject2, file);
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Nss.CrashPlugin", "saveNativeLibDir2File fail.", e);
        }
    }

    public void c() {
        if (c.h().u()) {
            b.c();
            b.a();
        }
    }

    private a() {
    }
}
