package com.xunmeng.pinduoduo.chat.biz.liveSource.bean;

import com.xunmeng.pinduoduo.chat.api.entity.chat.BaseInfo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CooperationSourceCardBean implements BaseInfo {
    public String anchor_name;
    public String avatar;
    public String cat_name;
    public String focus_num;
    public List<String> good_in_cat_id_list;
    public List<String> good_in_cat_name_list;
    public String goods_num;
    public String goods_score;
    public String have_ping_num;
    public boolean is_brand;
    public String link_url;
    public String mall_avatar;
    public long mall_id;
    public CooMallLogoType mall_logo_type;
    public String mall_name;
    public String mall_opt;
    public String title;
    public String token;
    public int type;
    public String uin;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class CooMallLogoType {
        int height;
        String mall_logo_url;
        int weight;

        public void setHeight(int i) {
            this.height = i;
        }

        public void setMall_logo_url(String str) {
            this.mall_logo_url = str;
        }

        public void setWeight(int i) {
            this.weight = i;
        }

        public int getHeight() {
            return this.height;
        }

        public String getMallLogoUrl() {
            return this.mall_logo_url;
        }

        public int getWidth() {
            return this.weight;
        }
    }
}
