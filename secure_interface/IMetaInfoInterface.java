package com.xunmeng.pinduoduo.secure_interface;

import android.content.Context;
import com.xunmeng.router.ModuleService;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface IMetaInfoInterface extends ModuleService {
    void forcePddid();

    boolean isPrivacySkipPddidOpen();

    void requestMetaInfo(Context context, boolean z, int i);

    void requestMetaInfoNonSkip(int i);

    void requestsExtraInfo(int i);

    void requestsExtraInfo(int i, int i2);

    void requestsExtraInfo(int i, Map<String, String> map);
}
