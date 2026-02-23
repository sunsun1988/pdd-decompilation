package com.xunmeng.pinduoduo.web.f.a;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static c f25970a = new c();
    private String e;
    private long f;
    private boolean g;

    private c() {
        this.e = "(function(){var firstScreen=-1;var firstPaint=-1;try{var timingInfo=window.performance.timing;if(\"undefined\"!==typeof _plt){for(var index=0;index<_plt.length;index++){var item=_plt[index];if(item[1]===\"fp\"&&firstPaint===-1){firstPaint=item[2];continue}if(item[1]===\"fs\"&&firstScreen===-1){firstScreen=item[2]}}}var base=timingInfo.navigationStart;var firstScreenTime=firstScreen-base;if(firstScreen===-1){firstScreenTime=-1}var firstPaintTime=firstPaint-base;if(firstPaint===-1){firstPaintTime=-1}var timeDict={load_time:timingInfo.domComplete-base,first_screen_time:firstScreenTime,first_paint_time:firstPaintTime};var timeStageDict={request_start:timingInfo.requestStart-base,response_start:timingInfo.responseStart-base,response_end:timingInfo.responseEnd-base,dom_loading:timingInfo.domLoading-base,dom_interactive:timingInfo.domInteractive-base,dom_complete:timingInfo.domComplete-base,load_event_start:timingInfo.loadEventStart-base,load_event_end:timingInfo.loadEventEnd-base};var dict={time:timeDict,stage_time:timeStageDict};return dict}catch(err){console.log(err);return\"{}\"}})()";
        this.f = 3000L;
        this.g = true;
        try {
            String y = com.xunmeng.pinduoduo.apollo.a.l().y("web.time_script_config_new_4730", null);
            if (!TextUtils.isEmpty(y)) {
                JSONObject jSONObject = new JSONObject(y);
                this.e = jSONObject.optString("script", this.e);
                this.f = jSONObject.optLong("delay", this.f);
                this.g = jSONObject.optBoolean("enable", this.g);
            }
        } catch (Exception e) {
            PLog.logE("Web.TimeScriptConfig", l.s(e), "0");
        }
    }

    public String b() {
        return this.e;
    }

    public long c() {
        return this.f;
    }

    public boolean d() {
        return this.g;
    }
}
