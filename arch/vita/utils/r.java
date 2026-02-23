package com.xunmeng.pinduoduo.arch.vita.utils;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.arch.vita.client.UpdateComp;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class r {
    public static String a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String optString = new JSONObject(str).optString("virtualVersion");
                if (TextUtils.isEmpty(optString)) {
                    return null;
                }
                return optString;
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return null;
    }

    public static void b(List<UpdateComp> list, com.xunmeng.pinduoduo.arch.vita.i.a aVar) {
        boolean z;
        if (list.isEmpty()) {
            return;
        }
        boolean r = a.r();
        Map<String, String> b = aVar.b();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            UpdateComp updateComp = (UpdateComp) V.next();
            if (updateComp != null) {
                if (r && updateComp.flatSoDiff && b.containsKey(updateComp.name)) {
                    z = true;
                } else {
                    z = false;
                }
                updateComp.flatSoDiff = z;
            }
        }
    }
}
