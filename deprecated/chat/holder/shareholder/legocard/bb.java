package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard;

import android.content.Context;
import android.os.Build;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.NewBubbleConstraintLayout;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego.LegoCardContext;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.props.LegoCardProps;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Arrays;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class bb extends BaseShareViewHolder {
    private NewBubbleConstraintLayout X;
    private FrameLayout Y;
    private Context Z;
    private a aa;
    private a ab;
    private LegoCardProps ac;
    private LegoCardContext ad;
    private View ae;
    private TextView af;
    private final List<String> ag = com.xunmeng.pinduoduo.chat.api.foundation.f.g(com.xunmeng.pinduoduo.apollo.a.l().y("chat.lego_wrap_black_list", com.xunmeng.pinduoduo.chat.api.foundation.f.e(Arrays.asList("mall_consult_customization", "mall_consult_customization_confirm_to_mall", "circle_common_goods_group_share_lego", "circle_common_goods_share_lego", "invite_fav_mall_msg", "mall_shopping_gift", "stock_reduce_push_template"))), String.class);

    private void ah(Message message, int i, Boolean bool) {
        z(this.X, message, i);
        C(this.X, message, bool);
        int b = com.xunmeng.pinduoduo.chat.foundation.utils.c.b(this.X.getContext()) + ScreenUtil.dip2px(5.0f);
        int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.a.a(message).g(ck.f14274a).g(cl.f14275a).g(be.f14241a).g(bf.f14242a).g(bg.f14243a).g(bh.f14244a).c(0));
        if (b2 > 0) {
            b = ScreenUtil.dip2px(b2);
        }
        if (!this.ag.contains(message.getLstMessage().getTemplateName())) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.X.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            this.Y.setLayoutParams(new ConstraintLayout.LayoutParams(-2, -2));
            this.X.setMaxWidth(b);
            this.aa.d = b;
            this.aa.j = false;
        } else if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.a.a(message).g(bi.f14245a).g(bj.f14246a).g(bk.f14247a).g(bl.f14248a).g(bm.f14249a).g(bn.f14250a).c(0)) == 1) {
            this.X.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.Y.setLayoutParams(new ConstraintLayout.LayoutParams(-2, -2));
            this.aa.d = b;
        } else {
            this.Y.getLayoutParams().width = 0;
            this.X.getLayoutParams().width = b;
        }
        this.aa.h = (String) m.b.a(this.ad).g(bp.f14252a).b();
        this.aa.n(message, (com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a) m.b.a(this.ad).g(bq.f14253a).b());
        this.X.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.br

            /* renamed from: a  reason: collision with root package name */
            private final bb f14254a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14254a.M(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14254a = this;
            }
        });
        this.aa.p(this.r);
        if (TextUtils.equals((String) m.a.a(message).g(bs.f14255a).g(bt.f14256a).g(bu.f14257a).g(bv.f14258a).b(), "animation-emotion")) {
            this.X.setMaxWidth(ScreenUtil.dip2px(100.0f));
        } else if (Build.VERSION.SDK_INT >= 23) {
            NewBubbleConstraintLayout newBubbleConstraintLayout = this.X;
            newBubbleConstraintLayout.setForeground(newBubbleConstraintLayout.getContext().getDrawable(R.drawable.pdd_res_0x7f070162));
        }
        if (com.xunmeng.pinduoduo.chat.foundation.utils.au.a(com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.c(message)) && message.getLstMessage().isShowAuto()) {
            String showAutoHint = message.getLstMessage().getShowAutoHint();
            if (TextUtils.isEmpty(showAutoHint)) {
                showAutoHint = ImString.getString((int) R.string.app_chat_robot_reply);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.af, showAutoHint);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ae, 0);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.ae, 8);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void D() {
        this.aa.s();
        a aVar = this.ab;
        if (aVar != null) {
            aVar.s();
        }
    }

    public void a() {
        a aVar = this.aa;
        if (aVar != null) {
            aVar.l();
        }
    }

    public void b(LegoCardProps legoCardProps) {
        this.ac = legoCardProps;
        this.aa.e = legoCardProps;
    }

    public void c(LegoCardContext legoCardContext) {
        this.ad = legoCardContext;
        this.aa.f = legoCardContext;
    }

    public void f(Message message, ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.ab == null) {
            a aVar = new a(5);
            this.ab = aVar;
            aVar.c = this.X;
            this.ab.k(viewGroup);
        }
        if (TextUtils.isEmpty((String) m.b.a(message).g(bc.f14239a).g(bd.f14240a).g(bo.f14251a).g(bz.f14262a).g(cg.f14270a).g(ch.f14271a).c(com.pushsdk.a.d))) {
            viewGroup.setVisibility(8);
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_lego_attach_render_empty_5900", true)) {
                return;
            }
        } else {
            viewGroup.setVisibility(0);
        }
        this.ab.m(false);
        this.ab.d = com.xunmeng.pinduoduo.chat.foundation.utils.c.b(viewGroup.getContext());
        if (!this.ag.contains(message.getLstMessage().getTemplateName())) {
            this.ab.j = false;
        } else {
            com.xunmeng.pinduoduo.chat.foundation.utils.c.a(viewGroup);
        }
        this.ab.e = this.ac;
        this.ab.f = this.ad;
        this.ab.g = h();
        this.ab.h = (String) m.b.a(this.ad).g(ci.f14272a).b();
        this.ab.n(message, (com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a) m.b.a(this.ad).g(cj.f14273a).b());
    }

    public void g() {
        m.b.a(this.aa).f(cd.f14267a);
        m.b.a(this.ab).f(ce.f14268a);
    }

    public com.xunmeng.pinduoduo.chat.foundation.baseComponent.e h() {
        return new com.xunmeng.pinduoduo.chat.foundation.baseComponent.e(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.cf

            /* renamed from: a  reason: collision with root package name */
            private final bb f14269a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
            public boolean handleEvent(Event event) {
                return this.f14269a.i(event);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14269a = this;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean i(Event event) {
        LegoCardProps legoCardProps;
        if (event != null && (legoCardProps = this.ac) != null && legoCardProps.eventHandler != null) {
            return this.ac.eventHandler.handleEvent(event);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void x(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 23) {
            viewGroup.setForeground(null);
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void C(View view, Message message, Boolean bool) {
        Integer num = (Integer) m.a.a(message).g(bw.f14259a).g(bx.f14260a).g(by.f14261a).g(ca.f14264a).g(cb.f14265a).g(cc.f14266a).b();
        if (num != null && com.xunmeng.pinduoduo.aop_defensor.p.b(num) == 1 && (view instanceof NewBubbleConstraintLayout)) {
            NewBubbleConstraintLayout newBubbleConstraintLayout = (NewBubbleConstraintLayout) view;
            newBubbleConstraintLayout.setBubbleColor(0);
            newBubbleConstraintLayout.setEdgeWidth(0);
            return;
        }
        super.C(view, message, bool);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void M(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a()) {
            this.aa.q();
        }
    }

    public void e(Message message, ViewGroup viewGroup) {
        if (com.xunmeng.pinduoduo.chat.foundation.utils.ab.c()) {
            f(message, viewGroup);
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, int i) {
        super.u(view, i);
        this.Z = view.getContext();
        this.X = (NewBubbleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090df1);
        this.Y = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0901d6);
        x(this.X);
        this.X.getLayoutParams().width = com.xunmeng.pinduoduo.chat.foundation.utils.c.b(this.Z) + ScreenUtil.dip2px(5.0f);
        if (i == 0) {
            this.X.u(ScreenUtil.dip2px(5.0f), 0, 0, 0);
            this.X.setArrowLocation(NewBubbleConstraintLayout.ArrowLocation.LEFT);
        } else {
            this.X.u(0, 0, ScreenUtil.dip2px(5.0f), 0);
            this.X.setArrowLocation(NewBubbleConstraintLayout.ArrowLocation.RIGHT);
        }
        a aVar = new a(1);
        this.aa = aVar;
        aVar.c = this.X;
        this.aa.k(this.Y);
        this.ae = view.findViewById(R.id.pdd_res_0x7f090499);
        this.af = (TextView) view.findViewById(R.id.pdd_res_0x7f09193b);
    }

    public void d(Message message, int i, Boolean bool) {
        ah(message, i, bool);
    }
}
