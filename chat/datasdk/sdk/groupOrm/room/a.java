package com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.room;

import com.google.gson.reflect.TypeToken;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static List<String> a(String str) {
        if (str == null) {
            return new ArrayList();
        }
        return (List) f.b(str, new TypeToken<List<String>>() { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.room.ListStrConverter$1
        }.getType());
    }

    public static String b(List<String> list) {
        return f.e(list);
    }
}
