package com.xunmeng.pinduoduo.face_anti_spoofing_ui.b;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.entity.Encrypt;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends a {
    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.b.a
    protected String g() {
        return a() + "/api/portola/face_auth/sign_info";
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.b.a
    protected String h() {
        return a() + "/api/portola/face_auth/identify";
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.b.a
    protected String i() {
        return a() + "/api/portola/face_auth/video/record";
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.b.a
    protected com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.f j(com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.f fVar, com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.e eVar, String str) {
        Logger.logI("FaceAntiSpoofing.CommonModel", "cipher key is :" + str, "0");
        if (TextUtils.isEmpty(str)) {
            return fVar;
        }
        String f = com.xunmeng.pinduoduo.faceantispoofing.b.b.f(eVar.toString(), str);
        if (TextUtils.isEmpty(f)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073lx", "0");
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.e.b(10014).l();
            return fVar;
        }
        Encrypt encrypt = new Encrypt();
        encrypt.bizContent = f;
        encrypt.envlp = com.xunmeng.pinduoduo.faceantispoofing.b.b.e(str, com.xunmeng.pinduoduo.secure_interface.d.a().y(3));
        encrypt.random = com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.i.a(10);
        encrypt.timestamp = System.currentTimeMillis();
        encrypt.setSign();
        return fVar.l(JSONFormatUtils.getGson().toJson(encrypt));
    }

    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.b.a
    protected String k(String str, String str2) {
        Encrypt encrypt;
        String str3;
        try {
            encrypt = (Encrypt) JSONFormatUtils.getGson().fromJson(str, (Class<Object>) Encrypt.class);
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073lB", "0");
            encrypt = null;
        }
        if (encrypt != null && !TextUtils.isEmpty(str2)) {
            str3 = com.xunmeng.pinduoduo.faceantispoofing.b.b.g(encrypt.bizContent, str2);
        } else {
            str3 = com.pushsdk.a.d;
        }
        try {
            if (TextUtils.isEmpty(str3)) {
                return com.pushsdk.a.d;
            }
            return new JSONObject(str3).optString("result");
        } catch (Exception e) {
            Logger.logE("FaceAntiSpoofing.CommonModel", "decrypt response fail, exception : " + e, "0");
            return com.pushsdk.a.d;
        }
    }
}
