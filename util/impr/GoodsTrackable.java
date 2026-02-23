package com.xunmeng.pinduoduo.util.impr;

import com.xunmeng.pinduoduo.entity.Goods;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class GoodsTrackable extends Trackable<Goods> {
    private Map<String, String> goodsViewTrackInfo;
    public int idx;
    private String tagTrackInfo;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public String toString() {
        return "goods_id=" + ((Goods) this.t).goods_id + "; goods_name=" + ((Goods) this.t).goods_name;
    }

    public GoodsTrackable(Goods goods, int i) {
        super(goods);
        this.idx = i;
    }

    public GoodsTrackable(Goods goods, int i, String str) {
        super(goods, str);
        this.idx = i;
    }

    public void setGoodsViewTrackInfo(Map<String, String> map) {
        this.goodsViewTrackInfo = map;
    }

    public void setTagTrackInfo(String str) {
        this.tagTrackInfo = str;
    }

    public Map<String, String> getGoodsViewTrackInfo() {
        return this.goodsViewTrackInfo;
    }

    public String getTagTrackInfo() {
        return this.tagTrackInfo;
    }
}
