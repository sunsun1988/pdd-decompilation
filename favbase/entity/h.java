package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
    private a b;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a {
        @SerializedName("goods_list")

        /* renamed from: a  reason: collision with root package name */
        public List<C0642a> f15065a;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.favbase.entity.h$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0642a {
            @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)

            /* renamed from: a  reason: collision with root package name */
            public Goods f15066a;
            @SerializedName("type")
            private int b;
        }
    }

    public List<Goods> a() {
        ArrayList arrayList = new ArrayList();
        a aVar = this.b;
        if (aVar == null) {
            return arrayList;
        }
        if (aVar.f15065a == null) {
            return arrayList;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b.f15065a);
        while (V.hasNext()) {
            arrayList.add(((a.C0642a) V.next()).f15066a);
        }
        CollectionUtils.removeNull(arrayList);
        return arrayList;
    }
}
