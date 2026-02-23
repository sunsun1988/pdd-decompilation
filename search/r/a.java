package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.app_search_common.f.a<com.xunmeng.pinduoduo.search.filter.g> {
    private int d;

    public a b() {
        this.d = 0;
        return this;
    }

    public a c() {
        this.d = 1;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.r.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0831a {
        @SerializedName("id")

        /* renamed from: a  reason: collision with root package name */
        private String f20366a;
        @SerializedName("name")
        private String b;

        C0831a(String str, String str2) {
            this.f20366a = str;
            this.b = str2;
        }
    }

    private String e() {
        if (this.t == 0) {
            return com.pushsdk.a.d;
        }
        LinkedList linkedList = new LinkedList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(((com.xunmeng.pinduoduo.search.filter.g) this.t).as());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
            if (dVar != null && dVar.isTemporarySelected()) {
                linkedList.add(new C0831a(dVar.getSearchFilterParam(), com.xunmeng.pinduoduo.app_search_common.g.m.e(dVar)));
            }
        }
        if (linkedList.isEmpty()) {
            return com.pushsdk.a.d;
        }
        return JSONFormatUtils.toJson(linkedList);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        JsonElement jsonElement;
        if (this.t != 0) {
            jsonElement = ((com.xunmeng.pinduoduo.search.filter.g) this.t).aA();
        } else {
            jsonElement = null;
        }
        EventTrackSafetyUtils.with(context).pageElSn(1173122).append("filter_list", e()).appendSafely("p_search", (Object) jsonElement).append("type", this.d).impr().track();
    }

    public a(com.xunmeng.pinduoduo.search.filter.g gVar, String str) {
        super(gVar, str);
        this.d = 0;
    }
}
