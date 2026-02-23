package com.xunmeng.pinduoduo.faceantispoofing.almighty;

import com.xunmeng.almighty.ai.session.AlmightyCommonSessionJni;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FaceAntiSpoofingSessionJni extends AlmightyCommonSessionJni {
    protected native boolean register(String str, String str2);

    @Override // com.xunmeng.almighty.service.ai.b
    public boolean register(String str) {
        return register("face_anti_spoofing", str);
    }

    public FaceAntiSpoofingSessionJni() {
        addObjectAiDataWriter("fas_input_writer", new FASInputWriter());
        addObjectAiDataReader("fas_quality_info_reader", new FASQualityInfoReader());
    }

    @Override // com.xunmeng.almighty.ai.session.AlmightyCommonSessionJni, com.xunmeng.almighty.service.ai.b
    public String getSoName() {
        return "face_anti_spoofing";
    }
}
