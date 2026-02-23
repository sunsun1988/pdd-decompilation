package com.xunmeng.pinduoduo.timeline.momentchat.f;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.timeline.b.bn;
import com.xunmeng.pinduoduo.timeline.momentchat.entity.ChatReceiveInfo;
import com.xunmeng.pinduoduo.timeline.redenvelope.c.i;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.pay.SafetyPayNumberView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d extends RecyclerView.ViewHolder {
    private ImageView e;
    private TextView f;
    private TextView g;
    private TextView h;
    private LinearLayout i;
    private SafetyPayNumberView j;
    private LinearLayout k;
    private View l;

    public void b(ChatReceiveInfo chatReceiveInfo, boolean z) {
        int i;
        if (chatReceiveInfo == null) {
            return;
        }
        if (z) {
            this.l.setScaleX(1.2f);
            this.i.setScaleX(1.2f);
            this.l.setScaleY(1.2f);
            this.i.setScaleY(1.2f);
        } else {
            this.l.setScaleX(1.0f);
            this.i.setScaleX(1.0f);
            this.l.setScaleY(1.0f);
            this.i.setScaleY(1.0f);
        }
        ChatReceiveInfo.OwnerInfo ownerInfo = chatReceiveInfo.getOwnerInfo();
        if (ownerInfo != null) {
            com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(ownerInfo.getAvatar()).transform(new CenterCrop(this.itemView.getContext()), new com.xunmeng.pinduoduo.glide.a(this.itemView.getContext(), ScreenUtil.dip2px(0.5f), 167772160)).diskCacheStrategy(DiskCacheStrategy.ALL).into(this.e);
            l.O(this.f, ImString.getString(R.string.app_timeline_red_push_follow_buy_desc_info, i.a(ownerInfo.getDisplayName(), 11)));
        }
        this.itemView.setTag(ownerInfo);
        l.O(this.h, chatReceiveInfo.getWish());
        TextView textView = this.g;
        if (chatReceiveInfo.getDispendsType() == 2) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        if (chatReceiveInfo.getOpenAmount() > 0) {
            this.i.setVisibility(0);
            this.k.setVisibility(0);
            this.j.setText(i.b(chatReceiveInfo.getOpenAmount()));
            return;
        }
        this.i.setVisibility(8);
        this.k.setVisibility(8);
    }

    public d(final View view) {
        super(view);
        this.l = view.findViewById(R.id.pdd_res_0x7f090e54);
        this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ba9);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091a1c);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f0907e2);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091a90);
        this.i = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ef9);
        this.j = (SafetyPayNumberView) view.findViewById(R.id.pdd_res_0x7f0910ff);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e34);
        this.k = linearLayout;
        linearLayout.setOnClickListener(e.f23798a);
        com.xunmeng.pinduoduo.timeline.redenvelope.d.a.a().o(false).k(-42685).n(false).j(ScreenUtil.dip2px(28.0f)).l(-669167).m(ScreenUtil.dip2px(1.5f)).i(view.findViewById(R.id.pdd_res_0x7f091e0f));
        this.e.setOnClickListener(new View.OnClickListener(view) { // from class: com.xunmeng.pinduoduo.timeline.momentchat.f.f

            /* renamed from: a  reason: collision with root package name */
            private final View f23799a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                d.c(this.f23799a, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23799a = view;
            }
        });
    }

    public static d a(ViewGroup viewGroup) {
        return new d(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c06a3, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(View view, View view2) {
        if (!aa.a() && (view.getTag() instanceof ChatReceiveInfo.OwnerInfo)) {
            RouterService.getInstance().builder(view2.getContext(), ((ChatReceiveInfo.OwnerInfo) view.getTag()).getUserInfoUrl()).r();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(View view) {
        if (aa.a()) {
            return;
        }
        RouterService.getInstance().builder(view.getContext(), bn.b()).r();
    }
}
