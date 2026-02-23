package com.xunmeng.pinduoduo.arch.vita.database;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public String a(List<String> list) {
        if (list == null) {
            return null;
        }
        return JSONFormatUtils.toJson(list);
    }

    public List<String> b(String str) {
        return JSONFormatUtils.fromJson2List(str, String.class);
    }
}
