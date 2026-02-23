package com.xunmeng.pinduoduo.popup.jsapi.a;

import android.content.Context;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.popup.highlayer.model.ShowOptions;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements com.xunmeng.pinduoduo.lego.service.a {
    public static int b = 2050;
    private com.xunmeng.pinduoduo.popup.jsapi.b c;

    @Override // com.xunmeng.pinduoduo.lego.service.a
    public Object a(List<Object> list, Context context) throws Exception {
        ShowOptions showOptions = new ShowOptions();
        if (list != null && !list.isEmpty() && (list.get(0) instanceof JSONObject)) {
            showOptions = (ShowOptions) JSONFormatUtils.fromJson((JSONObject) list.get(0), ShowOptions.class);
        }
        this.c.b(showOptions);
        return null;
    }

    public c(com.xunmeng.pinduoduo.popup.jsapi.b bVar) {
        this.c = bVar;
    }
}
