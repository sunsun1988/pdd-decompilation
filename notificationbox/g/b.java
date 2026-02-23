package com.xunmeng.pinduoduo.notificationbox.g;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.k;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.notificationbox.entity.AgreeRefundInfo;
import com.xunmeng.pinduoduo.notificationbox.entity.CellActionInfo;
import com.xunmeng.pinduoduo.notificationbox.entity.ExtensionInfo;
import com.xunmeng.pinduoduo.notificationbox.entity.HotAreaInfo;
import com.xunmeng.pinduoduo.notificationbox.entity.KeyWord;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationTemplate;
import com.xunmeng.pinduoduo.notificationbox.entity.OrderInfo;
import com.xunmeng.pinduoduo.notificationbox.widget.AvatarListLayout;
import com.xunmeng.pinduoduo.popup.local.HighLayerData;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends com.xunmeng.pinduoduo.notificationbox.a.b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18485a;
    private TextView R;
    private TextView S;
    private TextView T;
    private TextView U;
    private TextView V;
    private TextView W;
    private AvatarListLayout X;
    private ImageView Y;
    private RecyclerView Z;
    private an aa;
    private ConstraintLayout ab;
    private ConstraintLayout ac;
    private ConstraintLayout ad;
    private TextView ae;
    private TextView af;
    private View ag;
    private TextView ah;
    private ImageView ai;
    private View.OnLongClickListener aj;
    private a ak;
    private View al;
    private ViewStub am;
    private View an;
    protected TextView b;
    protected TextView n;
    protected ImageView o;
    public Context p;
    public BaseFragment q;
    List<NotificationTemplate> r;
    public NotificationItem s;

    private void ao(final CellActionInfo cellActionInfo) {
        if (com.android.efix.d.c(new Object[]{cellActionInfo}, this, f18485a, false, 10062).f1422a || !AbTest.isTrue("ab_chat_enable_show_cell_info_6990", true)) {
            return;
        }
        if (cellActionInfo != null && !TextUtils.isEmpty(cellActionInfo.contentList) && !TextUtils.isEmpty(cellActionInfo.jump_url)) {
            if (this.an == null) {
                this.an = this.am.inflate();
            }
            TextView textView = (TextView) this.an.findViewById(R.id.pdd_res_0x7f091c53);
            TextView textView2 = (TextView) this.an.findViewById(R.id.pdd_res_0x7f091c54);
            ImageView imageView = (ImageView) this.an.findViewById(R.id.pdd_res_0x7f090c32);
            IconSVGView iconSVGView = (IconSVGView) this.an.findViewById(R.id.pdd_res_0x7f0908b6);
            LinearLayout linearLayout = (LinearLayout) this.an.findViewById(R.id.pdd_res_0x7f090fb0);
            if (!TextUtils.isEmpty(cellActionInfo.button)) {
                CellActionInfo.a aVar = (CellActionInfo.a) JSONFormatUtils.fromJson(cellActionInfo.button, CellActionInfo.a.class);
                if (aVar != null && !TextUtils.isEmpty(aVar.b)) {
                    String str = aVar.f18465a;
                    if (TextUtils.isEmpty(str)) {
                        str = "#e02e24";
                    }
                    if (textView2 != null) {
                        textView2.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
                        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, aVar.b);
                    }
                    if (iconSVGView != null) {
                        iconSVGView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
                    }
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(linearLayout, w.f18506a);
                } else {
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(linearLayout, x.f18507a);
                }
            } else {
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(linearLayout, y.f18508a);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String str2 = cellActionInfo.contentList;
            if (!TextUtils.isEmpty(str2)) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(JSONFormatUtils.fromJson2List(str2, CellActionInfo.a.class));
                while (V.hasNext()) {
                    CellActionInfo.a aVar2 = (CellActionInfo.a) V.next();
                    String str3 = aVar2.b;
                    if (!TextUtils.isEmpty(str3)) {
                        String str4 = aVar2.f18465a;
                        if (TextUtils.isEmpty(str4)) {
                            str4 = "#151616";
                        }
                        try {
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) str3);
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor(str4)), length, spannableStringBuilder.length(), 33);
                        } catch (Exception e) {
                            PLog.e("OrderExpressMsgHolder", "bind cell action info set color span error, ", e);
                        }
                    }
                }
            }
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, spannableStringBuilder);
            }
            if (TextUtils.isEmpty(cellActionInfo.cellTagUrl)) {
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(imageView, z.f18509a);
            } else {
                GlideUtils.with(this.itemView.getContext()).load(cellActionInfo.cellTagUrl).into(imageView);
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(imageView, aa.f18471a);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.an, 0);
            final EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(this.q).pageElSn(8717758).append("action_type", cellActionInfo.actionType);
            append.impr().track();
            this.an.setOnClickListener(new View.OnClickListener(this, append, cellActionInfo) { // from class: com.xunmeng.pinduoduo.notificationbox.g.e

                /* renamed from: a  reason: collision with root package name */
                private final b f18488a;
                private final EventTrackSafetyUtils.Builder b;
                private final CellActionInfo c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18488a.G(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18488a = this;
                    this.b = append;
                    this.c = cellActionInfo;
                }
            });
            return;
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.an, v.f18505a);
    }

    private void ap(List<NotificationTemplate> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f18485a, false, 10063).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        arrayList.addAll(list);
        u((NotificationTemplate) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0));
        this.r.clear();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) >= 2) {
            this.r.addAll(arrayList.subList(1, com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList)));
        }
        if (this.s.subOrderExpressShowingStatus == 0) {
            aq();
        } else {
            ar();
        }
    }

    private void aq() {
        if (com.android.efix.d.c(new Object[0], this, f18485a, false, 10065).f1422a) {
            return;
        }
        this.s.subOrderExpressShowingStatus = 0;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.r) > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ag, 0);
            this.ag.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.notificationbox.g.h

                /* renamed from: a  reason: collision with root package name */
                private final b f18491a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18491a.D(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18491a = this;
                }
            });
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
            int i = 0;
            while (V.hasNext()) {
                if (!((NotificationTemplate) V.next()).hasRead) {
                    i++;
                }
            }
            if (!this.s.hasClickedSpread && i > 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.ah, ImString.format(R.string.app_notification_box_unread_remained, Integer.valueOf(i)));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.ah, ImString.get(R.string.app_notification_box_see_more_activities));
            }
            this.ai.setImageResource(R.drawable.pdd_res_0x7f070329);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ag, 8);
        }
        this.Z.setVisibility(8);
    }

    private void ar() {
        if (com.android.efix.d.c(new Object[0], this, f18485a, false, 10066).f1422a) {
            return;
        }
        this.s.subOrderExpressShowingStatus = 2;
        this.Z.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.ag, 0);
        this.ag.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.notificationbox.g.i

            /* renamed from: a  reason: collision with root package name */
            private final b f18492a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f18492a.C(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18492a = this;
            }
        });
        this.aa.a(this.r);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ah, ImString.getString((int) R.string.app_notification_box_collapse));
        this.ai.setImageResource(R.drawable.pdd_res_0x7f070328);
    }

    private void as(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18485a, false, 10067).f1422a) {
            return;
        }
        NewEventTrackerUtils.with(this.itemView.getContext()).click().pageElSn(1936517).append("collapsed_status", i).track();
    }

    private void at(ExtensionInfo extensionInfo) {
        if (com.android.efix.d.c(new Object[]{extensionInfo}, this, f18485a, false, 10068).f1422a || extensionInfo == null) {
            return;
        }
        if (extensionInfo.type == 2) {
            RouterService.getInstance().go(this.p, extensionInfo.linkUrl, null);
            return;
        }
        EventTrackSafetyUtils.with(this.q).pageElSn(3268925).click().track();
        com.xunmeng.pinduoduo.notificationbox.utils.g.e(this.s.orderSn, this.s.mallId, extensionInfo.textType, new CMTCallback<JsonObject>() { // from class: com.xunmeng.pinduoduo.notificationbox.g.b.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18486a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JsonObject jsonObject) {
                OrderInfo.ReviewInfo reviewInfo;
                if (com.android.efix.d.c(new Object[]{new Integer(i), jsonObject}, this, f18486a, false, 10069).f1422a) {
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074do\u0005\u0007%s\u0005\u0007%s", "0", b.this.s.orderSn, com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
                OrderInfo orderInfo = (OrderInfo) JSONFormatUtils.fromJson(jsonObject.get("result"), OrderInfo.class);
                if (orderInfo == null || (reviewInfo = orderInfo.getReviewInfo()) == null) {
                    return;
                }
                if (reviewInfo.getOrderReceipt() == 2) {
                    if (reviewInfo.getToast() != null) {
                        ToastUtil.showSafeToast(b.this.q.getActivity(), reviewInfo.getToast());
                    }
                    b bVar = b.this;
                    bVar.w(orderInfo, bVar.s.orderSn);
                } else if (!TextUtils.isEmpty(reviewInfo.getJumpUrl())) {
                    if (reviewInfo.getToast() != null) {
                        ToastUtil.showSafeToast(b.this.q.getActivity(), reviewInfo.getToast());
                    }
                    RouterService.getInstance().go(b.this.p, reviewInfo.getJumpUrl(), null);
                } else if (reviewInfo.getToast() != null) {
                    ToastUtil.showSafeToast(b.this.q.getActivity(), reviewInfo.getToast());
                } else {
                    ToastUtil.showSafeToast(b.this.q.getActivity(), ImString.get(R.string.app_notification_box_cannot_comment));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f18486a, false, 10074).f1422a) {
                    return;
                }
                super.onFailure(exc);
                ToastUtil.showSafeToast(b.this.q.getActivity(), ImString.get(R.string.no_network));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f18486a, false, 10075).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                ToastUtil.showSafeToast(b.this.q.getActivity(), ImString.get(R.string.no_network));
            }
        });
    }

    private void au(AgreeRefundInfo agreeRefundInfo) {
        if (com.android.efix.d.c(new Object[]{agreeRefundInfo}, this, f18485a, false, 10071).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("afterSalesId", agreeRefundInfo.getAfterSalesId());
        jsonObject.addProperty("tradeOrderSn", agreeRefundInfo.getOrderSn());
        com.xunmeng.pinduoduo.chat.api.foundation.k.c("/api/morder/hotarea/immediately_send_back", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), com.xunmeng.pinduoduo.aj.c.b(), new k.a<JsonObject>(JsonObject.class) { // from class: com.xunmeng.pinduoduo.notificationbox.g.b.2
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.k.a
            /* renamed from: d */
            public void a(k.b bVar, JsonObject jsonObject2) {
                if (com.android.efix.d.c(new Object[]{bVar, jsonObject2}, this, b, false, 10070).f1422a) {
                    return;
                }
                b.this.v(bVar, jsonObject2, "jumpUrl");
            }
        });
    }

    private void av(HotAreaInfo hotAreaInfo) {
        if (com.android.efix.d.c(new Object[]{hotAreaInfo}, this, f18485a, false, 10072).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("mail_order_sn", hotAreaInfo.getMailOrderSn());
        com.xunmeng.pinduoduo.chat.api.foundation.k.c("/api/morder/urge_mall_to_refund", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), com.xunmeng.pinduoduo.aj.c.b(), new k.a<JsonObject>(JsonObject.class) { // from class: com.xunmeng.pinduoduo.notificationbox.g.b.3
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.k.a
            /* renamed from: d */
            public void a(k.b bVar, JsonObject jsonObject2) {
                if (com.android.efix.d.c(new Object[]{bVar, jsonObject2}, this, b, false, 10078).f1422a) {
                    return;
                }
                b.this.v(bVar, jsonObject2, "mall_chat_url");
            }
        });
    }

    private void aw() {
        int i = 0;
        if (!com.android.efix.d.c(new Object[0], this, f18485a, false, 10077).f1422a && (this.itemView.getParent() instanceof RecyclerView)) {
            RecyclerView recyclerView = (RecyclerView) this.itemView.getParent();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                int itemCount = adapter.getItemCount() - 1;
                if (!(layoutManager instanceof LinearLayoutManager) || !((LinearLayoutManager) layoutManager).getReverseLayout()) {
                    i = itemCount;
                }
                if (recyclerView.getChildAdapterPosition(this.itemView) == i) {
                    recyclerView.scrollToPosition(i);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(View view) {
        view.setPressed(false);
        aq();
        as(2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(View view) {
        view.setPressed(false);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
        while (V.hasNext()) {
            NotificationTemplate notificationTemplate = (NotificationTemplate) V.next();
            notificationTemplate.hasRead = true;
            notificationTemplate.firstUnread = false;
        }
        this.s.hasClickedSpread = true;
        ar();
        as(0);
        aw();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(NotificationTemplate notificationTemplate, View view) {
        notificationTemplate.hasRead = true;
        notificationTemplate.firstUnread = false;
        TextView textView = this.T;
        if (textView != null) {
            textView.setVisibility(8);
        }
        new ad(this.s.pushEntity, 0).onClick(view);
    }

    public void t(NotificationItem notificationItem, a aVar, View.OnLongClickListener onLongClickListener) {
        if (com.android.efix.d.c(new Object[]{notificationItem, aVar, onLongClickListener}, this, f18485a, false, 10061).f1422a || aVar == null) {
            return;
        }
        this.ak = aVar;
        this.s = notificationItem;
        this.aj = onLongClickListener;
        this.al.setTag(R.id.pdd_res_0x7f09161e, notificationItem);
        final ExtensionInfo extensionInfo = this.s.getExtensionInfo();
        if (extensionInfo != null) {
            if (extensionInfo.type == 1) {
                EventTrackSafetyUtils.with(this.q).pageElSn(3268925).impr().track();
            }
            this.ac.setVisibility(0);
            List<String> list = extensionInfo.avatarList;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.V, extensionInfo.guideText);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.W, extensionInfo.goJudgeText);
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= 2) {
                this.X.setVisibility(0);
                this.X.setImages(list);
            } else {
                this.X.removeAllViews();
                this.X.setVisibility(8);
            }
            if (!TextUtils.isEmpty(extensionInfo.picture)) {
                GlideUtils.with(this.p).load(extensionInfo.picture).into(this.Y);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.Y, 0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.Y, 8);
            }
            if (extensionInfo.richText != null && !extensionInfo.richText.isEmpty()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(extensionInfo.richText, LiveChatRichSpan.CONTENT_TYPE_CONTENT);
                if (!TextUtils.isEmpty(str)) {
                    spannableStringBuilder.append((CharSequence) str);
                }
                String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(extensionInfo.richText, "color");
                String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(extensionInfo.richText, "color_content");
                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2)) {
                    try {
                        int length = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) str3);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor(str2)), length, spannableStringBuilder.length(), 33);
                    } catch (Exception e) {
                        PLog.e("OrderExpressMsgHolder", "bind data set color span error, ", e);
                    }
                }
                if (spannableStringBuilder.length() > 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.V, spannableStringBuilder);
                }
            }
            this.ac.setOnClickListener(new View.OnClickListener(this, extensionInfo) { // from class: com.xunmeng.pinduoduo.notificationbox.g.d

                /* renamed from: a  reason: collision with root package name */
                private final b f18487a;
                private final ExtensionInfo b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18487a.P(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18487a = this;
                    this.b = extensionInfo;
                }
            });
        } else {
            this.ac.setVisibility(8);
        }
        final HotAreaInfo hotAreaInfo = this.s.getHotAreaInfo();
        final AgreeRefundInfo agreeRefundHotArea = this.s.getAgreeRefundHotArea();
        if (hotAreaInfo != null && hotAreaInfo.isDisplay()) {
            this.ad.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ae, hotAreaInfo.getButtonDesc());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.af, hotAreaInfo.getButtonName());
            this.ad.setOnClickListener(new View.OnClickListener(this, hotAreaInfo) { // from class: com.xunmeng.pinduoduo.notificationbox.g.o

                /* renamed from: a  reason: collision with root package name */
                private final b f18498a;
                private final HotAreaInfo b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18498a.O(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18498a = this;
                    this.b = hotAreaInfo;
                }
            });
        } else if (agreeRefundHotArea != null) {
            this.ad.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ae, agreeRefundHotArea.getPreferentialTip());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.af, agreeRefundHotArea.getImmediatelySendBackTip());
            this.ad.setOnClickListener(new View.OnClickListener(this, agreeRefundHotArea) { // from class: com.xunmeng.pinduoduo.notificationbox.g.u

                /* renamed from: a  reason: collision with root package name */
                private final b f18504a;
                private final AgreeRefundInfo b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18504a.N(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18504a = this;
                    this.b = agreeRefundHotArea;
                }
            });
        } else {
            this.ad.setVisibility(8);
        }
        ao(this.s.cellActionInfo);
        List<NotificationTemplate> e2 = aVar.e(notificationItem.getFoldBean());
        if (e2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(e2) > 0) {
            ap(e2);
            return;
        }
        u(this.s.template);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.ag, 8);
        this.Z.setVisibility(8);
    }

    public void u(final NotificationTemplate notificationTemplate) {
        if (!com.android.efix.d.c(new Object[]{notificationTemplate}, this, f18485a, false, 10064).f1422a && notificationTemplate != null && this.s != null) {
            findById(R.id.pdd_res_0x7f0904a0).setOnClickListener(new View.OnClickListener(this, notificationTemplate) { // from class: com.xunmeng.pinduoduo.notificationbox.g.f

                /* renamed from: a  reason: collision with root package name */
                private final b f18489a;
                private final NotificationTemplate b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18489a.F(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18489a = this;
                    this.b = notificationTemplate;
                }
            });
            this.itemView.findViewById(R.id.pdd_res_0x7f0904d0).setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.xunmeng.pinduoduo.notificationbox.g.g

                /* renamed from: a  reason: collision with root package name */
                private final b f18490a;

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    return this.f18490a.E(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18490a = this;
                }
            });
            if (this.s.pushEntity != null && this.s.pushEntity.getMsg_group() == 7 && this.s.expressMessageSource != null) {
                this.ab.setVisibility(0);
                if (this.s.getExtensionInfo() == null && ((this.s.getHotAreaInfo() == null || !this.s.getHotAreaInfo().isDisplay()) && this.s.getAgreeRefundHotArea() == null)) {
                    this.ab.setPadding(ScreenUtil.dip2px(0.0f), ScreenUtil.dip2px(0.0f), ScreenUtil.dip2px(0.0f), ScreenUtil.dip2px(12.0f));
                } else {
                    this.ab.setPadding(ScreenUtil.dip2px(0.0f), ScreenUtil.dip2px(0.0f), ScreenUtil.dip2px(0.0f), ScreenUtil.dip2px(8.0f));
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.U, this.s.expressMessageSource);
            } else {
                this.ab.setVisibility(8);
            }
            KeyWord title = notificationTemplate.getTitle();
            KeyWord first = notificationTemplate.getFirst();
            KeyWord remark = notificationTemplate.getRemark();
            KeyWord packageKindName = notificationTemplate.getPackageKindName();
            String c = new com.xunmeng.pinduoduo.chat.api.service.messagebox.b(this.s.pushEntity, 2).c();
            if (!TextUtils.isEmpty(c)) {
                GlideUtils.with(this.o.getContext()).load(c).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).build().into(this.o);
            } else {
                this.o.setImageDrawable(null);
            }
            if (title != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.R, title.getValue());
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.R, null);
            }
            this.R.getPaint().setFakeBoldText(true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (packageKindName != null && !TextUtils.isEmpty(packageKindName.getValue())) {
                spannableStringBuilder.append((CharSequence) packageKindName.getValue());
                try {
                    if (!TextUtils.isEmpty(packageKindName.getColor())) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(packageKindName.getColorInt()), 0, spannableStringBuilder.length(), 33);
                    }
                } catch (Exception e) {
                    PLog.e("OrderExpressMsgHolder", "renderMainTemplate error: ", e);
                }
            }
            if (first != null && !TextUtils.isEmpty(first.getValue())) {
                spannableStringBuilder.append((CharSequence) first.getValue());
                try {
                    int max = Math.max(spannableStringBuilder.length(), 0);
                    if (!TextUtils.isEmpty(first.getColor())) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(first.getColorInt()), max, spannableStringBuilder.length(), 33);
                    }
                } catch (Exception e2) {
                    PLog.e("OrderExpressMsgHolder", "renderMainTemplate error: ", e2);
                }
            }
            if (spannableStringBuilder.length() > 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, spannableStringBuilder);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, null);
            }
            if (remark != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, remark.getValue());
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, null);
            }
            if (notificationTemplate.firstUnread) {
                h(notificationTemplate.unreadCount);
            } else {
                i();
            }
            if (notificationTemplate.hasRead) {
                this.T.setVisibility(8);
            } else {
                this.T.setVisibility(0);
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.T.getLayoutParams();
                Paint.FontMetricsInt fontMetricsInt = this.T.getPaint().getFontMetricsInt();
                if (layoutParams != null) {
                    layoutParams.topMargin = Math.abs(fontMetricsInt.ascent - fontMetricsInt.top);
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.S, DateUtil.getDescriptionTimeFromTimestamp(notificationTemplate.timeStamp, com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()), new com.xunmeng.pinduoduo.notificationbox.utils.d()));
        }
    }

    public void v(k.b bVar, JsonObject jsonObject, final String str) {
        if (com.android.efix.d.c(new Object[]{bVar, jsonObject, str}, this, f18485a, false, 10073).f1422a) {
            return;
        }
        if (bVar != null) {
            ToastUtil.showSafeToast(this.q.getActivity(), ImString.get(R.string.no_network));
        } else if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(jsonObject).g(j.f18493a).g(k.f18494a).c(false))) {
            String str2 = (String) m.b.a(jsonObject).g(l.f18495a).g(m.f18496a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.notificationbox.g.n

                /* renamed from: a  reason: collision with root package name */
                private final String f18497a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    JsonElement jsonElement;
                    jsonElement = ((JsonObject) obj).get(this.f18497a);
                    return jsonElement;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18497a = str;
                }
            }).g(p.f18499a).c(com.pushsdk.a.d);
            if (!TextUtils.isEmpty(str2)) {
                RouterService.getInstance().go(this.p, str2, null);
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(jsonObject).g(q.f18500a).g(r.f18501a).c(false))) {
            ToastUtil.showCustomToast((String) m.b.a(jsonObject).g(s.f18502a).g(t.f18503a).c(com.pushsdk.a.d));
        } else {
            ToastUtil.showCustomToast("当前访问人数过多，请稍后重试");
        }
    }

    public void w(OrderInfo orderInfo, String str) {
        if (com.android.efix.d.c(new Object[]{orderInfo, str}, this, f18485a, false, 10076).f1422a) {
            return;
        }
        BaseFragment baseFragment = this.q;
        if (baseFragment != null && !baseFragment.isAdded()) {
            return;
        }
        JsonObject i = com.xunmeng.pinduoduo.chat.api.foundation.f.i((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(orderInfo.getReceiptInfo()), JsonObject.class), (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(orderInfo.getGoodsInfo()), JsonObject.class));
        i.addProperty("order_sn", str);
        PLog.logI("OrderExpressMsgHolder", "order receive highLayer url:confirm_order.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order/get_config/confirm_ship&lego_type=v8&review_source=1", "0");
        HighLayerData highLayerData = new HighLayerData();
        highLayerData.setUrl("confirm_order.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order/get_config/confirm_ship&lego_type=v8&review_source=1");
        highLayerData.setName("confirm_ship");
        highLayerData.setData(i.toString());
        highLayerData.setBlockLoading(1);
        highLayerData.setDisplayType(0);
        highLayerData.setRenderId(8);
        com.xunmeng.pinduoduo.popup.j.C((Activity) this.p, highLayerData);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean E(View view) {
        View.OnLongClickListener onLongClickListener = this.aj;
        if (onLongClickListener != null) {
            onLongClickListener.onLongClick(this.al);
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(Boolean bool) {
        this.ak.d(this.s);
    }

    public b(BaseFragment baseFragment, View view) {
        super(view);
        this.q = baseFragment;
        this.p = baseFragment.getContext();
        this.al = this.itemView.findViewById(R.id.pdd_res_0x7f0904af);
        this.R = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091883);
        this.b = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f09181b);
        this.o = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090aad);
        this.n = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091adc);
        this.S = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091881);
        this.T = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091d06);
        this.U = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091863);
        this.Z = (RecyclerView) this.itemView.findViewById(R.id.pdd_res_0x7f0912e9);
        this.ac = (ConstraintLayout) this.itemView.findViewById(R.id.pdd_res_0x7f0904ae);
        this.V = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0917ba);
        this.W = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0917c1);
        this.X = (AvatarListLayout) this.itemView.findViewById(R.id.pdd_res_0x7f09016d);
        this.Y = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090a28);
        this.ad = (ConstraintLayout) this.itemView.findViewById(R.id.pdd_res_0x7f090483);
        this.ae = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091ad1);
        this.af = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091ad2);
        this.Z.setLayoutManager(new LinearLayoutManager(view.getContext()));
        an anVar = new an(new com.xunmeng.pinduoduo.notificationbox.f.a(this) { // from class: com.xunmeng.pinduoduo.notificationbox.g.c
            private final b b;

            @Override // com.xunmeng.pinduoduo.notificationbox.f.a
            public void a(Object obj) {
                this.b.Q((Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.aa = anVar;
        this.Z.setAdapter(anVar);
        this.ab = (ConstraintLayout) this.itemView.findViewById(R.id.pdd_res_0x7f090484);
        this.ag = this.itemView.findViewById(R.id.pdd_res_0x7f09045d);
        this.ah = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091768);
        this.ai = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f091769);
        this.am = (ViewStub) this.itemView.findViewById(R.id.pdd_res_0x7f091e73);
        if (Build.VERSION.SDK_INT >= 23) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#0a000000"));
            gradientDrawable.setCornerRadius(ScreenUtil.dip2px(2.0f));
            this.o.setForeground(gradientDrawable);
        }
        this.r = new LinkedList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(EventTrackSafetyUtils.Builder builder, CellActionInfo cellActionInfo, View view) {
        builder.click().track();
        RouterService.getInstance().go(this.p, cellActionInfo.jump_url, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(AgreeRefundInfo agreeRefundInfo, View view) {
        au(agreeRefundInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O(HotAreaInfo hotAreaInfo, View view) {
        av(hotAreaInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P(ExtensionInfo extensionInfo, View view) {
        at(extensionInfo);
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.a.b
    public boolean l() {
        return true;
    }
}
