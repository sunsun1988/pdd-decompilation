package com.xunmeng.pinduoduo.settings.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.settings.b.b;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SettingData {
    @SerializedName("items")
    private ArrayList<SettingItemData> itemDataList;

    public void clearRedDotData() {
        for (int i = 0; i < l.v(getItemDataList()); i++) {
            if (b.l()) {
                SettingItemData settingItemData = (SettingItemData) l.z(getItemDataList(), i);
                if (settingItemData != null) {
                    settingItemData.setRedDotData(null);
                }
            } else {
                ((SettingItemData) l.z(getItemDataList(), i)).setRedDotData(null);
            }
        }
    }

    public ArrayList<SettingItemData> getItemDataList() {
        if (this.itemDataList == null) {
            this.itemDataList = new ArrayList<>();
        }
        return this.itemDataList;
    }
}
