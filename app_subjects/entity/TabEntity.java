package com.xunmeng.pinduoduo.app_subjects.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_subjects.tabs.SubOpt;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class TabEntity {
    public JsonObject biz_data;
    public int column_num;
    public String desc;
    public String image_url;
    public int is_main;
    public String lego_url;
    public String opt_id;
    private List<String> service_tag_list;
    public String share_image;
    private List<SubOpt> sub_opt_list;
    public long subject_id;
    public String tab_icon;
    public long tab_id;
    public String tab_name;
    public List<String> text_colors;
    public String web_url;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TabEntity tabEntity = (TabEntity) obj;
        return (TextUtils.isEmpty(this.web_url) && TextUtils.isEmpty(this.lego_url)) ? this.tab_id == tabEntity.tab_id && this.column_num == tabEntity.column_num && this.subject_id == tabEntity.subject_id : com.xunmeng.pinduoduo.app_subjects.a.i(this.web_url, tabEntity.web_url) && com.xunmeng.pinduoduo.app_subjects.a.i(this.lego_url, tabEntity.lego_url) && com.xunmeng.pinduoduo.app_subjects.a.i(this.sub_opt_list, tabEntity.sub_opt_list) && com.xunmeng.pinduoduo.app_subjects.a.i(this.service_tag_list, tabEntity.service_tag_list);
    }

    public JsonElement getpRec() {
        JsonObject jsonObject = this.biz_data;
        if (jsonObject != null) {
            return jsonObject.get("p_rec");
        }
        return null;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        if (TextUtils.isEmpty(this.web_url) && TextUtils.isEmpty(this.lego_url)) {
            long j = this.tab_id;
            long j2 = this.subject_id;
            return (((((int) (j ^ (j >>> 32))) * 31) + this.column_num) * 31) + ((int) (j2 ^ (j2 >>> 32)));
        }
        String str = this.web_url;
        int i4 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i5 = i * 31;
        String str2 = this.lego_url;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        List<SubOpt> list = this.sub_opt_list;
        if (list != null) {
            i3 = list.hashCode();
        } else {
            i3 = 0;
        }
        int i7 = (i6 + i3) * 31;
        List<String> list2 = this.service_tag_list;
        if (list2 != null) {
            i4 = list2.hashCode();
        }
        return i7 + i4;
    }

    public String toString() {
        return "TabEntity{tab_name='" + this.tab_name + "', web_url='" + this.web_url + "', lego_url='" + this.lego_url + "'}";
    }
}
