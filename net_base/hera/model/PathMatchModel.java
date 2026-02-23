package com.xunmeng.pinduoduo.net_base.hera.model;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PathMatchModel {
    private static final String TAG = "PathMatchModel";
    private HashSet<String> sets = new HashSet<>();
    private List<String> patternLists = new ArrayList();

    public static PathMatchModel parseJsonArrayForPathMatchModel(JSONArray jSONArray) {
        PathMatchModel pathMatchModel = new PathMatchModel();
        if (jSONArray != null) {
            try {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String optString = jSONArray.optString(i, null);
                    if (!TextUtils.isEmpty(optString)) {
                        if (optString.contains("{0}")) {
                            pathMatchModel.patternLists.add(optString);
                        } else {
                            pathMatchModel.sets.add(optString);
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074aj\u0005\u0007%s", "0", l.r(th));
            }
        }
        return pathMatchModel;
    }

    public static PathMatchModel parseJsonForPathMatchModel(String str) {
        PathMatchModel pathMatchModel = new PathMatchModel();
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String optString = jSONArray.optString(i, null);
                    if (!TextUtils.isEmpty(optString)) {
                        if (optString.contains("{0}")) {
                            pathMatchModel.patternLists.add(optString);
                        } else {
                            pathMatchModel.sets.add(optString);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074aj\u0005\u0007%s", "0", l.r(th));
        }
        return pathMatchModel;
    }

    public boolean isPathMatch(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.sets.contains(str)) {
                return true;
            }
            if (l.u(this.patternLists) > 0) {
                return com.xunmeng.pinduoduo.net_base.hera.a.a.b(str, this.patternLists);
            }
            return false;
        }
        return false;
    }
}
