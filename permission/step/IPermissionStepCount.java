package com.xunmeng.pinduoduo.permission.step;

import android.content.Context;
import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.router.ModuleService;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface IPermissionStepCount extends ModuleService {
    void checkStep(Context context, ICommonCallBack iCommonCallBack);

    JSONObject checkStepSync(long j);
}
