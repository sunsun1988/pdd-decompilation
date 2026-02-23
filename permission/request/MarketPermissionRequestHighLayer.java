package com.xunmeng.pinduoduo.permission.request;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.highlayer.PDDHighLayerFragment;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MarketPermissionRequestHighLayer extends PDDHighLayerFragment implements View.OnClickListener {
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c08d9, viewGroup, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (R.id.pdd_res_0x7f0911f2 != id && R.id.pdd_res_0x7f0911f3 != id) {
            if (R.id.pdd_res_0x7f0911f4 == id) {
                e().g(new CompleteModel(1));
                return;
            }
            return;
        }
        e().g(new CompleteModel(0));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        l.O((TextView) view.findViewById(R.id.pdd_res_0x7f0911f6), e().d().data);
        view.findViewById(R.id.pdd_res_0x7f0911f3).setOnClickListener(this);
        view.findViewById(R.id.pdd_res_0x7f0911f4).setOnClickListener(this);
        view.findViewById(R.id.pdd_res_0x7f0911f2).setOnClickListener(this);
        e().a();
    }
}
