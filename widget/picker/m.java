package com.xunmeng.pinduoduo.widget.picker;

import com.aimi.android.common.callback.ICommonCallBack;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class m implements com.xunmeng.pinduoduo.widget.picker.a.b {

    /* renamed from: a  reason: collision with root package name */
    private ICommonCallBack<JSONObject> f26241a;

    @Override // com.xunmeng.pinduoduo.widget.picker.a.b
    public void f(int i, String str) {
        ICommonCallBack<JSONObject> iCommonCallBack = this.f26241a;
        if (iCommonCallBack != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076cw\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", iCommonCallBack, Integer.valueOf(i), str);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("closeType", i);
                jSONObject.put(LiveChatRichSpan.CONTENT_TYPE_CONTENT, new JSONArray((Collection) JSONFormatUtils.fromJson2List(str, String.class)));
                this.f26241a.invoke(0, jSONObject);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    public m(ICommonCallBack<JSONObject> iCommonCallBack) {
        this.f26241a = iCommonCallBack;
    }
}
