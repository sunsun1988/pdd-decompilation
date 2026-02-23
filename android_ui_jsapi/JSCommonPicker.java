package com.xunmeng.pinduoduo.android_ui_jsapi;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.widget.picker.a;
import com.xunmeng.pinduoduo.widget.picker.m;
import com.xunmeng.pinduoduo.widget.picker.wheel.b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSCommonPicker {
    private a commonPickerDialog;
    private m pickerDialogDismissCallback;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0143  */
    /* JADX WARN: Type inference failed for: r4v3 */
    @com.xunmeng.pinduoduo.fastjs.annotation.JsInterface(threadMode = com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode.UI)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void show(com.aimi.android.hybrid.bridge.BridgeRequest r14, com.aimi.android.common.callback.ICommonCallBack<org.json.JSONObject> r15) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.android_ui_jsapi.JSCommonPicker.show(com.aimi.android.hybrid.bridge.BridgeRequest, com.aimi.android.common.callback.ICommonCallBack):void");
    }

    public List<b> transToWheelList(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                arrayList.add(new b(jSONArray.getString(i)));
            } catch (Exception e) {
                Logger.e("JSCommonPicker", e);
            }
        }
        return arrayList;
    }
}
