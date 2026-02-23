package com.xunmeng.pinduoduo.lego.d;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.lego.d.f;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j extends e {
    private String d(String str) {
        if (str != null && str.startsWith("file:///android_asset/")) {
            String a2 = com.xunmeng.pinduoduo.aop_defensor.i.a(str, l.m("file:///android_asset/"));
            PLog.logI("VitaJSLoader", "load assetPath: " + a2, "0");
            try {
                return super.p(com.xunmeng.pinduoduo.lego.dependency.a.g().O(a2));
            } catch (IOException e) {
                PLog.e("vitaLoadFile from assets: " + str, e);
            }
        }
        return super.q(str);
    }

    private String c(String str) {
        String a2 = q.a(r.a(str), "name");
        if (TextUtils.isEmpty(a2)) {
            com.xunmeng.pinduoduo.lego.log.d.f("VitaJSLoader", "name query not found in new protocol url, not transformed");
            return str;
        }
        return "https://" + com.xunmeng.pinduoduo.app_lego.v8.preload.i.z() + "/" + a2;
    }

    @Override // com.xunmeng.pinduoduo.lego.d.e
    public void b(String str, f.b bVar) {
        String str2;
        Integer num;
        long currentTimeMillis = System.currentTimeMillis();
        Uri a2 = r.a(str);
        boolean R = l.R("1", q.a(a2, "bundle_protocol"));
        if (R) {
            str2 = c(str);
        } else {
            str2 = str;
        }
        if (R) {
            com.xunmeng.pinduoduo.lego.log.d.g("VitaJSLoader", "vita switch from %s to %s", str, str2);
        }
        String az = com.xunmeng.pinduoduo.lego.dependency.a.g().az(str2);
        StringBuilder sb = new StringBuilder();
        sb.append("newLoadFromResource, script.length= ");
        if (az != null) {
            num = Integer.valueOf(l.m(az));
        } else {
            num = null;
        }
        sb.append(num);
        com.xunmeng.pinduoduo.lego.log.d.f("VitaJSLoader", sb.toString());
        if (TextUtils.isEmpty(az) && this.f != null) {
            this.f.b(str, bVar);
        } else if (bVar != null) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() - currentTimeMillis);
            if (az == null) {
                int a3 = a();
                bVar.g(str, a3, currentTimeMillis2, new FileNotFoundException("file not found in Vita" + a2.getLastPathSegment()));
                return;
            }
            bVar.f(az, str, a(), currentTimeMillis2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.lego.d.e
    public String q(String str) {
        return d(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.d.e
    public int a() {
        return 1;
    }

    public j(Context context, e eVar) {
        super(context, eVar);
    }
}
