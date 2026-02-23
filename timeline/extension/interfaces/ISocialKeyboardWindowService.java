package com.xunmeng.pinduoduo.timeline.extension.interfaces;

import android.content.Context;
import com.xunmeng.router.ModuleService;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface ISocialKeyboardWindowService extends ModuleService {
    void hide();

    boolean isShowing();

    void show(Context context, JSONObject jSONObject, b bVar);
}
