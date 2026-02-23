package com.xunmeng.pinduoduo.app_dynamic_view.e;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        boolean z;
        JSONArray optJSONArray;
        if (jSONObject2 != null && jSONObject != null) {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (next != null && !l.R(com.pushsdk.a.d, next)) {
                    try {
                        Object opt = jSONObject2.opt(next);
                        int i = 1;
                        if (next.contains(".")) {
                            Object obj = null;
                            String[] split = next.split("\\.");
                            int length = split.length;
                            int i2 = 0;
                            while (i2 < length) {
                                String str = split[i2];
                                if (str != null && !com.pushsdk.a.d.equals(str)) {
                                    if (i2 < length - 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (!z && obj == null) {
                                        return;
                                    }
                                    if (str.contains("[")) {
                                        int parseInt = Integer.parseInt(str.substring(str.indexOf("[") + i, str.indexOf("]")));
                                        String substring = str.substring(0, str.indexOf("["));
                                        if (z) {
                                            if (obj instanceof JSONObject) {
                                                optJSONArray = ((JSONObject) obj).optJSONArray(substring);
                                            } else {
                                                optJSONArray = jSONObject.optJSONArray(substring);
                                            }
                                            obj = optJSONArray.opt(parseInt);
                                        } else if (obj instanceof JSONObject) {
                                            JSONArray optJSONArray2 = ((JSONObject) obj).optJSONArray(substring);
                                            if (parseInt >= 0 && parseInt < optJSONArray2.length()) {
                                                optJSONArray2.put(parseInt, opt);
                                            }
                                        }
                                    } else if (z) {
                                        if (obj instanceof JSONObject) {
                                            obj = ((JSONObject) obj).opt(str);
                                        } else {
                                            obj = jSONObject.opt(str);
                                        }
                                    } else if (obj instanceof JSONObject) {
                                        ((JSONObject) obj).put(str, opt);
                                    }
                                    i2++;
                                    i = 1;
                                }
                            }
                            continue;
                        } else if (next.contains("[")) {
                            int parseInt2 = Integer.parseInt(next.substring(next.indexOf("[") + 1, next.indexOf("]")));
                            JSONArray optJSONArray3 = jSONObject.optJSONArray(next.substring(0, next.indexOf("[")));
                            if (optJSONArray3 != null && parseInt2 >= 0 && parseInt2 < optJSONArray3.length()) {
                                optJSONArray3.put(parseInt2, opt);
                            }
                        } else {
                            jSONObject.put(next, opt);
                        }
                    } catch (Exception e) {
                        Logger.logE("JSONMergeUtils", l.s(e), "0");
                    }
                }
            }
        }
    }
}
