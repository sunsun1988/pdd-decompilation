package com.xunmeng.pinduoduo.comment_base.extension;

import com.xunmeng.core.log.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public boolean f13776a;
    public long b;
    public long c;
    public String d;
    public float e;
    public String f;
    public int g;
    public int h;
    public String i;
    public float j;
    public float k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    private final String s = "CommentMediaInfo";
    private JSONArray t;

    public JSONObject r() {
        if (this.t == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("stickers", this.t);
        } catch (JSONException e) {
            Logger.logI("CommentMediaInfo", e.toString(), "0");
        }
        return jSONObject;
    }

    public void q(JSONArray jSONArray) {
        this.t = jSONArray;
    }
}
