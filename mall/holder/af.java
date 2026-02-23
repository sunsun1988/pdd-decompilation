package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.entity.MallRecommendMallInfo;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class af extends RecyclerView.ViewHolder {
    private Context e;
    private RecyclerView f;
    private LinearLayout g;
    private RoundedImageView h;
    private RoundedImageView i;
    private RoundedImageView j;
    private TextView k;
    private View l;
    private com.xunmeng.pinduoduo.mall.b.bj m;
    private com.xunmeng.pinduoduo.mall.a.i n;

    public void a(MallRecommendMallInfo mallRecommendMallInfo, int i, String str, int i2) {
        List<MallRecommendMallInfo.RecommendMallInfo> mallInfos;
        if (mallRecommendMallInfo != null && (mallInfos = mallRecommendMallInfo.getMallInfos()) != null && !mallInfos.isEmpty()) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            layoutParams.height = i2;
            this.itemView.setLayoutParams(layoutParams);
            this.m.a(mallInfos, i);
            final String link = mallRecommendMallInfo.getLink(str);
            this.g.setOnClickListener(new View.OnClickListener(this, link) { // from class: com.xunmeng.pinduoduo.mall.holder.ag

                /* renamed from: a  reason: collision with root package name */
                private final af f17652a;
                private final String b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f17652a.d(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17652a = this;
                    this.b = link;
                }
            });
            this.l.setOnClickListener(new View.OnClickListener(this, link) { // from class: com.xunmeng.pinduoduo.mall.holder.ah

                /* renamed from: a  reason: collision with root package name */
                private final af f17653a;
                private final String b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f17653a.c(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17653a = this;
                    this.b = link;
                }
            });
            if (!TextUtils.isEmpty(mallRecommendMallInfo.getJumpTipWithNum())) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, mallRecommendMallInfo.getJumpTipWithNum());
            } else if (!TextUtils.isEmpty(mallRecommendMallInfo.getJumpTip())) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, mallRecommendMallInfo.getJumpTip());
            }
            List<String> userImageList = mallRecommendMallInfo.getUserImageList();
            if (userImageList != null) {
                for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(userImageList); i3++) {
                    String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(userImageList, i3);
                    RoundedImageView roundedImageView = null;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                roundedImageView = this.j;
                            }
                        } else {
                            roundedImageView = this.i;
                        }
                    } else {
                        roundedImageView = this.h;
                    }
                    if (roundedImageView != null && !TextUtils.isEmpty(str2)) {
                        GlideUtils.with(this.e).load(str2).placeHolder(R.drawable.pdd_res_0x7f0702b8).into(roundedImageView);
                    }
                }
            }
        }
    }

    public af(View view, com.xunmeng.pinduoduo.mall.a.i iVar) {
        super(view);
        this.e = view.getContext();
        this.n = iVar;
        this.g = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091317);
        this.h = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091312);
        this.i = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091319);
        this.j = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f09131a);
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f091318);
        this.l = view.findViewById(R.id.pdd_res_0x7f091316);
        this.f = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091315);
        this.m = new com.xunmeng.pinduoduo.mall.b.bj(this.e);
        this.f.setLayoutManager(new GridLayoutManager(this.e, 2));
        this.f.addItemDecoration(this.m.b());
        this.f.setAdapter(this.m);
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        RouterService.getInstance().go(this.e, str, null);
        NewEventTrackerUtils.with(this.e).pageElSn(1859267).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str, View view) {
        b(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(String str, View view) {
        b(str);
    }
}
