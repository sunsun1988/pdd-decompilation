package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class w extends Trackable<Goods> {
    private final int b;
    private final String c;
    private StringBuilder d;

    private void e(Goods goods) {
        if (goods == null) {
            return;
        }
        if ((goods instanceof com.xunmeng.pinduoduo.search.entity.k) && !((com.xunmeng.pinduoduo.search.entity.k) goods).a()) {
            return;
        }
        List<Goods.TagEntity> tagList = goods.getTagList();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(tagList) == 0) {
            return;
        }
        this.d = new StringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(tagList);
        while (V.hasNext()) {
            Goods.TagEntity tagEntity = (Goods.TagEntity) V.next();
            if (tagEntity != null) {
                String tagTrackInfo = tagEntity.getTagTrackInfo();
                if (!TextUtils.isEmpty(tagTrackInfo)) {
                    StringBuilder sb = this.d;
                    sb.append(tagTrackInfo);
                    sb.append(",");
                }
            }
        }
        int length = this.d.length();
        if (length > 1) {
            this.d.delete(length - 1, length);
        }
    }

    public void a(Context context) {
        String str;
        e((Goods) this.t);
        EventTrackSafetyUtils.Builder appendSafely = EventTrackSafetyUtils.with(context).pageElSn(3763293).idx(this.b).appendSafely("goods_id", this.c);
        StringBuilder sb = this.d;
        if (sb != null) {
            str = sb.toString();
        } else {
            str = null;
        }
        appendSafely.appendSafely("tag_id_list", str).impr().track();
    }

    public w(Goods goods, int i, String str) {
        super(goods, str);
        this.c = goods.getGoodsId();
        this.b = i;
    }
}
