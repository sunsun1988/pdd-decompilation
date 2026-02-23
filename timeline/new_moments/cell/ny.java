package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleFrameLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.view.AvatarCombineLayout2;
import com.xunmeng.pinduoduo.timeline.entity.LittleFriendRecData;
import com.xunmeng.pinduoduo.timeline.entity.LittleFriendRecInfo;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ny extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.b.g> implements com.xunmeng.pinduoduo.social.common.view.q {
    public static com.android.efix.a f;
    public static int l;
    public static int m;
    public static int n;
    private final TimelineInternalService T;
    private final ProductListView U;
    private final com.xunmeng.pinduoduo.timeline.c.bq V;
    private final RelativeLayout W;
    private final TextView X;
    private final IconSVGView Y;
    private final ConstraintLayout Z;
    private final AvatarCombineLayout2 aa;
    private final TextView ab;
    private final FlexibleFrameLayout ac;
    private final FlexibleTextView ad;
    private View ae;
    private final RecyclerView.ItemDecoration af;
    private final RecyclerView.ItemDecoration ag;
    public LittleFriendRecData o;
    private static final int P = ScreenUtil.dip2px(8.0f);
    private static final int Q = ScreenUtil.dip2px(360.0f);
    public static final int g = ScreenUtil.dip2px(12.0f);
    public static final int h = ScreenUtil.dip2px(62.0f);
    private static final int R = ScreenUtil.dip2px(5.0f);
    private static final int S = ScreenUtil.dip2px(235.0f);

    private void ah() {
        LittleFriendRecData littleFriendRecData;
        int i;
        if (com.android.efix.d.c(new Object[0], this, f, false, 23864).f1422a || (littleFriendRecData = this.o) == null) {
            return;
        }
        FlexibleTextView flexibleTextView = this.ad;
        if (flexibleTextView != null) {
            if (littleFriendRecData.isHasSendRequest()) {
                i = R.string.app_social_common_rec_holder_btn_text_continue_new;
            } else {
                i = R.string.app_social_common_rec_holder_btn_text_new;
            }
            flexibleTextView.setText(ImString.get(i));
        }
        FlexibleFrameLayout flexibleFrameLayout = this.ac;
        if (flexibleFrameLayout != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) flexibleFrameLayout.getLayoutParams();
            if (ai()) {
                layoutParams.leftMargin = ScreenUtil.dip2px(62.0f);
                layoutParams.rightMargin = ScreenUtil.dip2px(12.0f);
                layoutParams.width = -1;
                layoutParams.gravity = 0;
                return;
            }
            layoutParams.leftMargin = ScreenUtil.dip2px(12.0f);
            layoutParams.rightMargin = ScreenUtil.dip2px(12.0f);
            layoutParams.width = ScreenUtil.dip2px(247.0f);
            layoutParams.gravity = 1;
        }
    }

    private boolean ai() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 23865);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        LittleFriendRecData littleFriendRecData = this.o;
        return littleFriendRecData != null && littleFriendRecData.getShowScene() == 1;
    }

    private void aj() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 23873).f1422a) {
            return;
        }
        if (ai()) {
            ak();
        } else {
            al();
        }
    }

    private void ak() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 23884).f1422a || this.o == null) {
            return;
        }
        RelativeLayout relativeLayout = this.W;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout = this.Z;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        AvatarCombineLayout2 avatarCombineLayout2 = this.aa;
        if (avatarCombineLayout2 != null) {
            avatarCombineLayout2.a(this.o.getLocalAvatarList());
        }
        boolean i = com.xunmeng.pinduoduo.social.common.util.c.i(this.o.getRecUserHeader(), "show_red_envelope");
        String e = com.xunmeng.pinduoduo.social.common.util.c.e(this.o.getRecUserHeader(), "title");
        TextView textView = this.ab;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, e);
            this.ab.setMaxWidth(Integer.MAX_VALUE);
            this.ab.setEllipsize(TextUtils.TruncateAt.END);
            this.ab.setSingleLine(true);
            if (i) {
                Drawable drawable = android.support.v4.app.a.getDrawable(this.itemView.getContext(), R.drawable.pdd_res_0x7f07045c);
                if (drawable != null) {
                    drawable.setBounds(0, 0, ScreenUtil.dip2px(15.0f), ScreenUtil.dip2px(20.0f));
                }
                this.ab.setCompoundDrawables(null, null, drawable, null);
                this.ab.setCompoundDrawablePadding(ScreenUtil.dip2px(4.0f));
            }
        }
    }

    private void al() {
        Drawable drawable;
        Drawable drawable2;
        if (com.android.efix.d.c(new Object[0], this, f, false, 23897).f1422a || this.o == null) {
            return;
        }
        RelativeLayout relativeLayout = this.W;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout = this.Z;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        int moduleStyle = this.o.getModuleStyle();
        boolean i = com.xunmeng.pinduoduo.social.common.util.c.i(this.o.getRecUserHeader(), "show_red_envelope");
        boolean i2 = com.xunmeng.pinduoduo.social.common.util.c.i(this.o.getRecUserHeader(), "show_welcome_icon");
        String e = com.xunmeng.pinduoduo.social.common.util.c.e(this.o.getRecUserHeader(), "title");
        this.X.setMaxWidth(Integer.MAX_VALUE);
        this.X.setEllipsize(TextUtils.TruncateAt.END);
        this.X.setSingleLine(false);
        if (this.o.isTopModule()) {
            String string = ImString.getString((int) R.string.app_timeline_moments_friends_rec_little_top_module_title_prefix);
            String string2 = ImString.getString((int) R.string.app_timeline_moments_friends_rec_little_top_module_title_suffix);
            com.xunmeng.pinduoduo.rich.g.a(string + string2).f(0, com.xunmeng.pinduoduo.aop_defensor.l.m(string), -16777216).f(com.xunmeng.pinduoduo.aop_defensor.l.m(string), com.xunmeng.pinduoduo.aop_defensor.l.m(string) + com.xunmeng.pinduoduo.aop_defensor.l.m(string2), -2085340).q(this.X);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.X, e);
        }
        TextPaint paint = this.X.getPaint();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.X.getLayoutParams();
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.removeRule(9);
            layoutParams.removeRule(15);
            layoutParams.removeRule(14);
        }
        if (2 == moduleStyle) {
            if (paint != null) {
                paint.setFakeBoldText(true);
            }
            layoutParams.addRule(15);
            layoutParams.addRule(14);
            layoutParams.leftMargin = 0;
        } else {
            if (paint != null) {
                paint.setFakeBoldText(false);
            }
            layoutParams.addRule(15);
            layoutParams.addRule(9);
            layoutParams.leftMargin = ScreenUtil.dip2px(12.0f);
        }
        this.X.setLayoutParams(layoutParams);
        if (!i && !i2) {
            this.X.setCompoundDrawables(null, null, null, null);
            this.X.setCompoundDrawablePadding(0);
            return;
        }
        if (i) {
            drawable = android.support.v4.app.a.getDrawable(this.itemView.getContext(), R.drawable.pdd_res_0x7f07045c);
        } else {
            drawable = null;
        }
        if (i2) {
            drawable2 = android.support.v4.app.a.getDrawable(this.itemView.getContext(), R.drawable.pdd_res_0x7f070446);
        } else {
            drawable2 = null;
        }
        if (drawable == null && drawable2 == null) {
            this.X.setCompoundDrawables(null, null, null, null);
            this.X.setCompoundDrawablePadding(0);
            return;
        }
        if (drawable != null && drawable2 != null) {
            drawable.setBounds(0, 0, ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(15.0f));
            drawable2.setBounds(0, 0, ScreenUtil.dip2px(18.0f), ScreenUtil.dip2px(18.0f));
            this.X.setCompoundDrawables(drawable2, null, drawable, null);
        } else if (drawable != null) {
            drawable.setBounds(0, 0, ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(15.0f));
            this.X.setCompoundDrawables(null, null, drawable, null);
        } else if (drawable2 != null) {
            drawable2.setBounds(0, 0, ScreenUtil.dip2px(18.0f), ScreenUtil.dip2px(18.0f));
            this.X.setCompoundDrawables(drawable2, null, null, null);
        }
        this.X.setCompoundDrawablePadding(ScreenUtil.dip2px(4.0f));
    }

    private void am() {
        View view;
        if (!com.android.efix.d.c(new Object[0], this, f, false, 23899).f1422a && (view = this.ae) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = -2;
            this.ae.setLayoutParams(layoutParams);
            this.ae.setAlpha(1.0f);
        }
    }

    private void an() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 23908).f1422a) {
            return;
        }
        if (this.ae == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075jT", "0");
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.setDuration(300L);
        final ViewGroup.LayoutParams layoutParams = this.ae.getLayoutParams();
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this, layoutParams) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.nz

            /* renamed from: a  reason: collision with root package name */
            private final ny f24189a;
            private final ViewGroup.LayoutParams b;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f24189a.r(this.b, valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24189a = this;
                this.b = layoutParams;
            }
        });
        ofFloat.start();
        LittleFriendRecData littleFriendRecData = this.o;
        if (littleFriendRecData != null) {
            littleFriendRecData.setShowAnimator(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        com.xunmeng.pinduoduo.timeline.c.bq bqVar;
        BaseActivity baseActivity;
        if (com.android.efix.d.c(new Object[]{view}, this, f, false, 23854).f1422a) {
            return;
        }
        int id = view.getId();
        if (id != R.id.pdd_res_0x7f090032 && id != R.id.pdd_res_0x7f090b5b) {
            if (id == R.id.pdd_res_0x7f090756 && com.xunmeng.pinduoduo.timeline.manager.q.n().g && (bqVar = this.V) != null && !bqVar.b().isEmpty() && this.o != null) {
                final List<LittleFriendRecInfo> b = this.V.b();
                final ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b);
                while (V.hasNext()) {
                    LittleFriendRecInfo littleFriendRecInfo = (LittleFriendRecInfo) V.next();
                    if (littleFriendRecInfo != null && !TextUtils.isEmpty(littleFriendRecInfo.getScid()) && littleFriendRecInfo.isSelected()) {
                        arrayList.add(littleFriendRecInfo.getScid());
                        if (littleFriendRecInfo.isFriendApply()) {
                            arrayList2.add(littleFriendRecInfo.getScid());
                        } else {
                            arrayList3.add(littleFriendRecInfo.getScid());
                        }
                    }
                }
                PLog.logI("ModuleFriendsRecLittleCell", "selectedApplyScids=" + arrayList2, "0");
                PLog.logI("ModuleFriendsRecLittleCell", "selectedScids=" + arrayList3, "0");
                EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(5180554).append("scid_list", (Object) arrayList).append(BaseFragment.EXTRA_KEY_SCENE, this.o.getShowScene()).click().track();
                if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
                    if (this.itemView.getContext() instanceof BaseActivity) {
                        baseActivity = (BaseActivity) this.itemView.getContext();
                    } else {
                        baseActivity = null;
                    }
                    ActivityToastUtil.showActivityToast(baseActivity, ImString.get(R.string.app_timeline_moments_friends_rec_little_selected_empty_text));
                    return;
                }
                com.xunmeng.pinduoduo.timeline.manager.q.n().g = false;
                this.T.batchOperateRecFriend(this.itemView.getContext(), arrayList2, arrayList3, new com.xunmeng.pinduoduo.social.common.service.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ny.3
                    public static com.android.efix.a c;

                    @Override // com.xunmeng.pinduoduo.social.common.service.a
                    public void a(int i, JSONObject jSONObject) {
                        BaseActivity baseActivity2;
                        String str;
                        if (!com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, c, false, 23851).f1422a && ny.this.L_() && ny.this.o != null) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075jS", "0");
                            String str2 = null;
                            if (ny.this.itemView.getContext() instanceof BaseActivity) {
                                baseActivity2 = (BaseActivity) ny.this.itemView.getContext();
                            } else {
                                baseActivity2 = null;
                            }
                            if (2 == ny.this.o.getModuleStyle()) {
                                str = ImString.get(R.string.app_timeline_moments_friends_rec_little_request_successed_text_v2);
                            } else {
                                str = ImString.get(R.string.app_timeline_moments_friends_rec_little_request_successed_text);
                            }
                            ActivityToastUtil.showActivityToast(baseActivity2, str);
                            if (ny.this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
                                com.xunmeng.pinduoduo.timeline.manager.q.n().p(arrayList);
                                if (!b.isEmpty()) {
                                    List list = b;
                                    LittleFriendRecInfo littleFriendRecInfo2 = (LittleFriendRecInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1);
                                    if (littleFriendRecInfo2 != null) {
                                        str2 = littleFriendRecInfo2.getScid();
                                    }
                                }
                                ((com.xunmeng.pinduoduo.timeline.new_moments.c.a) ny.this.y).by(str2, ny.this.q());
                            }
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.social.common.service.a
                    public void b(String str) {
                        BaseActivity baseActivity2;
                        if (com.android.efix.d.c(new Object[]{str}, this, c, false, 23858).f1422a) {
                            return;
                        }
                        PLog.logI("ModuleFriendsRecLittleCell", "batchOperateRecFriend failed:errorMsg=" + str, "0");
                        if (ny.this.itemView.getContext() instanceof BaseActivity) {
                            baseActivity2 = (BaseActivity) ny.this.itemView.getContext();
                        } else {
                            baseActivity2 = null;
                        }
                        ActivityToastUtil.showActivityToast(baseActivity2, ImString.get(R.string.app_timeline_moments_friends_rec_little_request_failed_text));
                        com.xunmeng.pinduoduo.timeline.manager.q.n().g = true;
                    }
                });
                return;
            }
            return;
        }
        if (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y).bz();
        }
        com.xunmeng.pinduoduo.social.common.util.bk.b(34, 3);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 23911);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f, false, 23909).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: p */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.b.g gVar) {
        int i;
        int i2;
        RecyclerView.ItemDecoration itemDecoration;
        if (com.android.efix.d.c(new Object[]{gVar}, this, f, false, 23856).f1422a) {
            return;
        }
        LittleFriendRecData littleFriendRecData = gVar.f23869a;
        this.o = littleFriendRecData;
        if (littleFriendRecData != null && !littleFriendRecData.getFriendInfoList().isEmpty()) {
            List<LittleFriendRecInfo> friendInfoList = this.o.getFriendInfoList();
            int displayWidth = ScreenUtil.getDisplayWidth(this.itemView.getContext());
            int q = q();
            List<LittleFriendRecInfo> subList = friendInfoList.subList(0, Math.min(q, com.xunmeng.pinduoduo.aop_defensor.l.u(friendInfoList)));
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(subList);
            int dip2px = ScreenUtil.dip2px(81.0f);
            int dip2px2 = ScreenUtil.dip2px(16.0f);
            if (ai()) {
                n = (((displayWidth - (dip2px * q)) - g) - h) / 2;
            } else {
                int i3 = (displayWidth - (dip2px * q)) / (q + 1);
                if (u == q) {
                    i = i3;
                } else {
                    i = ((displayWidth - (dip2px * u)) - ((u - 1) * dip2px2)) / 2;
                }
                l = i;
                if (u == q) {
                    dip2px2 = i3;
                }
                m = dip2px2;
            }
            PLog.logI("ModuleFriendsRecLittleCell", "INDENT_SPILT_BETWEEN is " + n + ", SPILT_MARGIN is " + l + ", SPILT_BETWEEN is " + m, "0");
            z(true);
            int moduleStyle = this.o.getModuleStyle();
            IconSVGView iconSVGView = this.Y;
            if (2 == moduleStyle) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            iconSVGView.setVisibility(i2);
            this.V.a(subList);
            if (this.U != null) {
                if (this.o.isNeedForceScrollFirst()) {
                    this.U.scrollToPosition(0);
                    this.o.setNeedForceScrollFirst(false);
                }
                this.U.removeItemDecoration(this.ag);
                this.U.removeItemDecoration(this.af);
                ProductListView productListView = this.U;
                if (ai()) {
                    itemDecoration = this.ag;
                } else {
                    itemDecoration = this.af;
                }
                productListView.addItemDecoration(itemDecoration);
            }
            aj();
            ah();
            if (this.o.isShowAnimator()) {
                an();
                return;
            } else {
                am();
                return;
            }
        }
        z(false);
    }

    public int q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 23866);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!ai() && ScreenUtil.getDisplayWidth() >= Q) {
            return 4;
        }
        return 3;
    }

    public ny(View view) {
        super(view);
        RecyclerView al;
        this.af = new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ny.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f24187a;

            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView, RecyclerView.State state) {
                if (com.android.efix.d.c(new Object[]{rect, view2, recyclerView, state}, this, f24187a, false, 23847).f1422a) {
                    return;
                }
                int childLayoutPosition = recyclerView.getChildLayoutPosition(view2);
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (childLayoutPosition == 0) {
                    rect.left = ny.l;
                    rect.right = 0;
                } else if (adapter != null && childLayoutPosition == adapter.getItemCount() - 1) {
                    rect.left = ny.m;
                    rect.right = ny.l;
                } else {
                    rect.left = ny.m;
                    rect.right = 0;
                }
            }
        };
        this.ag = new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ny.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f24188a;

            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView, RecyclerView.State state) {
                if (com.android.efix.d.c(new Object[]{rect, view2, recyclerView, state}, this, f24188a, false, 23846).f1422a) {
                    return;
                }
                int childLayoutPosition = recyclerView.getChildLayoutPosition(view2);
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (childLayoutPosition == 0) {
                    rect.left = ny.h;
                    rect.right = 0;
                } else if (adapter != null && childLayoutPosition == adapter.getItemCount() - 1) {
                    rect.left = ny.n;
                    rect.right = ny.g;
                } else {
                    rect.left = ny.n;
                    rect.right = 0;
                }
            }
        };
        this.T = new TimelineInternalServiceImpl();
        this.W = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913fa);
        IconSVGView iconSVGView = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090032);
        this.Y = iconSVGView;
        if (iconSVGView != null) {
            iconSVGView.setOnClickListener(this);
        }
        this.X = (TextView) view.findViewById(R.id.tv_title);
        this.Z = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0904aa);
        this.aa = (AvatarCombineLayout2) view.findViewById(R.id.pdd_res_0x7f090692);
        this.ab = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c5);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c4);
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_moments_friends_rec_little_new_sub_title_text));
        }
        FlexibleIconView flexibleIconView = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f090b5b);
        if (flexibleIconView != null) {
            flexibleIconView.setOnClickListener(this);
        }
        FlexibleFrameLayout flexibleFrameLayout = (FlexibleFrameLayout) view.findViewById(R.id.pdd_res_0x7f090756);
        this.ac = flexibleFrameLayout;
        if (flexibleFrameLayout != null) {
            flexibleFrameLayout.setOnClickListener(this);
        }
        this.ae = view.findViewById(R.id.pdd_res_0x7f090e66);
        this.ad = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091ab3);
        ProductListView productListView = (ProductListView) view.findViewById(R.id.pdd_res_0x7f09145d);
        this.U = productListView;
        com.xunmeng.pinduoduo.timeline.c.bq bqVar = new com.xunmeng.pinduoduo.timeline.c.bq(view.getContext());
        this.V = bqVar;
        if (productListView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(view.getContext());
            linearLayoutManager.setOrientation(0);
            productListView.setLayoutManager(linearLayoutManager);
            productListView.setAdapter(bqVar);
        }
        ChildRecyclerViewTrackableManager childRecyclerViewTrackableManager = new ChildRecyclerViewTrackableManager(productListView, bqVar, bqVar);
        childRecyclerViewTrackableManager.setMinVisibleRatio(0.75f);
        ImpressionTracker impressionTracker = new ImpressionTracker(childRecyclerViewTrackableManager);
        ChildRecyclerViewTrackableStateManager childRecyclerViewTrackableStateManager = new ChildRecyclerViewTrackableStateManager();
        if ((this.v instanceof BaseSocialFragment) && (al = ((BaseSocialFragment) this.v).al()) != null) {
            childRecyclerViewTrackableStateManager.init(impressionTracker, productListView, al, this.v);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(ViewGroup.LayoutParams layoutParams, ValueAnimator valueAnimator) {
        float d = com.xunmeng.pinduoduo.aop_defensor.p.d((Float) valueAnimator.getAnimatedValue());
        View view = this.ae;
        if (view != null) {
            view.setAlpha(d);
            layoutParams.height = (int) (d * S);
            this.ae.setLayoutParams(layoutParams);
        }
    }
}
