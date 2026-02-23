package com.xunmeng.pinduoduo.app_default_home.widget;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods;
import com.xunmeng.pinduoduo.app_default_home.entity.HomeRankingListTag;
import com.xunmeng.pinduoduo.app_default_home.g;
import com.xunmeng.pinduoduo.app_default_home.util.n;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.e.i;
import com.xunmeng.pinduoduo.q.b;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class DoubleRankingListEntranceView extends ConstraintLayout {
    private static String t;
    private TextView p;
    private IconSVGView q;
    private int r;
    private View.OnClickListener s;

    private static boolean v() {
        if (t == null) {
            String b = i.b("ab_home_goods_late_ranking_list_6800", com.pushsdk.a.d);
            t = b;
            if (!TextUtils.isEmpty(b)) {
                b.a().o("commonKey30", t);
            }
        }
        return l.R("1", t);
    }

    public void n(HomeGoods homeGoods, int i) {
        this.r = i;
        HomeRankingListTag rankingListTag = homeGoods.getRankingListTag();
        if (rankingListTag != null && !TextUtils.isEmpty(rankingListTag.getText())) {
            if (v() && this.p == null) {
                u();
            }
            setVisibility(0);
            l.O(this.p, rankingListTag.getText());
            setTag(homeGoods);
            setOnClickListener(this.s);
            return;
        }
        setVisibility(8);
    }

    public DoubleRankingListEntranceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_default_home.widget.DoubleRankingListEntranceView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view.getTag() instanceof HomeGoods) {
                    HomeGoods homeGoods = (HomeGoods) view.getTag();
                    EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(view.getContext());
                    HomeRankingListTag rankingListTag = homeGoods.getRankingListTag();
                    if (rankingListTag == null) {
                        return;
                    }
                    String linkUrl = rankingListTag.getLinkUrl();
                    with.pageElSn(1460392);
                    if (!TextUtils.isEmpty(linkUrl)) {
                        n.d(homeGoods);
                        HashMap<String, String> c = n.c(homeGoods.getTrackInfo());
                        with.append("list_type", g.b().e());
                        with.append("cell_type", homeGoods.getCellType());
                        if (c != null) {
                            with.append(c);
                        } else {
                            with.appendSafely("p_rec", (Object) homeGoods.p_rec);
                        }
                        RouterService.getInstance().go(view.getContext(), linkUrl, with.append("tag_goods_idx", DoubleRankingListEntranceView.this.r).append("tag_goods_id", homeGoods.goods_id).appendSafely("ranking_list_tag", homeGoods.getRankingListTagTrackInfo()).click().track());
                    }
                }
            }
        };
        if (!v()) {
            u();
        }
    }

    public DoubleRankingListEntranceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.s = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_default_home.widget.DoubleRankingListEntranceView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view.getTag() instanceof HomeGoods) {
                    HomeGoods homeGoods = (HomeGoods) view.getTag();
                    EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(view.getContext());
                    HomeRankingListTag rankingListTag = homeGoods.getRankingListTag();
                    if (rankingListTag == null) {
                        return;
                    }
                    String linkUrl = rankingListTag.getLinkUrl();
                    with.pageElSn(1460392);
                    if (!TextUtils.isEmpty(linkUrl)) {
                        n.d(homeGoods);
                        HashMap<String, String> c = n.c(homeGoods.getTrackInfo());
                        with.append("list_type", g.b().e());
                        with.append("cell_type", homeGoods.getCellType());
                        if (c != null) {
                            with.append(c);
                        } else {
                            with.appendSafely("p_rec", (Object) homeGoods.p_rec);
                        }
                        RouterService.getInstance().go(view.getContext(), linkUrl, with.append("tag_goods_idx", DoubleRankingListEntranceView.this.r).append("tag_goods_id", homeGoods.goods_id).appendSafely("ranking_list_tag", homeGoods.getRankingListTagTrackInfo()).click().track());
                    }
                }
            }
        };
        u();
    }

    private void u() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c01c9, (ViewGroup) this, true);
        this.p = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090220);
        this.q = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f090bbd);
    }
}
