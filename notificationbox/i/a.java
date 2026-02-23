package com.xunmeng.pinduoduo.notificationbox.i;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import com.xunmeng.pinduoduo.notificationbox.entity.SubArticle;
import com.xunmeng.pinduoduo.notificationbox.utils.j;
import com.xunmeng.pinduoduo.notificationbox.utils.k;
import com.xunmeng.pinduoduo.push.PushEntity;
import com.xunmeng.pinduoduo.router.e;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final PushEntity f18513a;
    private final List<SubArticle> b;
    private NotificationItem c;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.notificationbox.i.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0757a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        ImageView f18514a;
        TextView b;
        View c;
        View d;
        PushEntity e;
        int f;

        public void g(final SubArticle subArticle, final int i, boolean z, NotificationItem notificationItem) {
            if (subArticle != null) {
                if (z) {
                    l.T(this.c, 8);
                } else {
                    l.T(this.c, 0);
                }
                this.d.setBackgroundResource(R.drawable.pdd_res_0x7f07032e);
                l.O(this.b, subArticle.getTitle());
                int i2 = this.f;
                if (i2 == 4) {
                    this.itemView.getLayoutParams().height = ScreenUtil.dip2px(80.0f);
                    this.f18514a.getLayoutParams().width = ScreenUtil.dip2px(60.0f);
                    this.f18514a.getLayoutParams().height = ScreenUtil.dip2px(60.0f);
                } else if (i2 == 5) {
                    this.itemView.getLayoutParams().height = ScreenUtil.dip2px(74.0f);
                    this.f18514a.getLayoutParams().width = ScreenUtil.dip2px(50.0f);
                    this.f18514a.getLayoutParams().height = ScreenUtil.dip2px(50.0f);
                } else if (i2 == 6) {
                    this.itemView.getLayoutParams().height = ScreenUtil.dip2px(66.0f);
                    this.f18514a.getLayoutParams().width = ScreenUtil.dip2px(50.0f);
                    this.f18514a.getLayoutParams().height = ScreenUtil.dip2px(50.0f);
                }
                GlideUtils.with(this.itemView.getContext()).load(subArticle.getSquareImage()).build().into(this.f18514a);
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.notificationbox.i.a.a.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (aa.a()) {
                            return;
                        }
                        Message0 message0 = new Message0("notibox_valid_touch_status_changed");
                        message0.put("valid_touch_existed", true);
                        MessageCenter.getInstance().send(message0);
                        ForwardProps C = e.C(subArticle.getUrl());
                        String d = k.d(subArticle.getUrl());
                        String c = k.c(subArticle.getUrl());
                        if (TextUtils.isEmpty(c)) {
                            c = C0757a.this.e.getMsgId();
                        }
                        EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(C0757a.this.itemView.getContext()).pageElSn(57225).append("msg_id", c).append("msg_type", C0757a.this.e.getMsg_type()).append("page_number", i + 1).append("msg_group", C0757a.this.e.getMsg_group()).append("_ex_msg_ordinal", d);
                        j.b(append, subArticle.getUrl());
                        e.a(C0757a.this.itemView.getContext(), C, append.click().track());
                    }
                });
            }
        }

        public C0757a(View view, PushEntity pushEntity, int i) {
            super(view);
            this.f18514a = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
            this.b = (TextView) view.findViewById(R.id.tv_title);
            this.c = view.findViewById(R.id.pdd_res_0x7f091cd2);
            this.d = view.findViewById(R.id.pdd_res_0x7f0913cd);
            this.f = i;
            this.e = pushEntity;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b extends Trackable<SubArticle> {

        /* renamed from: a  reason: collision with root package name */
        public int f18516a;
        public String b;
        public String c;

        public b(SubArticle subArticle, int i, String str, String str2) {
            super(subArticle);
            this.f18516a = i;
            this.b = str;
            this.c = str2;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.b);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0757a c0757a = (C0757a) viewHolder;
        SubArticle subArticle = (SubArticle) l.y(this.b, i);
        boolean z = true;
        if (i != l.u(this.b) - 1) {
            z = false;
        }
        c0757a.g(subArticle, i, z, this.c);
    }

    public a(PushEntity pushEntity, List<SubArticle> list, NotificationItem notificationItem) {
        this.f18513a = pushEntity;
        this.b = list;
        this.c = notificationItem;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0757a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c038c, viewGroup, false), this.f18513a, getItemCount());
    }
}
