package com.xunmeng.pinduoduo.effect_plgx;

import android.app.Application;
import com.aimi.android.common.build.a;
import com.xunmeng.effect_core_api.foundation.d;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EAppTool {
    public Application application() {
        return d.a().APP_TOOLS().a();
    }

    public String get32UUID() {
        return StringUtil.get32UUID();
    }

    public long getRealLocalTime() {
        return p.c(TimeStamp.getRealLocalTime());
    }

    public boolean isDebug() {
        return d.a().APP_TOOLS().f();
    }

    public boolean isHtj() {
        return d.a().APP_TOOLS().g();
    }

    public <T> T systemService(String str) {
        return (T) d.a().APP_TOOLS().b(str);
    }

    public int getRealVersionCode() {
        return a.g;
    }
}
