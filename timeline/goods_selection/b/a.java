package com.xunmeng.pinduoduo.timeline.goods_selection.b;

import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static CommentPostcard a(Moment.Mall mall) {
        CommentPostcard commentPostcard = new CommentPostcard();
        commentPostcard.setMallId(mall.getMallId());
        commentPostcard.setMallLogo(mall.getMallLogo());
        commentPostcard.setMallName(mall.getMallName());
        commentPostcard.setMallRouteUrl(mall.getRouteUrl());
        commentPostcard.setMallFavInfo(mall.getMallFavInfo());
        commentPostcard.setMallSales(mall.getMallSales());
        commentPostcard.setBrand(mall.isBrand());
        return commentPostcard;
    }
}
