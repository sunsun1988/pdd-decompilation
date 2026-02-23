package com.xunmeng.pinduoduo.chat.biz.live;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public String f9546a;
    public String b;
    public String c;
    public String d;
    public String e;
    public int f;
    public boolean g;
    public String h;
    public a i = new a();

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public JsonObject f9547a;
        public JsonObject b;

        public boolean c() {
            JsonObject jsonObject;
            if (this.f9547a != null && (jsonObject = this.b) != null && !jsonObject.isJsonNull()) {
                return !TextUtils.isEmpty(l.j(this.f9547a, "template"));
            }
            return false;
        }
    }
}
