package com.xunmeng.pinduoduo.timeline.view;

import android.app.Activity;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.QuickReplyInfo;
import com.xunmeng.pinduoduo.timeline.view.MomentQuickReplyLayout;
import com.xunmeng.pinduoduo.ui.widget.IconFontUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentQuickReplyLayout extends LinearLayout {
    private RecyclerView b;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a extends RecyclerView.ViewHolder {
        private final TextView c;

        public static a a(ViewGroup viewGroup) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0667, viewGroup, false));
        }

        public void b(String str) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, str);
        }

        public a(View view) {
            super(view);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091aa0);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        private final List<String> b;
        private ItemFlex c;
        private final Moment d;
        private String e;

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            if (i == 1) {
                return a.a(viewGroup);
            }
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0677, viewGroup, false));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ boolean a() {
            return !this.b.isEmpty();
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.c.getCount();
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return this.c.getItemViewType(i);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            int positionStart;
            if (viewHolder instanceof a) {
                ((a) viewHolder).b(this.e);
            } else if ((viewHolder instanceof c) && (positionStart = i - this.c.getPositionStart(2)) >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
                ((c) viewHolder).a((String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, positionStart), this.d);
            }
        }

        public b(List<String> list, String str, Moment moment) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            ItemFlex itemFlex = new ItemFlex();
            this.c = itemFlex;
            itemFlex.add(1, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.view.ba

                /* renamed from: a  reason: collision with root package name */
                private final MomentQuickReplyLayout.b f24996a;

                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return this.f24996a.a();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24996a = this;
                }
            }).add(2, bb.b(arrayList)).build();
            arrayList.clear();
            arrayList.addAll(list);
            this.e = str;
            this.d = moment;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class c extends RecyclerView.ViewHolder {
        private final TextView c;
        private Moment d;

        public void a(String str, Moment moment) {
            this.d = moment;
            com.xunmeng.pinduoduo.rich.g.a(str).c().q(this.c);
        }

        public c(final View view) {
            super(view);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0917c3);
            this.c = textView;
            textView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, view) { // from class: com.xunmeng.pinduoduo.timeline.view.bc
                private final MomentQuickReplyLayout.c b;
                private final View c;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.b(this.c, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = view;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view2) {
                    com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(View view, View view2) {
            Fragment fragment;
            String goodsId;
            int businessType;
            Context context = view.getContext();
            final Activity a2 = com.xunmeng.pinduoduo.social.common.util.au.a(context);
            PLog.logI("MomentQuickReplyLayout", "onClick context is " + context + ", activity is " + a2, "0");
            if (a2 instanceof BaseActivity) {
                fragment = ((BaseActivity) a2).currentFragment();
            } else {
                fragment = null;
            }
            Fragment fragment2 = fragment;
            if (com.xunmeng.pinduoduo.social.common.comment.e.a()) {
                com.xunmeng.pinduoduo.social.common.comment.e.c(context, com.xunmeng.pinduoduo.social.common.comment.aa.b(this.d, null, this.c.getText().toString(), null, 1, 42), new com.xunmeng.pinduoduo.social.common.comment.v<com.xunmeng.pinduoduo.social.common.comment.y>() { // from class: com.xunmeng.pinduoduo.timeline.view.MomentQuickReplyLayout.c.1
                    @Override // com.xunmeng.pinduoduo.social.common.comment.v
                    /* renamed from: f */
                    public void c(com.xunmeng.pinduoduo.social.common.comment.y yVar, HttpError httpError) {
                        ActivityToastUtil.showActivityToast(a2, com.xunmeng.pinduoduo.social.common.comment.x.h(httpError));
                    }

                    @Override // com.xunmeng.pinduoduo.social.common.comment.v
                    /* renamed from: h */
                    public void b(com.xunmeng.pinduoduo.social.common.comment.y yVar) {
                        com.xunmeng.pinduoduo.social.common.comment.x.d(yVar);
                        com.xunmeng.pinduoduo.amui.toast.a.e(ImString.get(R.string.app_timeline_push_popup_comment_text)).v(IconFontUtils.getCommonIconFontDrawable(34.0f, ImString.get(R.string.app_timeline_toast_success_icon), ImString.getString((int) R.color.pdd_res_0x7f060086))).x(a2);
                    }

                    @Override // com.xunmeng.pinduoduo.social.common.comment.v
                    /* renamed from: g */
                    public void a(com.xunmeng.pinduoduo.social.common.comment.y yVar) {
                    }
                });
            } else {
                com.xunmeng.pinduoduo.timeline.redenvelope.c.k.a(this.d, a2, fragment2, this.c.getText().toString(), 1, 42, 5, null, null);
            }
            Moment.Goods goods = this.d.getGoods();
            String str = com.pushsdk.a.d;
            if (goods == null) {
                goodsId = com.pushsdk.a.d;
            } else {
                goodsId = this.d.getGoods().getGoodsId();
            }
            if (this.d.getQuickReplyInfo() != null) {
                str = this.d.getQuickReplyInfo().getQuestionId();
            }
            if (this.d.getQuickReplyInfo() == null) {
                businessType = -1;
            } else {
                businessType = this.d.getQuickReplyInfo().getBusinessType();
            }
            com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.d).pageElSn(6169972).append("goods_id", goodsId).appendSafely("question_id", str).appendSafely("business_type", (Object) Integer.valueOf(businessType)).click().track();
        }
    }

    public void a(Moment moment) {
        if (moment == null) {
            setVisibility(8);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075pK", "0");
            return;
        }
        QuickReplyInfo quickReplyInfo = moment.getQuickReplyInfo();
        if (quickReplyInfo == null) {
            setVisibility(8);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075pL", "0");
            return;
        }
        List<String> replyPhrase = quickReplyInfo.getReplyPhrase();
        if (replyPhrase != null && !replyPhrase.isEmpty()) {
            setVisibility(0);
            this.b.setAdapter(new b(replyPhrase, quickReplyInfo.getGuideText(), moment));
            return;
        }
        setVisibility(8);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075pM", "0");
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.pdd_res_0x7f09147a);
        this.b = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
    }

    public MomentQuickReplyLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MomentQuickReplyLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
