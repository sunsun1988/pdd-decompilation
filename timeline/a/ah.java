package com.xunmeng.pinduoduo.timeline.a;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.a.ax;
import com.xunmeng.pinduoduo.timeline.b.bo;
import com.xunmeng.pinduoduo.timeline.entity.UserNameResponse;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ah extends com.xunmeng.pinduoduo.widget.j implements com.xunmeng.pinduoduo.social.common.view.q {
    public String b;
    public Activity d;
    private Moment k;
    private int l;
    private User q;
    private Moment.Goods r;
    private Boolean s;
    private TextView t;
    private TextView u;
    private TextView v;
    private TextView w;
    private TimelineInternalService x;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void h(View view) {
        String str;
        if (!com.xunmeng.pinduoduo.util.x.a(this.d)) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091796) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000758D\u0005\u0007%s\u0005\u0007%s", "0", this.b, this.q.getAvatar());
            String str2 = null;
            Moment.Goods goods = this.r;
            if (goods != null) {
                str2 = goods.getGoodsId();
            }
            com.xunmeng.pinduoduo.timeline.b.ar.k(this.d, this.b, this.q.getAvatar(), this.q.getDisplayName(), false, str2);
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(2299968).click().track();
        } else if (id == R.id.pdd_res_0x7f091adf) {
            e();
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(2299969).click().track();
        } else if (id == R.id.pdd_res_0x7f091909) {
            AlertDialogHelper.Builder build = AlertDialogHelper.build(view.getContext());
            Object[] objArr = new Object[1];
            if (this.l == 1) {
                str = ImString.get(R.string.app_timeline_male);
            } else {
                str = ImString.get(R.string.app_timeline_female);
            }
            objArr[0] = str;
            build.content(ImString.getString(R.string.app_timeline_user_chat_delete_confirm, objArr)).showCloseBtn(true).cancel().confirm().onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.am

                /* renamed from: a  reason: collision with root package name */
                private final ah f22885a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f22885a.g(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22885a = this;
                }
            }).show();
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(2299970).click().track();
        } else if (id == R.id.pdd_res_0x7f091ba9) {
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(4628955).append("button_status", (Object) this.s).click().track();
            z(this.q, com.xunmeng.pinduoduo.aop_defensor.p.g(this.s));
        }
    }

    private void z(User user, final boolean z) {
        Object obj;
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setScid(user.getScid());
        friendInfo.setDisplayName(user.getDisplayName());
        friendInfo.setGender(user.getGender());
        friendInfo.setAvatar(user.getAvatar());
        Activity activity = this.d;
        if (activity instanceof BaseActivity) {
            obj = ((BaseActivity) activity).requestTag();
        } else {
            obj = null;
        }
        com.xunmeng.pinduoduo.social.common.star_friend.d.e(obj, !z, friendInfo, new com.xunmeng.pinduoduo.social.common.service.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.a.ah.1
            @Override // com.xunmeng.pinduoduo.social.common.service.a
            public void a(int i, JSONObject jSONObject) {
                int i2;
                if (!com.xunmeng.pinduoduo.util.x.a(ah.this.d)) {
                    return;
                }
                Activity activity2 = ah.this.d;
                if (z) {
                    i2 = R.string.app_timeline_star_friends_close_and_setting_closed;
                } else {
                    i2 = R.string.app_timeline_star_friends_add_friends_setting_closed;
                }
                ActivityToastUtil.showActivityToast(activity2, i2);
            }

            @Override // com.xunmeng.pinduoduo.social.common.service.a
            public void b(String str) {
                if (!com.xunmeng.pinduoduo.util.x.a(ah.this.d)) {
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    bo.b();
                } else {
                    ActivityToastUtil.showActivityToast(ah.this.d, str);
                }
            }
        });
    }

    public void e() {
        User user = this.q;
        if (user == null) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000758L\u0005\u0007%s", "0", user.getDisplayName());
        com.xunmeng.pinduoduo.timeline.b.ai.h(this.d, this.q, new ax.a() { // from class: com.xunmeng.pinduoduo.timeline.a.ah.2
            @Override // com.xunmeng.pinduoduo.timeline.a.ax.a
            public void b(UserNameResponse userNameResponse) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_setting_succeed));
                com.xunmeng.pinduoduo.timeline.b.aw.g(ah.this.b, userNameResponse);
            }

            @Override // com.xunmeng.pinduoduo.timeline.a.ax.a
            public void d() {
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_settings_remark_name_failed));
            }

            @Override // com.xunmeng.pinduoduo.timeline.a.ax.a
            public void c() {
            }
        });
    }

    public void f(final String str) {
        Object obj;
        Activity activity = this.d;
        if (activity instanceof BaseActivity) {
            obj = ((BaseActivity) activity).requestTag();
        } else {
            obj = null;
        }
        this.x.setTimeLineSettingStatus(obj, str, 1, 2, new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.a.ah.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                Message0 message0 = new Message0("im_change_profile_setting");
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("scid", str);
                    jSONObject2.put("type", jSONObject.optInt("type"));
                    jSONObject2.put("status", jSONObject.optInt("status"));
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                message0.payload = jSONObject2;
                MessageCenter.getInstance().send(message0);
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_setting_succeed));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_settings_failed));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_settings_failed));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        if (!com.xunmeng.pinduoduo.util.a.d(this.d)) {
            f(this.b);
        }
    }

    public ah(Context context, Moment moment) {
        super(context, R.layout.pdd_res_0x7f0c06b8);
        int i;
        String str;
        String str2;
        String str3;
        boolean z;
        int i2;
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.PopupDialog");
        this.k = moment;
        User user = moment.getUser();
        this.q = user;
        boolean z2 = false;
        if (user != null) {
            i = user.getGender();
        } else {
            i = 0;
        }
        this.l = i;
        User user2 = this.q;
        if (user2 != null) {
            str = user2.getScid();
        } else {
            str = com.pushsdk.a.d;
        }
        this.b = str;
        this.r = moment.getGoods();
        this.x = new TimelineInternalServiceImpl();
        this.d = com.xunmeng.pinduoduo.social.common.util.au.a(context);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f091a9f);
        long timestamp = moment.getTimestamp();
        if (timestamp > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString(R.string.app_timeline_moment_publish_timestamp_desc, DateUtil.dateToString(new Date(DateUtil.getMills(timestamp)), "yyyy.MM.dd HH:mm")));
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        this.t = (TextView) findViewById(R.id.pdd_res_0x7f091796);
        this.u = (TextView) findViewById(R.id.pdd_res_0x7f091adf);
        this.v = (TextView) findViewById(R.id.pdd_res_0x7f091909);
        this.w = (TextView) findViewById(R.id.pdd_res_0x7f091ba9);
        this.t.setOnClickListener(this);
        this.u.setOnClickListener(this);
        this.v.setOnClickListener(this);
        this.w.setOnClickListener(this);
        TextView textView2 = this.t;
        Object[] objArr = new Object[1];
        if (this.l == 1) {
            str2 = ImString.get(R.string.app_timeline_male);
        } else {
            str2 = ImString.get(R.string.app_timeline_female);
        }
        objArr[0] = str2;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getString(R.string.app_timeline_user_chat_title, objArr));
        TextView textView3 = this.v;
        Object[] objArr2 = new Object[1];
        if (this.l == 1) {
            str3 = ImString.get(R.string.app_timeline_male);
        } else {
            str3 = ImString.get(R.string.app_timeline_female);
        }
        objArr2[0] = str3;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, ImString.getString(R.string.app_timeline_popup_ignore_moments, objArr2));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.u, ImString.get(R.string.app_timeline_remark_setting));
        if (moment.getSubscribeFriendInfo() != null) {
            z = true;
        } else {
            z = false;
        }
        this.w.setVisibility(z ? 0 : 8);
        if (z) {
            if (moment.getSubscribeFriendInfo() != null && moment.getSubscribeFriendInfo().isSubscribeFriend()) {
                z2 = true;
            }
            Boolean valueOf = Boolean.valueOf(z2);
            this.s = valueOf;
            TextView textView4 = this.w;
            if (com.xunmeng.pinduoduo.aop_defensor.p.g(valueOf)) {
                i2 = R.string.app_timeline_moment_star_friend_remove_label;
            } else {
                i2 = R.string.app_timeline_moment_star_friend_add_label;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView4, ImString.getString(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.j
    public void a(Context context, int i) {
        super.a(context, i);
        setCanceledOnTouchOutside(true);
        this.o = findViewById(R.id.pdd_res_0x7f090f59);
        this.o.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.ai

            /* renamed from: a  reason: collision with root package name */
            private final ah f22881a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22881a.j(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22881a = this;
            }
        });
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f091783);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_timeline_share_cancel));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.aj

            /* renamed from: a  reason: collision with root package name */
            private final ah f22882a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22882a.i(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22882a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(final View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091796) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "RecFeedNormalMomentActionDialog#onRealClick", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.a.ak

                /* renamed from: a  reason: collision with root package name */
                private final ah f22883a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22883a.dismiss();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22883a = this;
                }
            }, 300L);
            h(view);
        } else if (id != R.id.pdd_res_0x7f091adf && id != R.id.pdd_res_0x7f091909) {
            dismiss();
            h(view);
        } else {
            dismiss();
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "RecFeedNormalMomentActionDialog#onRealClick", new Runnable(this, view) { // from class: com.xunmeng.pinduoduo.timeline.a.al

                /* renamed from: a  reason: collision with root package name */
                private final ah f22884a;
                private final View b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22884a.h(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22884a = this;
                    this.b = view;
                }
            }, 220L);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BarUtils.m(getWindow());
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.8f;
            }
            window.setGravity(80);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        dismiss();
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }
}
