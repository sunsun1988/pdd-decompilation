package com.xunmeng.pinduoduo.timeline.h;

import android.arch.lifecycle.MutableLiveData;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsFragment;
import com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.MomentsCommentGoodsViewModel;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ao extends be {
    private static final String m = "ao";
    private Moment.Mall P;
    private int Q;
    private CommentPostcard R;
    private FlexibleIconView S;
    private View T;
    private TextView U;
    private boolean V;
    private final View.OnClickListener W;
    private final View.OnClickListener X;
    private View.OnClickListener Y;
    private RoundedImageView n;
    private TextView o;
    private LinearLayout p;
    private TextView q;
    private View r;
    private TextView s;
    private View t;

    private void Z() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(MomentsCommentGoodsViewModel.a(this.itemView.getContext())).h(ap.f23348a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.h.aq
            private final ao b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.j((MutableLiveData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void aa(View view) {
        this.t = view;
        view.setOnClickListener(this.Y);
        this.S = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f09067b);
        this.U = (TextView) view.findViewById(R.id.pdd_res_0x7f091798);
        this.T = view.findViewById(R.id.pdd_res_0x7f090682);
        this.n = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090b31);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f09197f);
        this.p = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f84);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f091b0c);
        this.r = view.findViewById(R.id.pdd_res_0x7f091b0d);
        this.s = (TextView) view.findViewById(R.id.pdd_res_0x7f09172a);
        Fragment d = d();
        if (d instanceof MomentsCommentGoodsFragment) {
            this.Q = ((MomentsCommentGoodsFragment) d).c();
        }
        if (this.Q == 2) {
            ab();
        }
        ViewGroup.LayoutParams layoutParams = this.p.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = ScreenUtil.dip2px(3.0f);
            this.p.setLayoutParams(layoutParams2);
        }
    }

    private void ab() {
        this.U.setOnClickListener(this.X);
        a();
        e();
    }

    private boolean ac() {
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(MomentsCommentGoodsViewModel.a(this.itemView.getContext())).h(av.f23353a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.h.aw

            /* renamed from: a  reason: collision with root package name */
            private final ao f23354a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f23354a.h((List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23354a = this;
            }
        }).j(false));
    }

    public void a() {
        int i;
        float f;
        int i2 = 0;
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(MomentsCommentGoodsViewModel.a(this.itemView.getContext())).h(au.f23352a).j(false));
        this.V = g;
        TextView textView = this.U;
        if (g) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.T.getLayoutParams();
        if (this.V) {
            f = 44.0f;
        } else {
            f = 12.0f;
        }
        marginLayoutParams.leftMargin = ScreenUtil.dip2px(f);
        FlexibleIconView flexibleIconView = this.S;
        if (!this.V) {
            i2 = 8;
        }
        flexibleIconView.setVisibility(i2);
        this.t.setOnClickListener(this.W);
    }

    public void e() {
        if (this.R != null && ac()) {
            this.S.setText(ImString.get(R.string.app_timeline_icon_selected));
            this.S.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#e02e24"));
            return;
        }
        this.S.setText(ImString.get(R.string.app_timeline_icon_not_selected));
        this.S.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#E0E0E0"));
    }

    public void f(Moment.Mall mall) {
        if (mall == null) {
            return;
        }
        this.P = mall;
        this.R = com.xunmeng.pinduoduo.timeline.goods_selection.b.a.a(mall);
        GlideUtils.with(this.itemView.getContext()).load(com.xunmeng.pinduoduo.arch.foundation.b.f.c(mall.getMallLogo()).j(com.pushsdk.a.d)).build().into(this.n);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, mall.getMallName());
        if (this.Q == 2) {
            a();
            e();
        }
        boolean z = !TextUtils.isEmpty(mall.getMallSales());
        boolean z2 = !TextUtils.isEmpty(mall.getMallFavInfo());
        int i = 8;
        this.q.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.r, 8);
        this.s.setVisibility(8);
        if (z) {
            this.q.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, mall.getMallSales());
        }
        if (z2) {
            View view = this.r;
            if (z) {
                i = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
            this.s.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.s, mall.getMallFavInfo());
        }
        com.xunmeng.pinduoduo.social.common.util.ad.f(this.p, mall.getTagFactory().getRight());
        this.itemView.setTag(mall);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Boolean h(List list) {
        return Boolean.valueOf(list.contains(this.R));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(MutableLiveData mutableLiveData) {
        mutableLiveData.setValue(this.R);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        if (this.V) {
            Z();
        } else if (!com.xunmeng.pinduoduo.util.aa.a() && this.P != null) {
            RouterService.getInstance().builder(this.itemView.getContext(), this.P.getRouteUrl()).r();
        }
    }

    private ao(View view) {
        super(view);
        this.Q = 0;
        this.W = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.h.ar

            /* renamed from: a  reason: collision with root package name */
            private final ao f23349a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23349a.l(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23349a = this;
            }
        };
        this.X = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.h.as

            /* renamed from: a  reason: collision with root package name */
            private final ao f23350a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23350a.k(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23350a = this;
            }
        };
        this.Y = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.h.at

            /* renamed from: a  reason: collision with root package name */
            private final ao f23351a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23351a.i(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23351a = this;
            }
        };
        aa(view);
    }

    public static ao g(ViewGroup viewGroup) {
        return new ao(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0630, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view) {
        List<CommentPostcard> b;
        if (!com.xunmeng.pinduoduo.util.aa.a() && (view.getTag() instanceof Moment.Mall)) {
            Moment.Mall mall = (Moment.Mall) view.getTag();
            CommentPostcard a2 = com.xunmeng.pinduoduo.timeline.goods_selection.b.a.a(mall);
            Fragment d = d();
            if ((d instanceof MomentsCommentGoodsFragment) && (b = ((MomentsCommentGoodsFragment) d).b()) != null && b.contains(a2)) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_comment_malls_selected_added_repeated));
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("comment_selected_goods", JSONFormatUtils.toJson(a2));
                Message0 message0 = new Message0();
                message0.name = "moments_comment_selected_postcard";
                message0.payload = jSONObject;
                MessageCenter.getInstance().send(message0);
                EventTrackSafetyUtils.with(view.getContext()).pageElSn(3664788).append("mall_id", mall.getMallId()).click().track();
            } catch (JSONException e) {
                PLog.logI(m, e.getMessage(), "0");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(5881538).append("mall_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.R).h(ax.f23355a).j(com.pushsdk.a.d)).click().track();
        Z();
    }
}
