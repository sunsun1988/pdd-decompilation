package com.xunmeng.pinduoduo.router.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private List<List<String>> c = new LinkedList();
    private List<Integer> d = new LinkedList();

    public c(JSONObject jSONObject) {
        JSONArray optJSONArray;
        if (jSONObject != null && (optJSONArray = jSONObject.optJSONArray("paths")) != null && optJSONArray.length() > 0) {
            for (int i = 0; i != optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    int optInt = optJSONObject.optInt("mode", -1);
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("group");
                    if (optJSONArray2 != null && optJSONArray2.length() > 0 && optInt >= 0) {
                        LinkedList linkedList = new LinkedList();
                        for (int i2 = 0; i2 != optJSONArray2.length(); i2++) {
                            String optString = optJSONArray2.optString(i2);
                            if (!TextUtils.isEmpty(optString)) {
                                linkedList.add(optString);
                            }
                        }
                        if (!linkedList.isEmpty()) {
                            this.c.add(linkedList);
                            this.d.add(Integer.valueOf(optInt));
                        }
                    }
                }
            }
        }
    }

    public int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        Iterator V = l.V(this.c);
        int i = 0;
        boolean z = false;
        while (V.hasNext()) {
            Iterator V2 = l.V((List) V.next());
            while (true) {
                if (!V2.hasNext()) {
                    break;
                } else if (l.R(str, (String) V2.next())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                break;
            }
            i++;
        }
        if (!z || l.u(this.d) <= i) {
            return -1;
        }
        return p.b((Integer) l.y(this.d, i));
    }

    public List<String> b(String str) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        Iterator V = l.V(this.c);
        while (V.hasNext()) {
            List<String> list = (List) V.next();
            Iterator V2 = l.V(list);
            while (V2.hasNext()) {
                if (l.R(str, (String) V2.next())) {
                    return list;
                }
            }
        }
        return Collections.emptyList();
    }
}
