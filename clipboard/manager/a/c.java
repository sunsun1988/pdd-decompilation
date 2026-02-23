package com.xunmeng.pinduoduo.clipboard.manager.a;

import android.text.TextUtils;
import android.util.Base64;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import java.nio.charset.Charset;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    public static String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    public static byte[] b(String str) {
        return Base64.decode(str, 2);
    }

    static byte[] c(byte[] bArr, byte[] bArr2) {
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length + bArr2.length);
        System.arraycopy(bArr2, 0, copyOf, bArr.length, bArr2.length);
        return copyOf;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String d(String str) {
        try {
            String o = com.xunmeng.pinduoduo.secure_interface.d.a().o(str.getBytes(Charset.forName("UTF-8")));
            if (!TextUtils.isEmpty(o)) {
                JSONObject jSONObject = new JSONObject(o);
                String optString = jSONObject.optString("clip_key");
                String optString2 = jSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                    return a(c(b(optString), b(optString2)));
                }
            }
            return null;
        } catch (Exception e) {
            Logger.e("EnUtils", e);
            return null;
        }
    }
}
