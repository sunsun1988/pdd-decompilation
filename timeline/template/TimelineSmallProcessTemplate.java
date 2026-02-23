package com.xunmeng.pinduoduo.timeline.template;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.rich.span.j;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.util.al;
import com.xunmeng.pinduoduo.social.common.util.am;
import com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView;
import com.xunmeng.pinduoduo.timeline.extension.utils.ExtensionMeasureUtils;
import com.xunmeng.pinduoduo.timeline.template.TimelineFriendRequestEntity;
import com.xunmeng.pinduoduo.timeline.template.TimelineSmallProcessTemplate;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.LetterNumberListIdProvider;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import com.xunmeng.pinduoduo.widget.CountDownTextView;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TimelineSmallProcessTemplate extends com.xunmeng.pinduoduo.popup.template.app.a implements View.OnClickListener {
    private View clContentArea;
    TimelineSmallProcessEntity entity;
    private ImpressionTracker impressionTracker;
    private d listAdapter;
    private View newCloseView;
    private RecyclerView recyclerView;
    private int templateWidth;
    private TextView tvConfirm;
    private TextAreaTypeView tvSubTitle;
    private TextAreaTypeView tvTitle;
    private View viewDivider;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(String str, JSONObject jSONObject);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    static class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        TextView f24895a;
        TextView b;

        public static b c(ViewGroup viewGroup) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c067b, viewGroup, false));
        }

        public void d(int i) {
            if (this.f24895a != null) {
                if (i >= 10000 && AbTest.isTrue("ab_timeline_enable_coupon_change_text_6650", true)) {
                    this.f24895a.setTextSize(1, 22.0f);
                    ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = ScreenUtil.dip2px(1.0f);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f24895a, SourceReFormat.regularFormatPrice(i));
                TextView textView = this.b;
                if (textView != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_timeline_moment_chat_red_package_send_amount_unit));
                }
            }
        }

        private b(final View view) {
            super(view);
            this.f24895a = (TextView) view.findViewById(R.id.pdd_res_0x7f0917fa);
            this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f0917fc);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0917fb);
            if (textView != null) {
                textView.getPaint().setFakeBoldText(true);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_small_template_cash_coupon));
            }
            final CountDownTextView countDownTextView = (CountDownTextView) view.findViewById(R.id.pdd_res_0x7f090581);
            if (countDownTextView != null) {
                countDownTextView.setCountDownListener(new CountDownListener() { // from class: com.xunmeng.pinduoduo.timeline.template.TimelineSmallProcessTemplate.b.1
                    @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                    public void onFinish() {
                        super.onFinish();
                        countDownTextView.setText(R.string.app_timeline_small_template_coupon_default_des);
                    }

                    @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                    public void onTick(long j, long j2) {
                        super.onTick(j, j2);
                        long j3 = j - j2;
                        PLog.logI("TimelineSmallProcessTemplate", "leftTime is " + j3, "0");
                        countDownTextView.setText(ImString.getString(R.string.app_timeline_small_template_coupon_remain_time, com.xunmeng.pinduoduo.social.common.util.p.c(j3, false, true, true, true)));
                    }
                });
                Calendar calendar = Calendar.getInstance();
                calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), 23, 59, 59);
                countDownTextView.start(calendar.getTime().getTime(), 100L);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091ab8);
            if (textView2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getString((int) R.string.app_timeline_small_template_rec_friend_title));
            }
            View findViewById = view.findViewById(R.id.pdd_res_0x7f09057c);
            if (findViewById != null) {
                findViewById.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(view) { // from class: com.xunmeng.pinduoduo.timeline.template.q
                    private final View b;

                    @Override // com.xunmeng.pinduoduo.social.common.view.q
                    public void a(View view2) {
                        ActivityToastUtil.showActivityToast(x.d(this.b.getContext()), ImString.getString((int) R.string.app_timeline_small_template_coupon_toast));
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = view;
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
            ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a06);
            if (imageView != null) {
                com.xunmeng.pinduoduo.social.common.util.e.a(view.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).load(ImString.getString((int) R.string.app_timeline_small_template_coupon_icon)).into(imageView);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    static class c extends SimpleHolder<TimelineFriendRequestEntity.UserInfo> {

        /* renamed from: a  reason: collision with root package name */
        public final View f24897a;
        public final View b;
        public final ImageView c;
        public final IconSVGView d;
        public final TextView e;
        public final TextView f;
        private final Context i;
        private TimelineSmallProcessEntity j;
        private int k;

        private boolean l() {
            TimelineSmallProcessEntity timelineSmallProcessEntity = this.j;
            if (timelineSmallProcessEntity != null && (timelineSmallProcessEntity.showRedEnvelopeStyle || this.j.showCouponStyle)) {
                return true;
            }
            return false;
        }

        public void h(boolean z) {
            if (z) {
                this.d.setSVG("e735", ScreenUtil.dip2px(20.0f), "#E02E24");
            } else {
                this.d.setSVG("e7e9", ScreenUtil.dip2px(20.0f), "#9C9C9C");
            }
        }

        public c(View view, TimelineSmallProcessEntity timelineSmallProcessEntity, int i) {
            super(view);
            this.i = view.getContext();
            this.k = i;
            this.c = (ImageView) findById(R.id.pdd_res_0x7f0909c6);
            this.d = (IconSVGView) findById(R.id.pdd_res_0x7f090bf0);
            this.e = (TextView) findById(R.id.pdd_res_0x7f0919bc);
            this.f = (TextView) findById(R.id.pdd_res_0x7f091ab1);
            this.f24897a = findById(R.id.pdd_res_0x7f090e2a);
            this.b = findViewById(R.id.pdd_res_0x7f0905d8);
            this.j = timelineSmallProcessEntity;
        }

        public void g(TimelineFriendRequestEntity.UserInfo userInfo, boolean z, boolean z2) {
            super.bindData(userInfo);
            this.itemView.setTag(Integer.valueOf(getAdapterPosition()));
            GlideUtils.with(this.i).placeHolder(R.drawable.pdd_res_0x7f0706b1).error(R.drawable.pdd_res_0x7f0706b1).load(userInfo.getAvatar()).into(this.c);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, userInfo.displayName);
            int i = 0;
            if (userInfo.commonFriendInfo != null && userInfo.commonFriendInfo.getDisplayFriend() != null) {
                User displayFriend = userInfo.commonFriendInfo.getDisplayFriend();
                int dip2px = ScreenUtil.dip2px(20.0f);
                com.xunmeng.pinduoduo.rich.span.j o = new j.a().c(displayFriend.getAvatar()).e(dip2px).d(dip2px).f(ScreenUtil.dip2px(2.0f)).g(ScreenUtil.dip2px(2.0f)).j(true).h(new CircleAvatarTransform(this.itemView.getContext(), ScreenUtil.dip2px(0.5f), 167772160, ScreenUtil.dip2px(1.0f), -1)).o();
                if (userInfo.commonFriendInfo.getDisplayType() != 2 && userInfo.commonFriendInfo.getCommonFriendCnt() > 1) {
                    com.xunmeng.pinduoduo.rich.g.a(ImString.getString(R.string.app_timeline_small_template_rec_friend_reason, displayFriend.getDisplayName())).i(4, 5, this.f, o).q(this.f);
                } else {
                    int dip2px2 = this.k - ScreenUtil.dip2px(128.0f);
                    if (l()) {
                        dip2px2 += ScreenUtil.dip2px(10.0f);
                    }
                    int max = Math.max(0, dip2px2);
                    this.f.setMaxWidth(max);
                    String string = ImString.getString(R.string.app_timeline_small_template_rec_friend_reason_v2, Integer.valueOf(userInfo.commonFriendInfo.getCommonFriendCnt()));
                    float measureTextWidth = ExtensionMeasureUtils.measureTextWidth(this.f.getPaint(), string) + dip2px;
                    float max2 = Math.max(0.0f, max - measureTextWidth);
                    CharSequence ellipsizeWithPointer = ExtensionMeasureUtils.ellipsizeWithPointer(this.f.getPaint(), max2, displayFriend.getDisplayName(), false);
                    PLog.logI("TimelineSmallProcessTemplate", "resetUserNameLayout:extraWidth=" + measureTextWidth + "displayNameMaxWidth=" + max2 + "ellipsizedNameText=" + ((Object) ellipsizeWithPointer), "0");
                    com.xunmeng.pinduoduo.rich.g.a(ImString.getString(R.string.app_timeline_small_template_rec_friend_reason_v3, ellipsizeWithPointer, string)).i(0, 1, this.f, o).q(this.f);
                }
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, userInfo.reason);
            }
            h(userInfo.selected);
            View view = this.b;
            if (z) {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class d extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ITrack {

        /* renamed from: a  reason: collision with root package name */
        public final List<TimelineFriendRequestEntity.UserInfo> f24898a;
        public final ItemFlex b;
        public final TimelineSmallProcessEntity c;
        public final RecyclerView d;
        private boolean k;
        private final View.OnClickListener l;
        private final LayoutInflater m;
        private final String n;
        private final Set<TimelineFriendRequestEntity.UserInfo> o;
        private int p;

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return b.c(viewGroup);
            }
            View inflate = this.m.inflate(R.layout.pdd_res_0x7f0c06cb, viewGroup, false);
            c cVar = new c(inflate, this.c, TimelineSmallProcessTemplate.this.getTemplateWidth());
            inflate.setOnClickListener(this.l);
            return cVar;
        }

        public d(Context context, RecyclerView recyclerView, TimelineSmallProcessEntity timelineSmallProcessEntity) {
            ArrayList arrayList = new ArrayList();
            this.f24898a = arrayList;
            ItemFlex itemFlex = new ItemFlex();
            this.b = itemFlex;
            itemFlex.add(2, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.template.r

                /* renamed from: a  reason: collision with root package name */
                private final TimelineSmallProcessTemplate.d f24910a;

                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return this.f24910a.j();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24910a = this;
                }
            }).add(1, arrayList).build();
            this.l = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.timeline.template.TimelineSmallProcessTemplate.d.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int positionStart;
                    int b;
                    int b2;
                    Object tag = view.getTag();
                    if ((tag instanceof Integer) && (positionStart = d.this.b.getPositionStart(1)) != -1 && (b2 = (b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag)) - positionStart) >= 0 && b2 < com.xunmeng.pinduoduo.aop_defensor.l.u(d.this.f24898a)) {
                        TimelineFriendRequestEntity.UserInfo userInfo = (TimelineFriendRequestEntity.UserInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(d.this.f24898a, b2);
                        userInfo.selected = true ^ userInfo.selected;
                        am.a(TimelineSmallProcessTemplate.this).c("scid", userInfo.scid).e("rec_num", d.this.getItemCount()).e("is_selected", userInfo.selected ? 1 : 0).c("pmkt", userInfo.pmkt).e("contact_permission", d.this.c.contacts_auth ? 1 : 0).e("default_selected_num", d.this.g()).c("list_id", d.this.c.listId).g("window_display_type", d.this.c.smallProcessWindowDisplayType).b(2033393).h().k();
                        RecyclerView.ViewHolder findViewHolderForLayoutPosition = d.this.d.findViewHolderForLayoutPosition(b);
                        if (findViewHolderForLayoutPosition instanceof c) {
                            ((c) findViewHolderForLayoutPosition).h(userInfo.selected);
                        } else {
                            d.this.notifyItemChanged(b);
                        }
                    }
                }
            };
            this.o = new HashSet();
            this.p = 0;
            this.c = timelineSmallProcessEntity;
            this.d = recyclerView;
            this.k = timelineSmallProcessEntity.showCouponStyle;
            this.m = LayoutInflater.from(context);
            LetterNumberListIdProvider letterNumberListIdProvider = new LetterNumberListIdProvider();
            letterNumberListIdProvider.generateListId();
            this.n = letterNumberListIdProvider.getListId();
        }

        public void f(List<TimelineFriendRequestEntity.UserInfo> list) {
            this.f24898a.clear();
            this.f24898a.addAll(list);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i = 0;
            while (V.hasNext()) {
                if (((TimelineFriendRequestEntity.UserInfo) V.next()).selected) {
                    i++;
                }
            }
            this.p = i;
            notifyDataSetChanged();
        }

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public List<Trackable> findTrackables(List<Integer> list) {
            int positionStart;
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
                ArrayList arrayList = new ArrayList();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                    if (getItemViewType(b) == 1 && (positionStart = b - this.b.getPositionStart(1)) >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.f24898a)) {
                        arrayList.add(new e((TimelineFriendRequestEntity.UserInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f24898a, positionStart), this.n));
                    }
                }
                return arrayList;
            }
            return null;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.b.getCount();
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return this.b.getItemViewType(i);
        }

        public List<TimelineFriendRequestEntity.UserInfo> h() {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f24898a);
            while (V.hasNext()) {
                TimelineFriendRequestEntity.UserInfo userInfo = (TimelineFriendRequestEntity.UserInfo) V.next();
                if (userInfo.selected) {
                    arrayList.add(userInfo);
                }
            }
            return arrayList;
        }

        public int i() {
            return this.o.size();
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            boolean z;
            if (viewHolder instanceof c) {
                boolean z2 = true;
                int positionStart = i - this.b.getPositionStart(1);
                if (positionStart >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.f24898a)) {
                    c cVar = (c) viewHolder;
                    TimelineFriendRequestEntity.UserInfo userInfo = (TimelineFriendRequestEntity.UserInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f24898a, positionStart);
                    if (positionStart == com.xunmeng.pinduoduo.aop_defensor.l.u(this.f24898a) - 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (positionStart != 0) {
                        z2 = false;
                    }
                    cVar.g(userInfo, z, z2);
                }
            } else if (viewHolder instanceof b) {
                ((b) viewHolder).d(this.c.getCouponTotalAmount());
            }
        }

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public void track(List<Trackable> list) {
            if (list == null) {
                return;
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof e) {
                    e eVar = (e) trackable;
                    this.o.add((TimelineFriendRequestEntity.UserInfo) eVar.t);
                    if (((TimelineFriendRequestEntity.UserInfo) eVar.t).getFriendStatus() == 5) {
                        am.a(TimelineSmallProcessTemplate.this).c("apply_scid", ((TimelineFriendRequestEntity.UserInfo) eVar.t).scid).b(6373301).i().k();
                    } else {
                        am.a(TimelineSmallProcessTemplate.this).c("scid", ((TimelineFriendRequestEntity.UserInfo) eVar.t).scid).e("rec_num", getItemCount()).e("is_selected", ((TimelineFriendRequestEntity.UserInfo) eVar.t).selected ? 1 : 0).c("pmkt", ((TimelineFriendRequestEntity.UserInfo) eVar.t).pmkt).e("contact_permission", this.c.contacts_auth ? 1 : 0).e("default_selected_num", g()).c("list_id", this.c.listId).g("window_display_type", this.c.smallProcessWindowDisplayType).b(2033393).i().k();
                    }
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public void trackEnd(List list) {
            com.xunmeng.pinduoduo.util.impr.b.a(this, list);
        }

        public int g() {
            return this.p;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ boolean j() {
            return this.k;
        }
    }

    private void grantAndOpenCoupon(final a aVar) {
        String token = this.entity.getToken();
        String couponParams = this.entity.getCouponParams();
        final String couponJumpUrl = this.entity.getCouponJumpUrl();
        if (!TextUtils.isEmpty(token) && !TextUtils.isEmpty(couponParams)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("token", token);
                jSONObject.put("out_id", token);
                jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, 2);
                jSONObject.put("coupon_params", couponParams);
            } catch (JSONException e2) {
                ThrowableExtension.printStackTrace(e2);
            }
            HttpCall.Builder method = HttpCall.get().method("post");
            method.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/social/friend/assist/grant/and/open").params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.template.TimelineSmallProcessTemplate.2
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, JSONObject jSONObject2) {
                    JSONArray optJSONArray;
                    if (jSONObject2 == null) {
                        optJSONArray = null;
                    } else {
                        optJSONArray = jSONObject2.optJSONArray("coupon_info_list");
                    }
                    if (optJSONArray != null) {
                        PLog.logI("TimelineSmallProcessTemplate", "onResponseSuccess couponInfoList is " + optJSONArray, "0");
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("small_process_coupon_info_list", optJSONArray);
                    } catch (JSONException e3) {
                        PLog.logI("TimelineSmallProcessTemplate", "put exception is " + e3, "0");
                    }
                    aVar.a(couponJumpUrl, jSONObject3);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                    super.onErrorWithOriginResponse(i, httpError, str);
                    aVar.a(couponJumpUrl, null);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    super.onFailure(exc);
                    aVar.a(couponJumpUrl, null);
                }
            }).build().execute();
            return;
        }
        aVar.a(couponJumpUrl, null);
    }

    private void imprPopup() {
        JSONObject jSONObject = new JSONObject();
        if (this.entity != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (this.entity.smallProcessWindowDisplayType != null) {
                    jSONObject2.put("small_process_window_display_type", this.entity.smallProcessWindowDisplayType);
                }
                jSONObject.put("extra_data", jSONObject2);
            } catch (JSONException e2) {
                ThrowableExtension.printStackTrace(e2);
            }
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        method.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/social/recommendation/smallprocess/window/exposetime").params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.timeline.template.TimelineSmallProcessTemplate.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, String str) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00075pG", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                super.onErrorWithOriginResponse(i, httpError, str);
                PLog.logE(com.pushsdk.a.d, "\u0005\u00075pJ", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                PLog.logE(com.pushsdk.a.d, "\u0005\u00075pH", "0");
            }
        }).build().execute();
    }

    private void submitSelectedUser() {
        com.xunmeng.pinduoduo.timeline.template.b.a.b(this.entity.getSmallProcessFriendList(), "SMALL_PROCESS_WINDOW", false);
    }

    private void trackConfirmClick(List<TimelineFriendRequestEntity.UserInfo> list) {
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            TimelineFriendRequestEntity.UserInfo userInfo = (TimelineFriendRequestEntity.UserInfo) V.next();
            jSONArray.put(userInfo.scid);
            jSONArray2.put(userInfo.pmkt);
        }
        am.a(this).e("contact_permission", this.entity.contacts_auth ? 1 : 0).e("default_selected_num", this.listAdapter.g()).e("exposed_num", this.listAdapter.i()).e("recommended_num", this.listAdapter.getItemCount()).e("rec_num", this.listAdapter.getItemCount()).e("select_num", com.xunmeng.pinduoduo.aop_defensor.l.u(list)).d("scid_list", jSONArray).c("pmkt_list", jSONArray2.toString()).c("list_id", this.entity.listId).g("window_display_type", this.entity.smallProcessWindowDisplayType).b(2028237).h().k();
    }

    public int getTemplateWidth() {
        if (this.templateWidth == 0) {
            this.templateWidth = (int) (ScreenUtil.getDisplayWidth(getHostActivity()) * 0.85f);
        }
        return this.templateWidth;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onClick$0$TimelineSmallProcessTemplate(String str, JSONObject jSONObject) {
        PLog.logI("TimelineSmallProcessTemplate", "grantAndOpenCoupon param is " + jSONObject, "0");
        if (jSONObject != null) {
            str = com.xunmeng.pinduoduo.aop_defensor.r.a(str).buildUpon().appendQueryParameter("_lego_data_model", jSONObject.toString()).toString();
        }
        ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_small_template_coupon_new_click_btn_toast));
        dismissAndForward(str);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.newCloseView) {
            trackClosedClick();
            dismiss();
        } else if (view == this.tvConfirm) {
            List<TimelineFriendRequestEntity.UserInfo> h = this.listAdapter.h();
            if (h.isEmpty()) {
                ActivityToastUtil.showActivityToast(getHostActivity(), ImString.get(R.string.app_timeline_select_you_want_add_friend));
                return;
            }
            trackConfirmClick(h);
            if (this.entity.showCouponStyle && !TextUtils.isEmpty(this.entity.getCouponJumpUrl())) {
                grantAndOpenCoupon(new a(this) { // from class: com.xunmeng.pinduoduo.timeline.template.p
                    private final TimelineSmallProcessTemplate b;

                    @Override // com.xunmeng.pinduoduo.timeline.template.TimelineSmallProcessTemplate.a
                    public void a(String str, JSONObject jSONObject) {
                        this.b.lambda$onClick$0$TimelineSmallProcessTemplate(str, jSONObject);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            } else {
                dismiss(true);
                ActivityToastUtil.showActivityToast(getHostActivity(), ImString.get(R.string.app_timeline_small_process_new_add_friend_success));
            }
            submitSelectedUser();
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    protected View onCreateView(ViewGroup viewGroup) {
        this.entity = (TimelineSmallProcessEntity) this.dataEntity;
        View inflate = LayoutInflater.from(this.hostActivity).inflate(R.layout.pdd_res_0x7f0c06cc, viewGroup, false);
        am.a(this).e("contact_permission", this.entity.contacts_auth ? 1 : 0).e("rec_num", com.xunmeng.pinduoduo.aop_defensor.l.u(this.entity.getSmallProcessFriendList())).g("window_display_type", this.entity.smallProcessWindowDisplayType).b(2028196).i().k();
        imprPopup();
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void onDestroy() {
        ImpressionTracker impressionTracker = this.impressionTracker;
        if (impressionTracker != null) {
            impressionTracker.stopTracking();
        }
        super.onDestroy();
    }

    public TimelineSmallProcessTemplate(PopupEntity popupEntity) {
        super(popupEntity);
        this.templateWidth = 0;
    }

    private void initViews(View view) {
        View findViewById = view.findViewById(R.id.pdd_res_0x7f09053b);
        this.clContentArea = findViewById;
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        layoutParams.width = getTemplateWidth();
        this.clContentArea.setLayoutParams(layoutParams);
        this.newCloseView = view.findViewById(R.id.pdd_res_0x7f090032);
        this.tvTitle = (TextAreaTypeView) view.findViewById(R.id.tv_title);
        this.tvSubTitle = (TextAreaTypeView) view.findViewById(R.id.pdd_res_0x7f091bbe);
        this.tvConfirm = (TextView) view.findViewById(R.id.pdd_res_0x7f0917df);
        this.recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091327);
        this.newCloseView.setOnClickListener(this);
        al.a(this.hostActivity).r().q(this.tvConfirm);
        this.tvConfirm.setOnClickListener(this);
        if (!TextUtils.isEmpty(this.entity.btn_text)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvConfirm, this.entity.btn_text);
        }
        if (this.entity.hasNewTitle()) {
            UniversalDetailConDef universalDetailConDef = new UniversalDetailConDef();
            universalDetailConDef.setType("text_area");
            universalDetailConDef.setContent(this.entity.getTitleNew());
            this.tvTitle.getTextViewRender().c(universalDetailConDef).i(17).j();
            this.tvTitle.setVisibility(0);
        } else if (!TextUtils.isEmpty(this.entity.title)) {
            this.tvTitle.getPaint().setFakeBoldText(true);
            this.tvTitle.setText(this.entity.title);
            this.tvTitle.setVisibility(0);
        } else {
            this.tvTitle.setVisibility(8);
        }
        UniversalDetailConDef universalDetailConDef2 = new UniversalDetailConDef();
        universalDetailConDef2.setType("text_area");
        universalDetailConDef2.setContent(this.entity.sub_title_new);
        if (this.entity.hasUniversalTemplateSubTitle()) {
            this.tvSubTitle.getTextViewRender().c(universalDetailConDef2).i(17).j();
        } else {
            this.tvSubTitle.setText(this.entity.sub_title);
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getHostActivity()));
            d dVar = new d(this.hostActivity, this.recyclerView, this.entity);
            this.listAdapter = dVar;
            this.recyclerView.setAdapter(dVar);
            this.listAdapter.f(this.entity.getSmallProcessFriendList());
            RecyclerView recyclerView2 = this.recyclerView;
            d dVar2 = this.listAdapter;
            ImpressionTracker impressionTracker = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView2, dVar2, dVar2));
            this.impressionTracker = impressionTracker;
            impressionTracker.startTracking();
        }
    }

    private void trackClosedClick() {
        am h = am.a(this).e("contact_permission", this.entity.contacts_auth ? 1 : 0).f("list_id", this.entity.listId).b(2028236).g("window_display_type", this.entity.smallProcessWindowDisplayType).h();
        d dVar = this.listAdapter;
        if (dVar != null) {
            h.e("default_selected_num", dVar.g());
            h.e("rec_num", this.listAdapter.getItemCount());
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.listAdapter.h());
            while (V.hasNext()) {
                TimelineFriendRequestEntity.UserInfo userInfo = (TimelineFriendRequestEntity.UserInfo) V.next();
                jSONArray.put(userInfo.scid);
                jSONArray2.put(userInfo.pmkt);
            }
            h.d("scid_list", jSONArray);
            h.d("pmkt_list", jSONArray2);
        }
        h.k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    public void onViewCreated(View view) {
        super.onViewCreated(view);
        initViews(view);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    static class e extends Trackable<TimelineFriendRequestEntity.UserInfo> {
        public e(TimelineFriendRequestEntity.UserInfo userInfo, String str) {
            super(userInfo, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public Class<? extends com.xunmeng.pinduoduo.interfaces.n> getSupportDataEntityClazz() {
        return TimelineSmallProcessEntity.class;
    }
}
