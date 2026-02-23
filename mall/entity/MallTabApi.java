package com.xunmeng.pinduoduo.mall.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.mall.p.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallTabApi implements Serializable {
    private transient Boolean abProtectDacu = null;
    @SerializedName("celling_show_type")
    public int cellingShowType;
    @SerializedName("type")
    private String defaultType;
    @SerializedName("mall_tab_list")
    private List<MallTabInfo> mall_tab_list;

    public boolean abProtectDacu() {
        if (this.abProtectDacu == null) {
            this.abProtectDacu = com.xunmeng.pinduoduo.mall.c.s.bE();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.abProtectDacu);
    }

    public List<String> getMallTabStringList() {
        if (this.mall_tab_list == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.mall_tab_list);
        while (V.hasNext()) {
            arrayList.add(((MallTabInfo) V.next()).getSubType());
        }
        return arrayList;
    }

    public List<MallTabInfo> getMall_tab_list() {
        if (this.mall_tab_list == null) {
            return Collections.EMPTY_LIST;
        }
        if (abProtectDacu()) {
            final HashSet hashSet = new HashSet(JSONFormatUtils.fromJson2List(AbTest.getStringValue("ab_mall_protect_dacu_filter_6920", "[\"anniversary\"]"), String.class));
            return com.xunmeng.pinduoduo.mall.p.a.a(this.mall_tab_list).c(new a.InterfaceC0728a(hashSet) { // from class: com.xunmeng.pinduoduo.mall.entity.c
                private final Set b;

                @Override // com.xunmeng.pinduoduo.mall.p.a.InterfaceC0728a
                public boolean a(Object obj) {
                    return MallTabApi.lambda$getMall_tab_list$0$MallTabApi(this.b, (MallTabInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = hashSet;
                }
            }).f();
        }
        return this.mall_tab_list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$getMall_tab_list$0$MallTabApi(Set set, MallTabInfo mallTabInfo) {
        if (TextUtils.isEmpty(mallTabInfo.getType())) {
            return true;
        }
        return !set.contains(mallTabInfo.getType());
    }

    public String getDefaultType() {
        return this.defaultType;
    }
}
