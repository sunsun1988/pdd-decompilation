package com.xunmeng.pinduoduo.popup.jsapi.a;

import android.content.Context;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements com.xunmeng.pinduoduo.lego.service.a {
    public static int b = 2049;
    private com.xunmeng.pinduoduo.popup.jsapi.b c;

    @Override // com.xunmeng.pinduoduo.lego.service.a
    public Object a(List<Object> list, Context context) throws Exception {
        return new JSONObject(JSONFormatUtils.toJson(this.c.d()));
    }

    public b(com.xunmeng.pinduoduo.popup.jsapi.b bVar) {
        this.c = bVar;
    }
}
