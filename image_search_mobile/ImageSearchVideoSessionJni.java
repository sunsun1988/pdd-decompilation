package com.xunmeng.pinduoduo.image_search_mobile;

import com.xunmeng.almighty.ai.io.VectorPnnDataReader;
import com.xunmeng.almighty.ai.session.AlmightyCommonSessionJni;
import com.xunmeng.almighty.b.a.b.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageSearchVideoSessionJni extends AlmightyCommonSessionJni {
    private static native boolean registerJni(String str, String str2);

    public ImageSearchVideoSessionJni() {
        addObjectAiDataReader("frames_url", new VectorPnnDataReader());
        addObjectAiDataReader("frames_jpeg", new VectorPnnDataReader());
    }

    @Override // com.xunmeng.almighty.service.ai.b
    public boolean register(String str) {
        if (a.e().a("marsxlog") && a.e().a("pxing_android")) {
            return registerJni(a(), str);
        }
        return false;
    }

    public String a() {
        return "image_search_mobile";
    }

    @Override // com.xunmeng.almighty.ai.session.AlmightyCommonSessionJni, com.xunmeng.almighty.service.ai.b
    public String getSoName() {
        return "image_search_mobile";
    }
}
