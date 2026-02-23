package com.xunmeng.pinduoduo.sku.view;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.android_ui.NearbyViewWithText;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.MemberInfo;
import com.xunmeng.pinduoduo.sku.n.a;
import com.xunmeng.pinduoduo.sku.n.p;
import com.xunmeng.pinduoduo.sku.n.r;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import java.util.ArrayList;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public a f21001a;
    public ViewGroup b;
    protected NearbyViewWithText c;
    protected TextView d;
    public TextView e;
    public boolean f;
    private CombineGroup o;
    private boolean p;
    private boolean q = true;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void bC();

        void br(CombineGroup combineGroup);
    }

    private void r(CombineGroup combineGroup) {
        ArrayList arrayList = new ArrayList();
        if (combineGroup != null) {
            Iterator V = l.V(combineGroup.getMemberInfoList());
            while (V.hasNext()) {
                MemberInfo memberInfo = (MemberInfo) V.next();
                if (memberInfo != null) {
                    arrayList.add(memberInfo.getAvatar());
                }
            }
        }
        NearbyViewWithText nearbyViewWithText = this.c;
        if (nearbyViewWithText != null) {
            nearbyViewWithText.o(arrayList, null);
        }
    }

    private void s(long j, boolean z, boolean z2) {
        int i;
        if (z2) {
            this.d.setText(R.string.app_sku_common_auto_trans_buy_multi_toast);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i = R.string.app_sku_common_checkout_yellow_tip_left;
        } else {
            i = R.string.app_sku_common_checkout_yellow_tip_left_no_group;
        }
        spannableStringBuilder.append((CharSequence) ImString.getString(i));
        String regularFormatPrice = SourceReFormat.regularFormatPrice(j);
        spannableStringBuilder.append((CharSequence) regularFormatPrice);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-2085340), spannableStringBuilder.length() - l.m(regularFormatPrice), spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) ImString.getString((int) R.string.app_sku_common_checkout_yellow_tip_right));
        if (this.d.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.d.getLayoutParams();
            if (z) {
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = ScreenUtil.dip2px(2.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = 0;
            }
        }
        l.O(this.d, spannableStringBuilder);
    }

    public void g(long j, CombineGroup combineGroup, boolean z) {
        Context context;
        this.o = combineGroup;
        boolean z2 = false;
        if ((!com.xunmeng.pinduoduo.sku_service.util.a.b() || !z) && j == 0) {
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f = false;
            return;
        }
        j();
        if (this.q) {
            this.q = false;
            NearbyViewWithText nearbyViewWithText = this.c;
            if (nearbyViewWithText != null) {
                context = nearbyViewWithText.getContext();
            } else {
                context = null;
            }
            EventTrackSafetyUtils.with(context).pageElSn(4842358).impr().track();
        }
        boolean z3 = true;
        this.f = true;
        h();
        if (z) {
            NearbyViewWithText nearbyViewWithText2 = this.c;
            if (nearbyViewWithText2 != null) {
                nearbyViewWithText2.o(null, null);
            }
            if (combineGroup != null) {
                z2 = true;
            }
            s(j, z2, true);
            this.e.setText(R.string.app_sku_common_buy_single);
        } else {
            r(combineGroup);
            if (combineGroup == null) {
                z3 = false;
            }
            s(j, z3, false);
            this.e.setText(R.string.app_sku_common_buy_multi);
        }
        this.b.setOnClickListener(this);
        this.b.setContentDescription(this.d.getText());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h() {
        if (!this.p) {
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(boolean z) {
        int i;
        this.f = z;
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void j() {
        this.c = (NearbyViewWithText) this.b.findViewById(R.id.pdd_res_0x7f090c8a);
        this.d = (TextView) this.b.findViewById(R.id.pdd_res_0x7f091c7f);
        this.e = (TextView) this.b.findViewById(R.id.pdd_res_0x7f09037a);
        NearbyViewWithText nearbyViewWithText = this.c;
        if (nearbyViewWithText != null) {
            nearbyViewWithText.q(24, 0, 0, false);
        }
        p.a(this.e, -1, -1275068417);
    }

    public void k() {
        com.xunmeng.pinduoduo.sku.n.a.b(this.b, 1, 0, CommandConfig.VIDEO_DUMP, new a.InterfaceC0859a(this) { // from class: com.xunmeng.pinduoduo.sku.view.i
            private final h b;

            @Override // com.xunmeng.pinduoduo.sku.n.a.InterfaceC0859a
            public void a() {
                this.b.n();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public void l(int i) {
        this.b.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    public h(ViewGroup viewGroup, a aVar) {
        this.b = viewGroup;
        this.f21001a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        EventTrackSafetyUtils.with(this.c.getContext()).pageElSn(4842358).click().track();
        r.b("SkuYellowTipView", "用户点击“去拼单”按钮");
        this.f21001a.br(this.o);
    }

    public void m(boolean z) {
        this.p = z;
    }
}
