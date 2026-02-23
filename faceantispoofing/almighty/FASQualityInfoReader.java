package com.xunmeng.pinduoduo.faceantispoofing.almighty;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FASQualityInfoReader implements com.xunmeng.almighty.ai.io.a<FASQualityInfo> {
    private native FASQualityInfo getQualityInfo(long j, String str);

    @Override // com.xunmeng.almighty.ai.io.a
    /* renamed from: b */
    public FASQualityInfo a(long j, String str) {
        Logger.logI("FaceAntiSpoofing.FASQualityInfoReader", "[read] name: " + str, "0");
        if (TextUtils.equals("fas_quality_info_reader", str)) {
            return getQualityInfo(j, str);
        }
        return null;
    }
}
