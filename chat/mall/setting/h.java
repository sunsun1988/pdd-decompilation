package com.xunmeng.pinduoduo.chat.mall.setting;

import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.chat.mall.setting.MallSettingResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h extends RecyclerView.Adapter<i> {
    private final ArrayList<MallSettingResponse.MallSettingData> d = new ArrayList<>();
    private String e;

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public void onBindViewHolder(i iVar, int i) {
        MallSettingResponse.MallSettingData mallSettingData = (MallSettingResponse.MallSettingData) com.xunmeng.pinduoduo.aop_defensor.l.z(this.d, i);
        boolean z = true;
        if (i != com.xunmeng.pinduoduo.aop_defensor.l.v(this.d) - 1) {
            z = false;
        }
        iVar.d(mallSettingData, z);
    }

    public void c(MallSettingResponse mallSettingResponse) {
        ArrayList<MallSettingResponse.MallSettingData> a2 = a.a(this.e);
        if (mallSettingResponse != null && mallSettingResponse.getDataList() != null && !mallSettingResponse.getDataList().isEmpty()) {
            List<MallSettingResponse.MallSettingData> dataList = mallSettingResponse.getDataList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a2);
            while (V.hasNext()) {
                f((MallSettingResponse.MallSettingData) V.next(), dataList);
            }
        }
        this.d.addAll(a2);
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.v(this.d);
    }

    public h(String str) {
        this.e = str;
    }

    private void f(MallSettingResponse.MallSettingData mallSettingData, List<MallSettingResponse.MallSettingData> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            MallSettingResponse.MallSettingData mallSettingData2 = (MallSettingResponse.MallSettingData) V.next();
            if (mallSettingData.getStateType() == mallSettingData2.getStateType()) {
                mallSettingData.setStateInfo(mallSettingData2.getStateInfo());
                return;
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: a */
    public i onCreateViewHolder(ViewGroup viewGroup, int i) {
        return i.c(viewGroup);
    }
}
