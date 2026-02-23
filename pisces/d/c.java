package com.xunmeng.pinduoduo.pisces.d;

import android.content.Context;
import android.content.ContextWrapper;
import android.support.v4.app.Fragment;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static com.xunmeng.pinduoduo.pisces.c.d a(Context context) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074os\u0005\u0007%s", "0", context);
        if (context instanceof BaseActivity) {
            return c((BaseActivity) context);
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof BaseActivity) {
                return c((BaseActivity) baseContext);
            }
            return null;
        }
        return null;
    }

    private static com.xunmeng.pinduoduo.pisces.c.d c(BaseActivity baseActivity) {
        if (baseActivity == null) {
            return null;
        }
        Fragment currentFragment = baseActivity.currentFragment();
        if (currentFragment instanceof com.xunmeng.pinduoduo.pisces.c.d) {
            return (com.xunmeng.pinduoduo.pisces.c.d) currentFragment;
        }
        return null;
    }

    public static void b(Context context, List<MediaEntity> list, MediaEntity mediaEntity) {
        if (context == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("media_info", JSONFormatUtils.toJson(list));
            jSONObject.put("select_media", JSONFormatUtils.toJson(mediaEntity));
            jSONObject.put("activity_style_", 2);
            RouterService.getInstance().builder(context, "pdd_moments_video_preview.html").s(jSONObject).r();
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }
}
