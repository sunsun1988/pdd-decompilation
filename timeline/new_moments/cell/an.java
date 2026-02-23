package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.BirthInfo;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.entity.MomentBirthdayResponse;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.utils.ExtensionMeasureUtils;
import com.xunmeng.pinduoduo.timeline.new_moments.cell.an;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.view.b.h;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class an extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.ba> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23900a;
    private final ImageView m;
    private final TextView n;
    private final TextView o;
    private final a p;
    private final b q;
    private Moment r;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a implements com.xunmeng.pinduoduo.social.common.view.q {
        public static com.android.efix.a b;
        private Moment g;
        private final ViewStub h;
        private boolean i;
        private View j;
        private TextView k;
        private com.xunmeng.pinduoduo.chat.api.foundation.c<String> m;
        private LinearLayout n;
        private int o;
        private boolean p;
        private List<FlexibleTextView> l = new ArrayList();
        private int q = ScreenUtil.dip2px(83.0f);

        private void r() {
            if (com.android.efix.d.c(new Object[0], this, b, false, 23566).f1422a) {
                return;
            }
            View inflate = this.h.inflate();
            this.j = inflate.findViewById(R.id.pdd_res_0x7f090dda);
            this.k = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091758);
            this.n = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090ddb);
            FlexibleTextView flexibleTextView = (FlexibleTextView) inflate.findViewById(R.id.pdd_res_0x7f091759);
            FlexibleTextView flexibleTextView2 = (FlexibleTextView) inflate.findViewById(R.id.pdd_res_0x7f09175b);
            FlexibleTextView flexibleTextView3 = (FlexibleTextView) inflate.findViewById(R.id.pdd_res_0x7f09175a);
            flexibleTextView.setOnClickListener(this);
            flexibleTextView2.setOnClickListener(this);
            flexibleTextView3.setOnClickListener(this);
            this.l.add(flexibleTextView);
            this.l.add(flexibleTextView2);
            this.l.add(flexibleTextView3);
            int displayWidth = ScreenUtil.getDisplayWidth(this.j.getContext());
            this.p = displayWidth < ScreenUtil.dip2px(375.0f);
            int dip2px = displayWidth - ScreenUtil.dip2px(74.0f);
            String string = ImString.getString((int) R.string.app_timeline_birthday_bless_hint_female);
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(ScreenUtil.dip2px(14.0f));
            float measureTextWidth = ExtensionMeasureUtils.measureTextWidth(textPaint, string);
            PLog.logI("TrendsBirthdayCell", "screenWidth=" + displayWidth + ",hintStrWidth=" + measureTextWidth, "0");
            int i = (int) (((float) dip2px) - measureTextWidth);
            this.o = i;
            PLog.logI("TrendsBirthdayCell", "birthday bless isSmall=" + this.p + ",remainAreaWidth=" + i, "0");
        }

        public void c(Moment moment) {
            boolean z;
            String string;
            if (com.android.efix.d.c(new Object[]{moment}, this, b, false, 23567).f1422a) {
                return;
            }
            this.g = moment;
            if (!this.i) {
                this.i = true;
                r();
            }
            if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getUser()).h(as.f23904a).j(0)) == 1) {
                z = true;
            } else {
                z = false;
            }
            TextView textView = this.k;
            if (z) {
                string = ImString.getString((int) R.string.app_timeline_birthday_bless_hint_male);
            } else {
                string = ImString.getString((int) R.string.app_timeline_birthday_bless_hint_female);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, string);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.l);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.aop_defensor.l.T((View) V.next(), 8);
            }
            BirthInfo birthInfo = moment.getBirthInfo();
            if (birthInfo != null) {
                List<BirthInfo.QuickBlessInfo> quickBlessList = birthInfo.getQuickBlessList();
                CollectionUtils.removeNull(quickBlessList);
                int min = Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(quickBlessList), com.xunmeng.pinduoduo.aop_defensor.l.u(this.l));
                int i = this.o;
                if (this.p) {
                    i = this.q;
                } else if (min > 1) {
                    i = (int) (((i - ScreenUtil.dip2px((min - 1) * 8.0f)) * 1.0f) / min);
                }
                for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(quickBlessList) && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.l); i2++) {
                    BirthInfo.QuickBlessInfo quickBlessInfo = (BirthInfo.QuickBlessInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(quickBlessList, i2);
                    FlexibleTextView flexibleTextView = (FlexibleTextView) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, i2);
                    ViewGroup.LayoutParams layoutParams = flexibleTextView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = i;
                    }
                    flexibleTextView.setLayoutParams(layoutParams);
                    flexibleTextView.setVisibility(0);
                    com.xunmeng.pinduoduo.rich.g.a(quickBlessInfo.getEmoji() + quickBlessInfo.getText()).a(com.xunmeng.pinduoduo.rich.d.m().q(18).p(2.0f)).q(flexibleTextView);
                }
                if (!birthInfo.isBlessImpr()) {
                    birthInfo.setBlessImpr(true);
                    com.xunmeng.pinduoduo.social.common.util.h.a(this.k.getContext(), moment).pageElSn(7984275).impr().track();
                }
            }
        }

        public void d() {
            if (!com.android.efix.d.c(new Object[0], this, b, false, 23582).f1422a && this.i) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.j, 8);
            }
        }

        @Override // com.xunmeng.pinduoduo.social.common.view.q
        public long getFastClickInterval() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23590);
            if (c.f1422a) {
                return ((Long) c.b).longValue();
            }
            return com.xunmeng.pinduoduo.social.common.view.r.b(this);
        }

        @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
        public void onClick(View view) {
            if (com.android.efix.d.c(new Object[]{view}, this, b, false, 23587).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
        }

        @Override // com.xunmeng.pinduoduo.social.common.view.q
        public void a(final View view) {
            final Moment moment;
            BirthInfo.QuickBlessInfo quickBlessInfo;
            int i = 0;
            if (com.android.efix.d.c(new Object[]{view}, this, b, false, 23585).f1422a) {
                return;
            }
            int id = view.getId();
            if ((id == R.id.pdd_res_0x7f091759 || id == R.id.pdd_res_0x7f09175b || id == R.id.pdd_res_0x7f09175a) && (moment = this.g) != null) {
                com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.g).pageElSn(7984275).click().track();
                String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getUser()).h(at.f23905a).j(com.pushsdk.a.d);
                final BirthInfo birthInfo = moment.getBirthInfo();
                if (id == R.id.pdd_res_0x7f09175b) {
                    i = 1;
                } else if (id == R.id.pdd_res_0x7f09175a) {
                    i = 2;
                }
                final String broadcastSn = moment.getBroadcastSn();
                PLog.logI("TrendsBirthdayCell", "birthday bless click index=" + i + ",broadcastSn=" + broadcastSn, "0");
                if (!TextUtils.isEmpty(str) && birthInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.u(birthInfo.getQuickBlessList()) > i && (quickBlessInfo = (BirthInfo.QuickBlessInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(birthInfo.getQuickBlessList(), i)) != null) {
                    TimelineInternalService timelineInternalService = (TimelineInternalService) Router.build("app_route_timeline_internal_service").getModuleService(TimelineInternalService.class);
                    final ConversationInfo conversationInfo = new ConversationInfo();
                    conversationInfo.setType(1);
                    conversationInfo.setSubType(100);
                    conversationInfo.setContent(ImString.getString((int) R.string.app_timeline_birthday_bless_you) + quickBlessInfo.getEmoji() + quickBlessInfo.getText());
                    timelineInternalService.blessBirthday(view.getContext(), str, conversationInfo, birthInfo.getBirthdayZeroSeconds(), new ModuleServiceCallback(this, broadcastSn, view, birthInfo, conversationInfo, moment) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.au

                        /* renamed from: a  reason: collision with root package name */
                        private final an.a f23906a;
                        private final String b;
                        private final View c;
                        private final BirthInfo d;
                        private final ConversationInfo e;
                        private final Moment f;

                        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                        public void onAction(Object obj) {
                            this.f23906a.f(this.b, this.c, this.d, this.e, this.f, (MomentBirthdayResponse) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f23906a = this;
                            this.b = broadcastSn;
                            this.c = view;
                            this.d = birthInfo;
                            this.e = conversationInfo;
                            this.f = moment;
                        }

                        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                        public void onError(int i2, String str2) {
                            com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str2);
                        }

                        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                        public void onError(int i2, String str2, String str3) {
                            com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str2, str3);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(String str, View view, BirthInfo birthInfo, ConversationInfo conversationInfo, Moment moment, MomentBirthdayResponse momentBirthdayResponse) {
            ConversationInfo conversationInfo2;
            BaseActivity baseActivity = null;
            if (momentBirthdayResponse != null) {
                PLog.logI("TrendsBirthdayCell", "birthday bless success isBupBless=" + momentBirthdayResponse.isDupBless() + ",broadcastSn=" + str, "0");
                if (momentBirthdayResponse.isDupBless()) {
                    if (view.getContext() instanceof BaseActivity) {
                        baseActivity = (BaseActivity) view.getContext();
                    }
                    ActivityToastUtil.showActivityToast(baseActivity, ImString.getString((int) R.string.app_timeline_birthday_bless_dup));
                } else {
                    if (view.getContext() instanceof BaseActivity) {
                        baseActivity = (BaseActivity) view.getContext();
                    }
                    ActivityToastUtil.showActivityToast(baseActivity, ImString.getString((int) R.string.app_timeline_birthday_bless_success));
                }
                if (!birthInfo.getQuickBlessList().isEmpty()) {
                    String content = conversationInfo.getContent();
                    List<ConversationInfo> conversationInfo3 = momentBirthdayResponse.getConversationInfo();
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(conversationInfo3) > 0 && (conversationInfo2 = (ConversationInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(conversationInfo3, 0)) != null) {
                        content = conversationInfo2.getContent();
                    }
                    com.xunmeng.pinduoduo.social.common.comment.x.d(com.xunmeng.pinduoduo.social.common.comment.aa.b(moment, null, content, null, 1, 73));
                }
                birthInfo.setQuickBlessList(new ArrayList(0));
                com.xunmeng.pinduoduo.chat.api.foundation.c<String> cVar = this.m;
                if (cVar != null) {
                    cVar.accept(moment.getBroadcastSn());
                    return;
                }
                return;
            }
            PLog.logI("TrendsBirthdayCell", "birthday bless fail,broadcastSn=" + str, "0");
            if (view.getContext() instanceof BaseActivity) {
                baseActivity = (BaseActivity) view.getContext();
            }
            ActivityToastUtil.showActivityToast(baseActivity, ImString.getString((int) R.string.app_timeline_popup_praise_forward_failed_network_error));
        }

        public a(View view) {
            this.h = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e6a);
        }

        public void e(com.xunmeng.pinduoduo.chat.api.foundation.c<String> cVar) {
            this.m = cVar;
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.ba baVar) {
        BirthInfo birthInfo;
        String str;
        if (com.android.efix.d.c(new Object[]{baVar}, this, f23900a, false, 23561).f1422a) {
            return;
        }
        Moment moment = baVar.f22316a;
        this.r = moment;
        if (moment == null || (birthInfo = moment.getBirthInfo()) == null) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(ImString.getString((int) R.string.app_timeline_birthday_bg)).centerCrop().imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).into(this.m);
        long birthdayZeroSeconds = birthInfo.getBirthdayZeroSeconds();
        if (birthdayZeroSeconds > 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(birthdayZeroSeconds * 1000);
            str = ImString.getString(R.string.app_timeline_birthday_date_str, Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
        } else {
            str = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, ImString.getString(R.string.app_timeline_birthday_date, str));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, ImString.getString((int) R.string.app_timeline_birthday_bless));
        if (com.xunmeng.pinduoduo.timeline.extension.b.b.a(this.r.getMomentScid())) {
            this.p.d();
            this.q.d();
            return;
        }
        if (!birthInfo.getQuickBlessList().isEmpty()) {
            this.p.c(this.r);
        } else {
            this.p.d();
        }
        if (birthInfo.isGuideSetSelfBirthday()) {
            this.q.c(this.r);
        } else {
            this.q.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b implements com.xunmeng.pinduoduo.social.common.view.q {
        public static com.android.efix.a b;
        private Moment i;
        private final ViewStub j;
        private boolean k;
        private View l;
        private FlexibleTextView m;
        private com.xunmeng.pinduoduo.chat.api.foundation.c<String> n;

        private void o() {
            if (com.android.efix.d.c(new Object[0], this, b, false, 23568).f1422a) {
                return;
            }
            View inflate = this.j.inflate();
            this.l = inflate.findViewById(R.id.pdd_res_0x7f090ddc);
            this.m = (FlexibleTextView) inflate.findViewById(R.id.pdd_res_0x7f09175c);
            this.l.setOnClickListener(this);
        }

        @Override // com.xunmeng.pinduoduo.social.common.view.q
        public void a(final View view) {
            final Moment moment;
            if (!com.android.efix.d.c(new Object[]{view}, this, b, false, 23597).f1422a && view.getId() == R.id.pdd_res_0x7f090ddc && (moment = this.i) != null) {
                com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.i).pageElSn(7984274).click().track();
                final String broadcastSn = moment.getBroadcastSn();
                PLog.logI("TrendsBirthdayCell", "timepicker birthday click broadcastSn=" + broadcastSn, "0");
                com.xunmeng.pinduoduo.timeline.view.b.h.c(view.getContext(), new h.b(this, broadcastSn, view, moment) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.av
                    private final an.b b;
                    private final String c;
                    private final View d;
                    private final Moment e;

                    @Override // com.xunmeng.pinduoduo.timeline.view.b.h.b
                    public void a(Date date, View view2) {
                        this.b.f(this.c, this.d, this.e, date, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = broadcastSn;
                        this.d = view;
                        this.e = moment;
                    }
                });
            }
        }

        public void c(Moment moment) {
            if (com.android.efix.d.c(new Object[]{moment}, this, b, false, 23580).f1422a) {
                return;
            }
            this.i = moment;
            if (!this.k) {
                this.k = true;
                o();
            }
            BirthInfo birthInfo = moment.getBirthInfo();
            if (birthInfo != null && birthInfo.isGuideSetSelfBirthday()) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.l, 0);
                this.m.setText(ImString.getString((int) R.string.app_timeline_birthday_setup_mine));
                if (!birthInfo.isTailImpr()) {
                    birthInfo.setTailImpr(true);
                    com.xunmeng.pinduoduo.social.common.util.h.a(this.l.getContext(), moment).pageElSn(7984274).impr().track();
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.l, 8);
        }

        public void d() {
            if (!com.android.efix.d.c(new Object[0], this, b, false, 23592).f1422a && this.k) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.l, 8);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(long j, String str, View view, Moment moment, JSONObject jSONObject) {
            if (jSONObject != null) {
                PLog.logI("TrendsBirthdayCell", "timepicker birthdaySec=" + j + ",update success broadcastSn=" + str, "0");
                ActivityToastUtil.showActivityToast(view.getContext() instanceof BaseActivity ? (BaseActivity) view.getContext() : null, ImString.getString((int) R.string.app_timeline_birthday_update_success));
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(ax.f23908a).f(ay.b);
                com.xunmeng.pinduoduo.chat.api.foundation.c<String> cVar = this.n;
                if (cVar != null) {
                    cVar.accept(moment.getBroadcastSn());
                    return;
                }
                return;
            }
            PLog.logI("TrendsBirthdayCell", "timepicker birthdaySec=" + j + ",update fail broadcastSn=" + str, "0");
            ActivityToastUtil.showActivityToast(view.getContext() instanceof BaseActivity ? (BaseActivity) view.getContext() : null, ImString.getString((int) R.string.app_timeline_popup_praise_forward_failed_network_error));
        }

        @Override // com.xunmeng.pinduoduo.social.common.view.q
        public long getFastClickInterval() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23618);
            if (c.f1422a) {
                return ((Long) c.b).longValue();
            }
            return com.xunmeng.pinduoduo.social.common.view.r.b(this);
        }

        @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
        public void onClick(View view) {
            if (com.android.efix.d.c(new Object[]{view}, this, b, false, 23603).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
        }

        public b(View view) {
            this.j = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e6b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(final String str, final View view, final Moment moment, Date date, View view2) {
            final long time = date.getTime() / 1000;
            PLog.logI("TrendsBirthdayCell", "timepicker birthdaySec=" + time + ",broadcastSn=" + str, "0");
            ((TimelineInternalService) Router.build("app_route_timeline_internal_service").getModuleService(TimelineInternalService.class)).updateBirthday(view.getContext(), time, new ModuleServiceCallback(this, time, str, view, moment) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.aw

                /* renamed from: a  reason: collision with root package name */
                private final an.b f23907a;
                private final long b;
                private final String c;
                private final View d;
                private final Moment e;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f23907a.g(this.b, this.c, this.d, this.e, (JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23907a = this;
                    this.b = time;
                    this.c = str;
                    this.d = view;
                    this.e = moment;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str2);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str2, String str3) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str2, str3);
                }
            });
        }

        public void e(com.xunmeng.pinduoduo.chat.api.foundation.c<String> cVar) {
            this.n = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(String str) {
        com.xunmeng.pinduoduo.social.common.g.b E;
        if (this.r != null && !TextUtils.isEmpty(str) && (E = E()) != null) {
            E.j(137, aq.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(String str) {
        com.xunmeng.pinduoduo.social.common.g.b E;
        if (this.r != null && !TextUtils.isEmpty(str) && (E = E()) != null) {
            E.K_(str);
        }
    }

    public an(View view) {
        super(view);
        this.m = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909f8);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091757);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f09175d);
        a aVar = new a(view);
        this.p = aVar;
        aVar.e(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ao

            /* renamed from: a  reason: collision with root package name */
            private final an f23901a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f23901a.l((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23901a = this;
            }
        });
        b bVar = new b(view);
        this.q = bVar;
        bVar.e(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ap

            /* renamed from: a  reason: collision with root package name */
            private final an f23902a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f23902a.g((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23902a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(Moment moment) {
        BirthInfo birthInfo = (BirthInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(ar.f23903a).j(null);
        if (birthInfo != null) {
            birthInfo.setGuideSetSelfBirthday(false);
        }
    }
}
