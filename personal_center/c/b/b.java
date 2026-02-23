package com.xunmeng.pinduoduo.personal_center.c.b;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.personal_center.util.l;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private boolean d = false;

    public RecyclerView.ViewHolder b(LayoutInflater layoutInflater, com.xunmeng.pinduoduo.personal_center.util.g gVar, ViewGroup viewGroup, ProductListView productListView, int i, com.xunmeng.pinduoduo.arch.foundation.a.e eVar) {
        RecyclerView.ViewHolder eVar2;
        if (i != 101) {
            if (i != 104) {
                if (i != 105) {
                    return new g(layoutInflater.inflate(R.layout.pdd_res_0x7f0c03e5, viewGroup, false), productListView);
                }
                eVar2 = new c(gVar.m(R.layout.pdd_res_0x7f0c03e6, viewGroup, false), productListView);
            } else {
                return new d(layoutInflater.inflate(R.layout.pdd_res_0x7f0c03e1, viewGroup, false), productListView, eVar);
            }
        } else {
            eVar2 = new e(gVar.m(R.layout.pdd_res_0x7f0c03e2, viewGroup, false), productListView);
        }
        return eVar2;
    }

    public int c() {
        boolean f = l.f();
        if (!com.aimi.android.common.auth.b.K()) {
            return ErrorCode.EVENT_TRANSFER_ERROR;
        }
        if (this.d) {
            return ConversationInfo.CONVERSATION_SUB_TYPE_MALL;
        }
        if (f) {
            return 101;
        }
        return 102;
    }

    public void a(boolean z) {
        this.d = z;
    }
}
