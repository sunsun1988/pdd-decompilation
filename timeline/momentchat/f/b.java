package com.xunmeng.pinduoduo.timeline.momentchat.f;

import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.timeline.momentchat.entity.ChatOpenedUser;
import com.xunmeng.pinduoduo.timeline.redenvelope.c.i;
import com.xunmeng.pinduoduo.util.aa;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends RecyclerView.ViewHolder {
    private ImageView d;
    private TextView e;
    private TextView f;
    private TextView g;
    private TextView h;

    public void b(ChatOpenedUser chatOpenedUser) {
        if (chatOpenedUser == null) {
            return;
        }
        this.itemView.setTag(chatOpenedUser);
        int i = 0;
        com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(chatOpenedUser.getAvatar()).transform(new CenterCrop(this.itemView.getContext()), new com.xunmeng.pinduoduo.glide.a(this.itemView.getContext(), ScreenUtil.dip2px(0.5f), 167772160)).into(this.d);
        l.O(this.e, chatOpenedUser.getDisplayName());
        l.O(this.f, i.c(chatOpenedUser.getTimestamp()));
        l.O(this.g, i.b(chatOpenedUser.getAmount()).concat("元"));
        TextView textView = this.h;
        if (!chatOpenedUser.isLucky()) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    public b(final View view) {
        super(view);
        this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b70);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091a0b);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091a09);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091a0a);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091751);
        this.d.setOnClickListener(new View.OnClickListener(view) { // from class: com.xunmeng.pinduoduo.timeline.momentchat.f.c

            /* renamed from: a  reason: collision with root package name */
            private final View f23797a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                b.c(this.f23797a, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23797a = view;
            }
        });
        Drawable drawable = view.getResources().getDrawable(R.drawable.pdd_res_0x7f070459);
        this.h.setCompoundDrawablePadding(ScreenUtil.dip2px(1.0f));
        this.h.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public static b a(ViewGroup viewGroup) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c06a2, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(View view, View view2) {
        if (!aa.a() && (view.getTag() instanceof ChatOpenedUser)) {
            RouterService.getInstance().builder(view2.getContext(), ((ChatOpenedUser) view.getTag()).getJumpUrl()).r();
        }
    }
}
