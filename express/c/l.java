package com.xunmeng.pinduoduo.express.c;

import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.express.entry.MarketEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l extends RecyclerView.ViewHolder {
    private ImageView d;
    private TextView e;
    private TextView f;
    private TextView g;
    private View h;
    private View i;
    private ImageView j;

    public void a(final MarketEntity marketEntity, boolean z) {
        if (marketEntity == null) {
            com.xunmeng.pinduoduo.express.util.f.b(this.itemView, false);
            return;
        }
        com.xunmeng.pinduoduo.express.util.f.b(this.itemView, true);
        if (marketEntity.getEntryType() == 1) {
            com.xunmeng.pinduoduo.express.util.f.b(this.itemView, true);
            double displayWidth = ScreenUtil.getDisplayWidth(this.itemView.getContext());
            Double.isNaN(displayWidth);
            this.j.getLayoutParams().height = (int) ((displayWidth * 64.0d) / 375.0d);
            GlideUtils.with(this.j.getContext()).load(marketEntity.getIconUrl()).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).build().into(this.j);
            this.j.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.c.l.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (com.xunmeng.pinduoduo.util.aa.a()) {
                        return;
                    }
                    RouterService.getInstance().go(view.getContext(), marketEntity.getJumpUrl(), EventTrackSafetyUtils.with(view.getContext()).pageElSn(984914).append("activityType", marketEntity.getActivityType()).append("userType", marketEntity.getUserType()).appendSafely("ad", (Object) marketEntity.getPrecTracker()).click().track());
                }
            });
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.j, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.d, 8);
            this.e.setVisibility(8);
            this.f.setVisibility(8);
            this.g.setVisibility(8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.j, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.d, 0);
            this.e.setVisibility(0);
            this.f.setVisibility(0);
            this.g.setVisibility(0);
            GlideUtils.with(this.d.getContext()).load(marketEntity.getIconUrl()).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).build().into(this.d);
            String titleWithStyle = marketEntity.getTitleWithStyle();
            if (!TextUtils.isEmpty(titleWithStyle) && titleWithStyle.contains("#{")) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, Html.fromHtml(titleWithStyle.replace("#{", "<font color=\"#e02e24\">").replace("}", "</font>")));
                this.itemView.setOnClickListener(new View.OnClickListener(marketEntity) { // from class: com.xunmeng.pinduoduo.express.c.m

                    /* renamed from: a  reason: collision with root package name */
                    private final MarketEntity f14761a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        l.c(this.f14761a, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14761a = marketEntity;
                    }
                });
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, marketEntity.getTitle());
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, marketEntity.getDesc());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, marketEntity.getButtonText());
            this.g.setOnClickListener(new View.OnClickListener(marketEntity) { // from class: com.xunmeng.pinduoduo.express.c.n

                /* renamed from: a  reason: collision with root package name */
                private final MarketEntity f14762a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    l.b(this.f14762a, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14762a = marketEntity;
                }
            });
        }
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
    }

    public l(View view) {
        super(view);
        this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f091068);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f09106b);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f09106a);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091069);
        this.h = view.findViewById(R.id.pdd_res_0x7f091065);
        this.i = view.findViewById(R.id.pdd_res_0x7f091067);
        this.j = (ImageView) view.findViewById(R.id.pdd_res_0x7f09106c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(MarketEntity marketEntity, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        PLog.logI("ExpressMarketHolder", "click market holder, " + marketEntity.toString(), "0");
        RouterService.getInstance().go(view.getContext(), marketEntity.getJumpUrl(), EventTrackSafetyUtils.with(view.getContext()).pageElSn(984914).append("activityType", marketEntity.getActivityType()).append("userType", marketEntity.getUserType()).click().track());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(MarketEntity marketEntity, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        PLog.logI("ExpressMarketHolder", "click market holder, " + marketEntity.toString(), "0");
        RouterService.getInstance().go(view.getContext(), marketEntity.getJumpUrl(), EventTrackSafetyUtils.with(view.getContext()).pageElSn(984914).append("activityType", marketEntity.getActivityType()).append("userType", marketEntity.getUserType()).click().track());
    }
}
