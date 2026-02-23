package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentAdditionModuleResponse {
    @SerializedName("ab_list")
    private List<MomentAdditionABTriggerData> abTriggerList;
    @SerializedName("data_list")
    private List<MomentAdditionModuleData> dataList;
    @SerializedName("selected_data_list")
    private List<MomentAdditionModuleData> selectDataList;

    public List<MomentAdditionABTriggerData> getAbTriggerList() {
        if (this.abTriggerList == null) {
            this.abTriggerList = new ArrayList(0);
        }
        return this.abTriggerList;
    }

    public List<MomentAdditionModuleData> getCombineDataList() {
        ArrayList arrayList = new ArrayList(0);
        List<MomentAdditionModuleData> list = this.dataList;
        if (list != null) {
            arrayList.addAll(list);
        }
        List<MomentAdditionModuleData> list2 = this.selectDataList;
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }

    public void setAbTriggerList(List<MomentAdditionABTriggerData> list) {
        this.abTriggerList = list;
    }
}
