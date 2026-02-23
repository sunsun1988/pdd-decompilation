package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallDecorationResponse;
import com.xunmeng.pinduoduo.mall.entity.ai;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ay {

    /* renamed from: a  reason: collision with root package name */
    public TextView f17666a;
    public TextView b;
    public ViewGroup c;
    public View d;
    public View e;
    public ImageView f;
    public TextView g;
    public IconView h;
    private MallCombinationInfo n;
    private boolean o;
    private int p;
    private boolean q = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(MallDecorationResponse.FavoriteInfo favoriteInfo, float f, float f2, boolean z) {
        boolean z2;
        int i;
        int i2;
        int i3 = 0;
        if (favoriteInfo != null && (favoriteInfo.getUserNumber() != 0 || (!TextUtils.isEmpty(favoriteInfo.getFavCount()) && !com.xunmeng.pinduoduo.aop_defensor.l.R("0", favoriteInfo.getFavCount())))) {
            z2 = true;
        } else {
            z2 = false;
        }
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            i = viewGroup.getMeasuredWidth();
        } else {
            i = 0;
        }
        if (i < f + f2 + ScreenUtil.dip2px(7.0f)) {
            z2 = false;
        }
        TextView textView = this.b;
        if (textView != null) {
            if (z2) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
        }
        View view = this.d;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, (z && z2) ? 8 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(MallCombinationInfo.BoardCellInfo boardCellInfo, View view) {
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        NewEventTrackerUtils.with(context).pageElSn(7751519).append("board_cate_id", boardCellInfo.catType).append("board_rank", boardCellInfo.rank).append("board_type", boardCellInfo.catName).click().track();
        RouterService.getInstance().builder(context, boardCellInfo.landingPageUrl).r();
    }

    public void i(MallCombinationInfo mallCombinationInfo, int i) {
        List<ai.a> list;
        this.p = i;
        if (mallCombinationInfo == null) {
            return;
        }
        this.n = mallCombinationInfo;
        MallCombinationInfo.c mallBasicInfo = mallCombinationInfo.getMallBasicInfo();
        if (mallBasicInfo == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.mall.c.s.as() && mallCombinationInfo.boardCellInfo != null) {
            final MallCombinationInfo.BoardCellInfo boardCellInfo = mallCombinationInfo.boardCellInfo;
            String str = com.pushsdk.a.d;
            if (this.o) {
                list = boardCellInfo.promotionBoardName;
                if (boardCellInfo.promotionTitleIcon != null) {
                    str = boardCellInfo.promotionTitleIcon.i;
                }
                IconView iconView = this.h;
                if (iconView != null) {
                    iconView.setTextColor(-1);
                }
            } else {
                list = boardCellInfo.normalBoardName;
                if (boardCellInfo.normalTitleIcon != null) {
                    str = boardCellInfo.normalTitleIcon.i;
                }
                IconView iconView2 = this.h;
                if (iconView2 != null) {
                    iconView2.setTextColor(-2085340);
                }
            }
            ImageView imageView = this.f;
            if (imageView != null) {
                GlideUtils.with(imageView.getContext()).load(str).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.f);
            }
            TextView textView = this.g;
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, com.xunmeng.pinduoduo.mall.n.e.a(textView, list));
            }
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            View view = this.e;
            if (view != null) {
                if (!this.q) {
                    this.q = true;
                    NewEventTrackerUtils.with(view.getContext()).pageElSn(7751519).append("board_cate_id", boardCellInfo.catType).append("board_rank", boardCellInfo.rank).append("board_type", boardCellInfo.catName).impr().track();
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.e, 0);
                this.e.setOnClickListener(new View.OnClickListener(boardCellInfo) { // from class: com.xunmeng.pinduoduo.mall.holder.az

                    /* renamed from: a  reason: collision with root package name */
                    private final MallCombinationInfo.BoardCellInfo f17667a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        ay.m(this.f17667a, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17667a = boardCellInfo;
                    }
                });
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        View view2 = this.e;
        if (view2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
        }
        j(mallBasicInfo.k(), mallBasicInfo.l(), i);
    }

    public void k(boolean z) {
        int color;
        String str;
        this.o = z;
        MallCombinationInfo mallCombinationInfo = this.n;
        if (mallCombinationInfo != null && mallCombinationInfo.boardCellInfo != null) {
            i(this.n, this.p);
            return;
        }
        View view = this.d;
        if (view != null) {
            if (z) {
                str = "#99FFFFFF";
            } else {
                str = "#999c9c9c";
            }
            view.setBackgroundColor(com.xunmeng.pinduoduo.mall.c.ac.b(str));
        }
        TextView textView = this.f17666a;
        if (textView != null) {
            if (z) {
                color = com.xunmeng.pinduoduo.mall.c.ac.b("#99FFFFFF");
            } else {
                color = textView.getContext().getResources().getColor(R.color.pdd_res_0x7f06017a);
            }
            this.f17666a.setTextColor(color);
            TextView textView2 = this.b;
            if (textView2 != null) {
                textView2.setTextColor(color);
            }
        }
    }

    public ay(View view) {
        if (view != null) {
            this.f17666a = (TextView) view.findViewById(R.id.pdd_res_0x7f0910be);
            this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f0910bc);
            this.c = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f0914ad);
            this.d = view.findViewById(R.id.pdd_res_0x7f0910bf);
            this.e = view.findViewById(R.id.pdd_res_0x7f0912d9);
            this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f0912db);
            this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f0912e1);
            this.h = (IconView) view.findViewById(R.id.pdd_res_0x7f0912d7);
        }
    }

    public void j(String str, final MallDecorationResponse.FavoriteInfo favoriteInfo, int i) {
        final float f;
        String str2;
        final float f2;
        int i2;
        final boolean z = !TextUtils.isEmpty(str);
        TextView textView = this.f17666a;
        if (textView != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
        }
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f17666a, str);
            f = com.xunmeng.pinduoduo.aop_defensor.h.b(this.f17666a.getPaint(), str);
        } else {
            f = 0.0f;
        }
        if (favoriteInfo != null) {
            if (favoriteInfo.isBlur() && !TextUtils.isEmpty(favoriteInfo.getFavCount())) {
                str2 = favoriteInfo.getFavCount();
            } else {
                str2 = com.xunmeng.pinduoduo.mall.c.n.c(String.valueOf(favoriteInfo.getUserNumber() + i));
            }
        } else {
            str2 = com.pushsdk.a.d;
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.format(R.string.app_mall_already_attention, str2));
            f2 = com.xunmeng.pinduoduo.aop_defensor.h.b(this.b.getPaint(), ImString.format(R.string.app_mall_already_attention, str2));
        } else {
            f2 = 0.0f;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Mall, "SaleRankWrapper#updateSalesAndAttentions", new Runnable(this, favoriteInfo, f, f2, z) { // from class: com.xunmeng.pinduoduo.mall.holder.ba

            /* renamed from: a  reason: collision with root package name */
            private final ay f17670a;
            private final MallDecorationResponse.FavoriteInfo b;
            private final float c;
            private final float d;
            private final boolean e;

            @Override // java.lang.Runnable
            public void run() {
                this.f17670a.l(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17670a = this;
                this.b = favoriteInfo;
                this.c = f;
                this.d = f2;
                this.e = z;
            }
        });
    }
}
