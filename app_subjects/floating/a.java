package com.xunmeng.pinduoduo.app_subjects.floating;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_common_subjects.event.ActivityElementConfig;
import com.xunmeng.pinduoduo.interfaces.n;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends ActivityElementConfig implements n {
    @Override // com.xunmeng.pinduoduo.interfaces.n
    public boolean checkValid() {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = false;
        if (currentTimeMillis >= this.show_start_time && currentTimeMillis < this.show_end_time) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !TextUtils.isEmpty(this.image_url);
        if (z && z3) {
            z2 = true;
        }
        PLog.logI("PddHome.PromotionDataEntity", "checkValid time_ok=" + z + " image_url=" + this.image_url, "0");
        return z2;
    }
}
