package com.xunmeng.pinduoduo.app_lego.v8.preload;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class bo extends bj {
    private final String I;
    private final boolean J;

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.bj, com.xunmeng.pinduoduo.app_lego.v8.preload.bq
    public boolean E(JSONObject jSONObject) {
        g gVar;
        com.xunmeng.pinduoduo.lego.log.d.g("LegoV8UrlWithDataHolder", "startProcess isBundleString=%s", Boolean.valueOf(this.J));
        if (this.J) {
            gVar = i.o(this.I, this.B, 7, 0, null, false, false, false, this.g);
        } else {
            gVar = new g(this.I, com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, this.B, 7, 0, com.pushsdk.a.d, false, com.pushsdk.a.d, null, null, this.i, false, false, this.g);
        }
        this.e.a(LegoV8LoadFSM.LoadEvent.BUNDLE_READY_EVENT, new LegoV8LoadFSM.b(gVar, jSONObject, new LegoV8LoadFSM.c(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bp
            private final bo b;

            @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.c
            public bh a(g gVar2) {
                return this.b.v(gVar2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }));
        if (!TextUtils.isEmpty(this.B)) {
            super.E(jSONObject);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bo(String str, String str2, String str3, String str4, boolean z) {
        super(str2, str3, str4);
        this.I = str;
        this.J = z;
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.bj, com.xunmeng.pinduoduo.app_lego.v8.preload.bq
    public int F() {
        return 1;
    }
}
