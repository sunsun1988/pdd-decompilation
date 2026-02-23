package com.xunmeng.pinduoduo.common_upgrade.upgrade;

import android.content.Context;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.c;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a e;
    private String c;
    private final Context d;

    public static a a(Context context) {
        if (e == null) {
            synchronized (a.class) {
                if (e == null) {
                    e = new a(context);
                }
            }
        }
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.String] */
    public String b() {
        StringBuilder sb;
        InputStream inputStream;
        String str = this.c;
        if (str != null) {
            return str;
        }
        try {
            String string = d.a(this.d.getPackageManager(), this.d.getPackageName(), TDnsSourceType.kDSourceSession).applicationInfo.metaData.getString("KENIT_ID");
            sb = "KENIT_ID";
            if (string != null) {
                boolean startsWith = string.startsWith("kenit_id_");
                sb = startsWith;
                if (startsWith) {
                    this.c = string.substring(9);
                    Logger.logI("PatchData", "get commitId from metaInfo: " + this.c, "0");
                    return this.c;
                }
            }
        } catch (Exception e2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("get kenit meta_info error: ");
            sb2.append(l.s(e2));
            Logger.logE("PatchData", sb2.toString(), "0");
            sb = sb2;
        }
        ?? r2 = null;
        try {
            try {
                inputStream = this.d.getAssets().open("component/version.json");
            } catch (Exception e3) {
                e = e3;
                inputStream = null;
            } catch (Throwable th) {
                th = th;
                com.xunmeng.pinduoduo.arch.foundation.b.d.a(r2);
                throw th;
            }
            try {
                String str2 = ((com.xunmeng.pinduoduo.common_upgrade.upgrade.bean.a) c.c().g().a(com.xunmeng.pinduoduo.arch.foundation.b.a.a()).get().fromJson((Reader) new InputStreamReader(inputStream), (Class<Object>) com.xunmeng.pinduoduo.common_upgrade.upgrade.bean.a.class)).f13867a;
                com.xunmeng.pinduoduo.arch.foundation.b.d.a(inputStream);
                return str2;
            } catch (Exception e4) {
                e = e4;
                Logger.logE("PatchData", "get kenit assets error: " + l.s(e), "0");
                com.xunmeng.pinduoduo.arch.foundation.b.d.a(inputStream);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            r2 = sb;
            com.xunmeng.pinduoduo.arch.foundation.b.d.a(r2);
            throw th;
        }
    }

    private a(Context context) {
        this.d = context;
    }
}
