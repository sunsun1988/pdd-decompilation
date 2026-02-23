package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.app.Activity;
import android.support.constraint.ConstraintLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.amui.clip.impl.ClipConstraintLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.view.a.a;
import com.xunmeng.pinduoduo.social.common.view.a.b;
import com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView;
import com.xunmeng.pinduoduo.social.common.view.template.TitleTypeView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.entity.AddFriendUnlockMomentsData;
import com.xunmeng.pinduoduo.timeline.entity.MomentResp;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.utils.ExtensionMeasureUtils;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.ui.widget.RatioRoundedImageView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class nn extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.b.e> implements com.xunmeng.pinduoduo.social.common.view.q {
    public static com.android.efix.a f;
    private final RoundedImageView P;
    private final TextView Q;
    private final TitleTypeView R;
    private final TextWrapperView S;
    private final FlexibleTextView T;
    private final FlexibleTextView U;
    private final ConstraintLayout V;
    private final TextView W;
    private final TextView X;
    private final TextView Y;
    private final RatioRoundedImageView Z;
    private final ImageView aa;
    private final ImageView ab;
    private final ClipConstraintLayout ac;
    private final TextView ad;
    private final FlexibleTextView ae;
    private boolean af;
    private AddFriendUnlockMomentsData ag;
    private final TimelineInternalService s;
    private final IMService t;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.new_moments.cell.nn$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements GlideUtils.Listener {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f24177a;

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
        public boolean onException(Exception exc, Object obj, Target target, boolean z) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{exc, obj, target, new Byte(z ? (byte) 1 : (byte) 0)}, this, f24177a, false, 23831);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075jv", "0");
            nn.this.l();
            return false;
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
        public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{obj, obj2, target, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f24177a, false, 23833);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075jw", "0");
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final nn nnVar = nn.this;
            threadPool.uiTask(threadBiz, "ModuleFriendUnlockMomentCell#onResourceReady", new Runnable(nnVar) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.nt

                /* renamed from: a  reason: collision with root package name */
                private final nn f24182a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f24182a.l();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24182a = nnVar;
                }
            });
            return false;
        }

        AnonymousClass1() {
        }
    }

    private void ah(AddFriendUnlockMomentsData addFriendUnlockMomentsData) {
        int i;
        String str;
        String str2;
        if (com.android.efix.d.c(new Object[]{addFriendUnlockMomentsData}, this, f, false, 23848).f1422a || addFriendUnlockMomentsData == null) {
            return;
        }
        FlexibleTextView flexibleTextView = this.T;
        if (TextUtils.isEmpty(addFriendUnlockMomentsData.getRecReason())) {
            i = 8;
        } else {
            i = 0;
        }
        flexibleTextView.setVisibility(i);
        this.R.a(addFriendUnlockMomentsData.getTitle());
        User user = addFriendUnlockMomentsData.getUser();
        if (user != null) {
            com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(user.getAvatar()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).centerCrop().into(this.P);
            if (TextUtils.isEmpty(user.getDisplayName())) {
                user.setDisplayName(ImString.get(R.string.im_default_nickname));
            }
        }
        if (user != null) {
            str = user.getDisplayName();
        } else {
            str = com.pushsdk.a.d;
        }
        String recReason = addFriendUnlockMomentsData.getRecReason();
        this.U.measure(0, 0);
        float displayWidth = (ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(94.0f)) - this.U.getMeasuredWidth();
        PLog.logI("FriendUnlockMomentCell", "updateUserInfo:totalWidth=" + displayWidth, "0");
        int i2 = (int) displayWidth;
        this.Q.setMaxWidth(i2);
        this.T.setMaxWidth(i2);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(recReason)) {
            TextPaint paint = this.Q.getPaint();
            if (user != null) {
                str2 = user.getDisplayName();
            } else {
                str2 = com.pushsdk.a.d;
            }
            float measureTextWidth = ExtensionMeasureUtils.measureTextWidth(paint, str2);
            float measureTextWidth2 = ExtensionMeasureUtils.measureTextWidth(this.T.getPaint(), recReason);
            if (measureTextWidth + measureTextWidth2 < displayWidth) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jE", "0");
                h(displayWidth, str, displayWidth, recReason);
                return;
            } else if (measureTextWidth2 > displayWidth) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jF", "0");
                h(displayWidth - ScreenUtil.dip2px(123.0f), str, ScreenUtil.dip2px(123.0f), recReason);
                return;
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jG", "0");
                h(displayWidth - measureTextWidth2, str, displayWidth, recReason);
                return;
            }
        }
        h(displayWidth, str, displayWidth, recReason);
    }

    private String ai(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 23860);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return com.pushsdk.a.d;
                }
                return ImString.get(R.string.app_timeline_moment_add_friend_unlock_friend_status_text_v3);
            }
            return ImString.get(R.string.app_timeline_moment_add_friend_unlock_friend_status_text_v2);
        }
        return ImString.get(R.string.app_timeline_moment_add_friend_unlock_friend_status_text_v1);
    }

    private void aj(Moment.Goods goods) {
        CharSequence e;
        float f2;
        String formatGroupSales;
        if (com.android.efix.d.c(new Object[]{goods}, this, f, false, 23870).f1422a || goods == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.Y, goods.getGoodsName());
        ViewGroup.LayoutParams layoutParams = this.V.getLayoutParams();
        if (this.x != null && this.x.u()) {
            layoutParams.width = (int) (ScreenUtil.getDisplayWidth(this.itemView.getContext()) * 0.56f);
            layoutParams.height = layoutParams.width + ScreenUtil.dip2px(60.0f);
        } else {
            layoutParams.width = (int) (ScreenUtil.getDisplayWidth(this.itemView.getContext()) * 0.59f);
            layoutParams.height = (int) (ScreenUtil.getDisplayWidth(this.itemView.getContext()) * 0.72f);
        }
        this.V.setLayoutParams(layoutParams);
        if (com.xunmeng.pinduoduo.social.common.view.a.a.b(this.x)) {
            if (goods.getCacheGoodsPriceSpan() != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.X, goods.getCacheGoodsPriceSpan());
            } else {
                CharSequence f3 = a.C0882a.k().l(goods).o(layoutParams.width).n(this.X.getContext()).s(true).t(false).r(true).p(true).m(b.a.h().j(15).p()).v().f();
                goods.setCacheGoodsPriceSpan(f3);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.X, f3);
            }
        } else {
            String goodsReservation = goods.getGoodsReservation();
            boolean isEmpty = TextUtils.isEmpty(goodsReservation);
            TextView textView = this.X;
            if (!isEmpty) {
                e = com.xunmeng.pinduoduo.social.common.util.aa.b(goodsReservation);
            } else {
                e = com.xunmeng.pinduoduo.social.common.util.aa.e(goods);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, e);
            TextView textView2 = this.X;
            if (!isEmpty) {
                f2 = 15.0f;
            } else {
                f2 = 18.0f;
            }
            textView2.setTextSize(1, f2);
        }
        if (goods.getGoodsStatus() == 1) {
            TextView textView3 = this.W;
            if (goods.getSalesTip() != null) {
                formatGroupSales = goods.getSalesTip();
            } else {
                formatGroupSales = SourceReFormat.formatGroupSales(goods.getSoldQuantity());
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, formatGroupSales);
        } else if (goods.getGoodsStatus() == 2) {
            this.W.setText(R.string.app_timeline_not_on_sale);
        } else if (goods.getGoodsStatus() == 3) {
            this.W.setText(R.string.app_timeline_sold_out);
        } else if (goods.getGoodsStatus() == 4) {
            this.W.setText(R.string.app_timeline_deleted);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.W, com.pushsdk.a.d);
        }
        com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(goods.getHdThumbUrl()).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).diskCacheStrategy(DiskCacheStrategy.SOURCE).listener(new AnonymousClass1()).into(this.Z);
    }

    private void ak(AddFriendUnlockMomentsData addFriendUnlockMomentsData) {
        if (com.android.efix.d.c(new Object[]{addFriendUnlockMomentsData}, this, f, false, 23877).f1422a || addFriendUnlockMomentsData == null) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.b.ah.b(addFriendUnlockMomentsData);
        this.S.b(addFriendUnlockMomentsData.getDynamicLinkText());
    }

    private void al(AddFriendUnlockMomentsData addFriendUnlockMomentsData) {
        if (com.android.efix.d.c(new Object[]{addFriendUnlockMomentsData}, this, f, false, 23879).f1422a || addFriendUnlockMomentsData == null) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.b.ah.c(addFriendUnlockMomentsData);
        this.S.b(addFriendUnlockMomentsData.getDynamicLinkText());
    }

    private void am(AddFriendUnlockMomentsData addFriendUnlockMomentsData) {
        int i;
        if (com.android.efix.d.c(new Object[]{addFriendUnlockMomentsData}, this, f, false, 23880).f1422a || addFriendUnlockMomentsData == null) {
            return;
        }
        if (addFriendUnlockMomentsData.getUserStatus() == -1) {
            this.U.setVisibility(4);
            this.ae.setVisibility(4);
            return;
        }
        this.U.setVisibility(0);
        this.ae.setVisibility(0);
        this.U.setText(ai(this.ag.getUserStatus()));
        int userStatus = addFriendUnlockMomentsData.getUserStatus();
        if (userStatus != 0 && userStatus != 1) {
            if (userStatus == 2) {
                this.U.getRender().aN().a(com.xunmeng.pinduoduo.social.common.d.a.e).b(com.xunmeng.pinduoduo.social.common.d.a.e).c();
                this.U.getRender().as().f(-1).j(-1).h(-1).k(-1).o();
                FlexibleTextView flexibleTextView = this.U;
                flexibleTextView.setPadding(0, flexibleTextView.getPaddingTop(), 0, this.U.getPaddingBottom());
            }
        } else {
            this.U.getRender().aN().a(com.xunmeng.pinduoduo.social.common.d.a.c).b(com.xunmeng.pinduoduo.social.common.d.a.c).c();
            this.U.getRender().as().f(-1).j(com.xunmeng.pinduoduo.social.common.d.a.h).h(-2960686).k(com.xunmeng.pinduoduo.social.common.d.a.e).o();
            this.U.setPadding(ScreenUtil.dip2px(10.0f), this.U.getPaddingTop(), ScreenUtil.dip2px(10.0f), this.U.getPaddingBottom());
        }
        int userStatus2 = addFriendUnlockMomentsData.getUserStatus();
        if (userStatus2 != 0 && userStatus2 != 1) {
            if (userStatus2 == 2) {
                this.ae.getRender().aN().a(-1).b(-1).c();
                this.ae.getRender().as().f(0).j(0).o();
                this.ae.setText(ImString.get(R.string.app_timeline_moment_add_friend_unlock_fg_status_text_v3));
                return;
            }
            return;
        }
        this.ae.getRender().aN().a(-1).b(-1).c();
        this.ae.getRender().as().f(com.xunmeng.pinduoduo.social.common.d.a.i).j(com.xunmeng.pinduoduo.social.common.d.a.f).o();
        FlexibleTextView flexibleTextView2 = this.ae;
        if (addFriendUnlockMomentsData.getUserStatus() == 0) {
            i = R.string.app_timeline_moment_add_friend_unlock_fg_status_text_v1;
        } else {
            i = R.string.app_timeline_moment_add_friend_unlock_fg_status_text_v2;
        }
        flexibleTextView2.setText(ImString.get(i));
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        int i;
        final BaseActivity baseActivity;
        User user;
        if (com.android.efix.d.c(new Object[]{view}, this, f, false, 23890).f1422a || this.ag == null) {
            return;
        }
        final int id = view.getId();
        if (id != R.id.pdd_res_0x7f0909c6 && id != R.id.pdd_res_0x7f091c4c) {
            if (id == R.id.pdd_res_0x7f09048d || id == R.id.pdd_res_0x7f0918a2) {
                if (this.ag.getUserStatus() == 2) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075kd", "0");
                    return;
                }
                EventTrackSafetyUtils.Builder a2 = com.xunmeng.pinduoduo.timeline.b.ah.a(this.itemView.getContext(), this.ag);
                if (id == R.id.pdd_res_0x7f09048d) {
                    i = 6244549;
                } else {
                    i = 6244548;
                }
                a2.pageElSn(i).click().track();
                if (this.itemView.getContext() instanceof BaseActivity) {
                    baseActivity = (BaseActivity) this.itemView.getContext();
                } else {
                    baseActivity = null;
                }
                if (this.ag.getUserStatus() == 0) {
                    this.t.showAddFriendDialog(this.itemView.getContext(), this.ag.getMomentScid(), com.pushsdk.a.d, "UNLOCK_REC_FRIEND_TIMELINE", com.pushsdk.a.d, com.pushsdk.a.d, new ModuleServiceCallback(this, baseActivity, id) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.no

                        /* renamed from: a  reason: collision with root package name */
                        private final nn f24178a;
                        private final Activity b;
                        private final int c;

                        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                        public void onAction(Object obj) {
                            this.f24178a.r(this.b, this.c, (Pair) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f24178a = this;
                            this.b = baseActivity;
                            this.c = id;
                        }

                        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                        public void onError(int i2, String str) {
                            com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str);
                        }

                        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                        public void onError(int i2, String str, String str2) {
                            com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str, str2);
                        }
                    });
                    return;
                } else if (this.ag.getUserStatus() != 1 || (user = this.ag.getUser()) == null) {
                    return;
                } else {
                    this.t.acceptFriend(this.itemView.getContext(), user.getScid(), user.getAvatar(), user.getNickname(), user.getDisplayName(), "UNLOCK_REC_FRIEND_TIMELINE", new ModuleServiceCallback(this, baseActivity) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.np

                        /* renamed from: a  reason: collision with root package name */
                        private final nn f24179a;
                        private final Activity b;

                        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                        public void onAction(Object obj) {
                            this.f24179a.p(this.b, (Pair) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f24179a = this;
                            this.b = baseActivity;
                        }

                        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                        public void onError(int i2, String str) {
                            com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str);
                        }

                        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                        public void onError(int i2, String str, String str2) {
                            com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str, str2);
                        }
                    });
                    return;
                }
            }
            return;
        }
        User user2 = this.ag.getUser();
        if (user2 != null && !TextUtils.isEmpty(user2.getScid())) {
            com.xunmeng.pinduoduo.timeline.b.ar.g(this.itemView.getContext(), user2.getScid(), user2.getDisplayName(), user2.getAvatar());
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: g */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.b.e eVar) {
        if (com.android.efix.d.c(new Object[]{eVar}, this, f, false, 23845).f1422a) {
            return;
        }
        AddFriendUnlockMomentsData addFriendUnlockMomentsData = eVar.f23867a;
        if (addFriendUnlockMomentsData != null && addFriendUnlockMomentsData.getUser() != null) {
            z(true);
            PLog.logI("FriendUnlockMomentCell", "AddFriendUnlockMoments:bindData:newData=" + addFriendUnlockMomentsData, "0");
            this.ag = addFriendUnlockMomentsData;
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).centerCrop().load(ImString.getString((int) R.string.app_timeline_moment_add_friend_unlock_icon_url)).diskCacheStrategy(DiskCacheStrategy.SOURCE).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.ab);
            this.itemView.setTag(addFriendUnlockMomentsData);
            ak(addFriendUnlockMomentsData);
            am(addFriendUnlockMomentsData);
            aj(addFriendUnlockMomentsData.getGoods());
            ah(addFriendUnlockMomentsData);
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00075jy", "0");
        z(false);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 23903);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
    }

    public void h(float f2, String str, float f3, String str2) {
        if (com.android.efix.d.c(new Object[]{new Float(f2), str, new Float(f3), str2}, this, f, false, 23859).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.Q, ExtensionMeasureUtils.ellipsizeWithPointer(this.Q.getPaint(), f2, str, false));
        this.T.setText(ExtensionMeasureUtils.ellipsizeWithPointer(this.T.getPaint(), f3, str2, false));
    }

    public void l() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 23869).f1422a || this.af) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075k7", "0");
        this.af = true;
        try {
            ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "FriendUnlockMomentCell#updateBlurView", new com.xunmeng.pinduoduo.timeline.b.b(com.xunmeng.pinduoduo.util.o.d(com.xunmeng.pinduoduo.util.o.c(this.V), this.V.getLayoutParams().width, this.V.getLayoutParams().height), d(), this.aa, 0.2f, 20.0f));
        } catch (Exception e) {
            PLog.e("FriendUnlockMomentCell", e);
        }
    }

    public void m(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, f, false, 23891).f1422a && d() != null && L_()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("scid", str2);
                    jSONObject.put("broadcast_sn", str);
                    jSONObject.put("init_comment_num", com.xunmeng.pinduoduo.social.common.e.a.b.i());
                    jSONObject.put("init_quote_num", com.xunmeng.pinduoduo.social.common.e.a.b.c());
                    jSONObject.put("contact_permission", com.xunmeng.pinduoduo.social.common.util.b.c(this.itemView.getContext()));
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                PLog.logI("FriendUnlockMomentCell", "reqMomentReplaceUnlockModule:request moment detail: broadcast_sn = " + str + ", ownerScid = " + str2, "0");
                this.s.requestMomentsDetail(c(), jSONObject.toString(), new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.nq

                    /* renamed from: a  reason: collision with root package name */
                    private final nn f24180a;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f24180a.n((MomentResp) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24180a = this;
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i, String str3) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str3);
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i, String str3, String str4) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str3, str4);
                    }
                });
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kJ", "0");
            B();
            if (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y).bM(null);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f, false, 23892).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(MomentResp momentResp) {
        Moment moment;
        if (momentResp != null) {
            moment = momentResp.getTimeline();
        } else {
            moment = null;
        }
        if (moment != null && moment.getTrendSourceType() == -1) {
            moment.setTrendSourceType(10);
        }
        if (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y).bM(moment);
        }
    }

    public nn(View view) {
        super(view);
        this.s = new TimelineInternalServiceImpl();
        this.t = (IMService) Router.build("route_app_im_service").getModuleService(IMService.class);
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.P = roundedImageView;
        if (roundedImageView != null) {
            roundedImageView.setOnClickListener(this);
        }
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091c4c);
        this.Q = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        this.R = (TitleTypeView) view.findViewById(R.id.pdd_res_0x7f09169a);
        this.S = (TextWrapperView) view.findViewById(R.id.pdd_res_0x7f09169c);
        this.T = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091c4d);
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0918a2);
        this.U = flexibleTextView;
        if (flexibleTextView != null) {
            flexibleTextView.setOnClickListener(this);
        }
        this.X = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        this.W = (TextView) view.findViewById(R.id.pdd_res_0x7f091b96);
        this.Y = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.Z = (RatioRoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909e1);
        this.aa = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a95);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090e7e);
        this.V = constraintLayout;
        if (constraintLayout != null) {
            constraintLayout.setDrawingCacheEnabled(true);
        }
        ClipConstraintLayout clipConstraintLayout = (ClipConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09048d);
        this.ac = clipConstraintLayout;
        if (clipConstraintLayout != null) {
            clipConstraintLayout.setOnClickListener(this);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091896);
        this.ad = textView2;
        if (textView2 != null) {
            textView2.setShadowLayer(2.0f, ScreenUtil.dip2px(0.0f), ScreenUtil.dip2px(0.5f), 939524096);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.get(R.string.app_timeline_moment_add_friend_unlock_fg_desc));
        }
        this.ae = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091897);
        this.ab = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a96);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(final MomentResp momentResp) {
        if (!L_()) {
            return;
        }
        B();
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, momentResp) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.nr
            private final nn b;
            private final MomentResp c;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.o(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = momentResp;
            }
        }).c("FriendUnlockMomentCell");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(Activity activity, Pair pair) {
        if (L_() && pair != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) pair.first)) {
                ActivityToastUtil.showActivityToast(activity, ImString.get(R.string.app_timeline_moment_add_friend_unlock_text_accept_success));
                if (this.ag != null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075kP", "0");
                    this.ag.setUserStatus(-1);
                    al(this.ag);
                    am(this.ag);
                    A(com.pushsdk.a.d, LoadingType.TRANSPARENT);
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "ModuleFriendUnlockMomentCell#reqMomentReplaceUnlockModule", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ns

                        /* renamed from: a  reason: collision with root package name */
                        private final nn f24181a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f24181a.q();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f24181a = this;
                        }
                    }, com.xunmeng.pinduoduo.timeline.b.bn.f());
                    return;
                }
                return;
            }
            ActivityToastUtil.showActivityToast(activity, (String) pair.second);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q() {
        if (L_()) {
            m(this.ag.getBroadcastSn(), this.ag.getMomentScid());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(Activity activity, int i, Pair pair) {
        int i2;
        if (L_() && pair != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) pair.first)) {
                if (i == R.id.pdd_res_0x7f0918a2) {
                    i2 = R.string.app_timeline_moment_add_friend_unlock_text_add_success_v1;
                } else {
                    i2 = R.string.app_timeline_moment_add_friend_unlock_text_add_success_v2;
                }
                ActivityToastUtil.showActivityToast(activity, ImString.get(i2));
                AddFriendUnlockMomentsData addFriendUnlockMomentsData = this.ag;
                if (addFriendUnlockMomentsData != null) {
                    addFriendUnlockMomentsData.setUserStatus(2);
                    al(this.ag);
                    am(this.ag);
                    return;
                }
                return;
            }
            ActivityToastUtil.showActivityToast(activity, (String) pair.second);
        }
    }
}
