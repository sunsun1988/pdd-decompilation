package com.xunmeng.pinduoduo.express.c;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.bumptech.glide.request.target.Target;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.express.entry.NewShipping;
import com.xunmeng.pinduoduo.express.view.MarqueeView;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.popup.PopupData;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import com.xunmeng.pinduoduo.widget.CountDownTextView;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14763a;
    private static final int n = ScreenUtil.dip2px(32.0f);
    private CountDownTextView A;
    private TextView B;
    private IconSVGView C;
    private int D;
    private int E;
    private View.OnClickListener F;
    private View.OnClickListener G;
    public MarqueeView b;
    public String c;
    public ImageView d;
    public IconSVGView e;
    public com.xunmeng.pinduoduo.express.a.b f;
    public com.xunmeng.pinduoduo.express.interfaces.c g;
    private FlexibleConstraintLayout o;
    private TextView p;
    private FlexibleConstraintLayout q;
    private View r;
    private View s;
    private FrameLayout t;
    private TextView u;
    private IconSVGView v;
    private FlexibleLinearLayout w;
    private ImageView x;
    private TextView y;
    private TextView z;

    private void H(final NewShipping newShipping, boolean z) {
        final boolean z2;
        final boolean z3;
        float f;
        int i;
        String str;
        int i2;
        if (com.android.efix.d.c(new Object[]{newShipping, new Byte(z ? (byte) 1 : (byte) 0)}, this, f14763a, false, 21825).f1422a) {
            return;
        }
        final String str2 = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074d9", "0");
        if (newShipping.titleType == 400) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.w != null && this.x != null && this.y != null && this.B != null && this.C != null && this.z != null) {
            if (newShipping.titleExpireTime != null && com.xunmeng.pinduoduo.aop_defensor.p.c(newShipping.titleExpireTime) <= TimeStamp.getRealLocalTimeV2()) {
                com.xunmeng.pinduoduo.express.util.f.b(this.itemView, false);
                return;
            }
            if (newShipping.titleRichText != null && !newShipping.titleRichText.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(newShipping.titleRichText);
                while (true) {
                    if (V.hasNext()) {
                        NewShipping.e eVar = (NewShipping.e) V.next();
                        if (eVar != null && com.xunmeng.pinduoduo.aop_defensor.l.R("{endTime}", eVar.f14798a)) {
                            i2 = newShipping.titleRichText.indexOf(eVar);
                            str = eVar.c;
                            z3 = true;
                            break;
                        }
                    } else {
                        str = com.pushsdk.a.d;
                        i2 = -1;
                        z3 = false;
                        break;
                    }
                }
                if (i2 != -1) {
                    if (i2 > 0) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.y, K(newShipping.titleRichText.subList(0, i2)));
                    } else {
                        this.y.setVisibility(8);
                    }
                    if (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(newShipping.titleRichText) - 1) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.z, K(newShipping.titleRichText.subList(i2 + 1, com.xunmeng.pinduoduo.aop_defensor.l.u(newShipping.titleRichText))));
                        this.z.setVisibility(0);
                    } else {
                        this.z.setVisibility(8);
                    }
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.y, K(newShipping.titleRichText));
                }
                str2 = str;
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.y, newShipping.title);
                z3 = false;
            }
            if (z2) {
                ITracker.event().with(this.itemView.getContext()).pageElSn(7667421).impr().track();
            } else {
                com.xunmeng.pinduoduo.express.util.f.j(EventTrackSafetyUtils.with(this.itemView.getContext()), newShipping.titleTrackLog, false);
            }
            if (newShipping.titleUrl != null) {
                this.w.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.c.p.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f14764a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (com.android.efix.d.c(new Object[]{view}, this, f14764a, false, 21814).f1422a) {
                            return;
                        }
                        if (z2) {
                            ITracker.event().with(p.this.itemView.getContext()).pageElSn(7667421).click().track();
                        } else {
                            com.xunmeng.pinduoduo.express.util.f.j(EventTrackSafetyUtils.with(p.this.itemView.getContext()), newShipping.titleTrackLog, true);
                        }
                        RouterService.getInstance().builder(p.this.itemView.getContext(), newShipping.titleUrl).r();
                    }
                });
                if (newShipping.titleJumpText != null && !newShipping.titleJumpText.isEmpty()) {
                    this.C.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(((NewShipping.e) com.xunmeng.pinduoduo.aop_defensor.l.y(newShipping.titleJumpText, 0)).c));
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.B, K(newShipping.titleJumpText));
                    this.B.setVisibility(0);
                } else {
                    this.B.setVisibility(8);
                }
                this.C.setVisibility(0);
            } else {
                this.C.setVisibility(8);
            }
            if (newShipping.imageUrl != null) {
                GlideUtils.with(this.itemView.getContext()).load(newShipping.imageUrl).into(this.x);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.x, 8);
            }
            if (newShipping.titleCountDownEndTime != null && this.A != null) {
                if (this.D < ScreenUtil.dip2px(360.0f) && !z3) {
                    this.A.setVisibility(8);
                    this.A.stopResetInterval();
                } else {
                    this.A.setCountDownListener(new CountDownListener() { // from class: com.xunmeng.pinduoduo.express.c.p.2

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f14765a;

                        @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                        public void onFinish() {
                            if (com.android.efix.d.c(new Object[0], this, f14765a, false, 21809).f1422a) {
                                return;
                            }
                            super.onFinish();
                            p.this.i("00:00:00", z3, str2);
                        }

                        @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                        public void onTick(long j, long j2) {
                            if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2)}, this, f14765a, false, 21821).f1422a) {
                                return;
                            }
                            super.onTick(j, j2);
                            p.this.i(p.this.j(newShipping.titleCountDownEndTime), z3, str2);
                        }
                    });
                    this.A.start(com.xunmeng.pinduoduo.aop_defensor.p.c(newShipping.titleCountDownEndTime), 200L);
                    this.A.setVisibility(0);
                }
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.w.getLayoutParams();
            com.xunmeng.pinduoduo.amui.flexibleview.a.a render = this.w.getRender();
            if (z) {
                f = 4.0f;
            } else {
                f = 0.0f;
            }
            render.ai(ScreenUtil.dip2px(f));
            if (z) {
                i = com.xunmeng.pinduoduo.express.d.a.f;
            } else {
                i = 0;
            }
            layoutParams.leftMargin = i;
            layoutParams.rightMargin = z ? com.xunmeng.pinduoduo.express.d.a.f : 0;
            this.w.setLayoutParams(layoutParams);
            this.w.setVisibility(0);
            com.xunmeng.pinduoduo.express.util.f.b(this.itemView, true);
            return;
        }
        com.xunmeng.pinduoduo.express.util.f.b(this.itemView, false);
    }

    private void I(final NewShipping newShipping, boolean z) {
        TextPaint textPaint;
        int i;
        int i2;
        float f;
        int i3;
        int i4;
        if (com.android.efix.d.c(new Object[]{newShipping, new Byte(z ? (byte) 1 : (byte) 0)}, this, f14763a, false, 21830).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.express.util.f.b(this.itemView, true);
        MarqueeView marqueeView = this.b;
        if (marqueeView != null) {
            textPaint = marqueeView.getPaint();
        } else {
            textPaint = null;
        }
        FlexibleConstraintLayout flexibleConstraintLayout = this.q;
        if (flexibleConstraintLayout != null) {
            i = flexibleConstraintLayout.getPaddingLeft();
        } else {
            i = 0;
        }
        if (this.r != null) {
            i2 = (ScreenUtil.getDisplayWidth(this.itemView.getContext()) - (i * 2)) - this.r.getWidth();
        } else {
            i2 = 0;
        }
        if (new StaticLayout(newShipping.title, textPaint, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() > 1) {
            this.q.setOnClickListener(new View.OnClickListener(newShipping) { // from class: com.xunmeng.pinduoduo.express.c.q

                /* renamed from: a  reason: collision with root package name */
                private final NewShipping f14771a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    p.m(this.f14771a, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14771a = newShipping;
                }
            });
            View view = this.s;
            if (view != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
            }
        } else {
            this.q.setOnClickListener(null);
            View view2 = this.s;
            if (view2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
            }
        }
        this.q.setVisibility(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.q.getLayoutParams();
        com.xunmeng.pinduoduo.amui.flexibleview.a.a render = this.q.getRender();
        render.V(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060111));
        render.T(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060110));
        if (z) {
            f = 8.0f;
        } else {
            f = 0.0f;
        }
        render.ai(ScreenUtil.dip2px(f));
        if (z) {
            i3 = com.xunmeng.pinduoduo.express.d.a.f;
        } else {
            i3 = 0;
        }
        layoutParams.leftMargin = i3;
        if (z) {
            i4 = com.xunmeng.pinduoduo.express.d.a.f;
        } else {
            i4 = 0;
        }
        layoutParams.rightMargin = i4;
        this.q.setLayoutParams(layoutParams);
        new ArrayList().add(newShipping.title);
        this.b.setTextSize(ScreenUtil.dip2px(14.0f));
        this.b.setScroll(false);
        if (this.b.getPaint().measureText(newShipping.title) > this.E) {
            this.b.setText(newShipping.title);
            ThreadPool.getInstance().postDelayTaskWithView(this.b, ThreadBiz.Search, "TvDelayMessage#SetScroll", new Runnable() { // from class: com.xunmeng.pinduoduo.express.c.p.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f14766a;

                @Override // java.lang.Runnable
                public void run() {
                    if (!com.android.efix.d.c(new Object[0], this, f14766a, false, 21810).f1422a && p.this.b != null) {
                        p.this.b.setScroll(true);
                    }
                }
            }, 2000L);
        } else {
            this.b.setTextSingle(newShipping.title);
        }
        if (!TextUtils.isEmpty(newShipping.imageUrl)) {
            ImageView imageView = this.d;
            if (imageView != null) {
                GlideUtils.with(imageView.getContext()).load(newShipping.imageUrl).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.express.c.p.4

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f14767a;

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                        com.android.efix.e c = com.android.efix.d.c(new Object[]{exc, obj, target, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f14767a, false, 21811);
                        if (c.f1422a) {
                            return ((Boolean) c.b).booleanValue();
                        }
                        if (p.this.e != null) {
                            p.this.e.setVisibility(0);
                        }
                        if (p.this.d != null) {
                            com.xunmeng.pinduoduo.aop_defensor.l.U(p.this.d, 8);
                        }
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj, obj2, target, new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f14767a, false, 21816);
                        if (c.f1422a) {
                            return ((Boolean) c.b).booleanValue();
                        }
                        if (p.this.e != null) {
                            p.this.e.setVisibility(8);
                        }
                        if (p.this.d != null) {
                            com.xunmeng.pinduoduo.aop_defensor.l.U(p.this.d, 0);
                        }
                        return false;
                    }
                }).build().into(this.d);
                return;
            }
            return;
        }
        IconSVGView iconSVGView = this.e;
        if (iconSVGView != null) {
            iconSVGView.setText(R.string.app_express_delay_icon);
        }
        this.e.setVisibility(0);
        ImageView imageView2 = this.d;
        if (imageView2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, 8);
        }
    }

    private void J(NewShipping newShipping, boolean z) {
        float f;
        int i;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{newShipping, new Byte(z ? (byte) 1 : (byte) 0)}, this, f14763a, false, 21835).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.express.util.f.b(this.itemView, true);
        this.c = newShipping.titleUrl;
        TextView textView = this.p;
        if (textView != null && this.o != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, newShipping.title);
            this.o.setVisibility(0);
            this.o.setOnClickListener(this.G);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.o.getLayoutParams();
            com.xunmeng.pinduoduo.amui.flexibleview.a.a T = this.o.getRender().V(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f0600fc)).T(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f0600fb));
            if (z) {
                f = 8.0f;
            } else {
                f = 0.0f;
            }
            T.ai(ScreenUtil.dip2px(f));
            if (z) {
                i = com.xunmeng.pinduoduo.express.d.a.f;
            } else {
                i = 0;
            }
            layoutParams.leftMargin = i;
            if (z) {
                i2 = com.xunmeng.pinduoduo.express.d.a.f;
            }
            layoutParams.rightMargin = i2;
            this.o.setLayoutParams(layoutParams);
        }
    }

    private static SpannableStringBuilder K(List<NewShipping.e> list) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f14763a, true, 21838);
        if (c.f1422a) {
            return (SpannableStringBuilder) c.b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i2 = 0;
            while (V.hasNext()) {
                NewShipping.e eVar = (NewShipping.e) V.next();
                String str = eVar.f14798a;
                if (str != null) {
                    spannableStringBuilder.append((CharSequence) str);
                    i += com.xunmeng.pinduoduo.aop_defensor.l.m(str);
                    if (eVar.c != null) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a(eVar.c)), i2, i, 33);
                    }
                    i2 += com.xunmeng.pinduoduo.aop_defensor.l.m(str);
                }
            }
        }
        return spannableStringBuilder;
    }

    private SpannableString L() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14763a, false, 21843);
        if (c.f1422a) {
            return (SpannableString) c.b;
        }
        SpannableString spannableString = new SpannableString(ImString.get(R.string.app_express_open_notify_text));
        spannableString.setSpan(new com.xunmeng.pinduoduo.express.view.d(this.itemView.getResources().getColor(R.color.pdd_res_0x7f060105), this.itemView.getResources().getColor(R.color.pdd_res_0x7f060104)) { // from class: com.xunmeng.pinduoduo.express.c.p.5

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14768a;

            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                if (com.android.efix.d.c(new Object[]{view}, this, f14768a, false, 21812).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
                    return;
                }
                p.this.k(view.getContext(), 98852, EventStat.Op.CLICK);
                PermissionManager.requestNotificationPermission(view.getContext(), null);
                com.xunmeng.pinduoduo.express.util.f.b(p.this.itemView, false);
                if (p.this.f != null) {
                    p.this.f.r = false;
                }
                com.xunmeng.pinduoduo.express.util.f.h();
            }
        }, spannableString.length() - 4, spannableString.length(), 33);
        return spannableString;
    }

    public void h(com.xunmeng.pinduoduo.express.interfaces.c cVar, NewShipping newShipping, boolean z, com.xunmeng.pinduoduo.express.a.b bVar, boolean z2) {
        if (com.android.efix.d.c(new Object[]{cVar, newShipping, new Byte(z ? (byte) 1 : (byte) 0), bVar, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f14763a, false, 21823).f1422a) {
            return;
        }
        if (newShipping != null && !z && !com.xunmeng.pinduoduo.express.util.a.y()) {
            this.g = cVar;
            this.f = bVar;
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.itemView.getLayoutParams();
            if (z2) {
                layoutParams.bottomMargin = com.xunmeng.pinduoduo.express.d.a.d;
            } else {
                layoutParams.bottomMargin = 0;
            }
            FlexibleConstraintLayout flexibleConstraintLayout = this.o;
            if (flexibleConstraintLayout != null && this.t != null && this.q != null && this.w != null) {
                flexibleConstraintLayout.setVisibility(8);
                this.t.setVisibility(8);
                this.q.setVisibility(8);
                this.w.setVisibility(8);
            }
            if (newShipping.titleType == 100 && !TextUtils.isEmpty(newShipping.title) && !TextUtils.isEmpty(newShipping.titleUrl)) {
                J(newShipping, z2);
            } else if ((newShipping.titleType == 200 || newShipping.titleType == 300) && !TextUtils.isEmpty(newShipping.title)) {
                I(newShipping, z2);
            } else if (TextUtils.isEmpty(newShipping.title) && (newShipping.titleRichText == null || newShipping.titleRichText.isEmpty())) {
                if (com.xunmeng.pinduoduo.express.util.c.f(this.itemView.getContext()) && z2) {
                    com.xunmeng.pinduoduo.express.a.b bVar2 = this.f;
                    if (bVar2 != null) {
                        bVar2.r = true;
                    }
                    k(this.itemView.getContext(), 98853, EventStat.Op.IMPR);
                    TextView textView = this.u;
                    if (textView != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, L());
                        this.u.setLinksClickable(true);
                        this.u.setHighlightColor(0);
                        this.u.setMovementMethod(com.xunmeng.pinduoduo.express.view.c.a());
                    }
                    IconSVGView iconSVGView = this.v;
                    if (iconSVGView != null) {
                        iconSVGView.setOnClickListener(this.F);
                    }
                    FrameLayout frameLayout = this.t;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(0);
                    }
                    layoutParams.bottomMargin = -com.xunmeng.pinduoduo.express.d.a.c;
                } else {
                    layoutParams.bottomMargin = 0;
                    com.xunmeng.pinduoduo.express.util.f.b(this.itemView, false);
                }
            } else {
                H(newShipping, z2);
            }
            this.itemView.setLayoutParams(layoutParams);
            return;
        }
        com.xunmeng.pinduoduo.express.util.f.b(this.itemView, false);
    }

    public void i(String str, boolean z, String str2) {
        CountDownTextView countDownTextView;
        if (!com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), str2}, this, f14763a, false, 21826).f1422a && (countDownTextView = this.A) != null) {
            if (z) {
                countDownTextView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str2));
                this.A.setText(str);
                return;
            }
            this.A.setText(ImString.getString((int) R.string.app_express_comma) + str);
        }
    }

    public String j(Long l) {
        long max;
        String valueOf;
        SimpleDateFormat simpleDateFormat;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{l}, this, f14763a, false, 21837);
        if (c.f1422a) {
            return (String) c.b;
        }
        long max2 = Math.max(com.xunmeng.pinduoduo.aop_defensor.p.c(l) - TimeStamp.getRealLocalTimeV2(), 0L) / 3600000;
        if (max2 < 10) {
            valueOf = "0" + max2;
        } else {
            valueOf = String.valueOf(max2);
        }
        new SimpleDateFormat(":mm:ss", Locale.CHINA).setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        String str = valueOf + simpleDateFormat.format(new Date(max));
        Logger.logI("ExpressNotificationHolder", "time: " + str, "0");
        return str;
    }

    public void k(Context context, int i, EventStat.Op op) {
        if (!com.android.efix.d.c(new Object[]{context, new Integer(i), op}, this, f14763a, false, 21844).f1422a && this.f != null) {
            NewEventTrackerUtils.with(context).pageElSn(i).append("goods_id", this.f.i).append("order_sn", this.f.k).op(op).track();
        }
    }

    public String l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14763a, false, 21846);
        if (c.f1422a) {
            return (String) c.b;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_sn", "10007");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "1334339");
        return new JSONObject(hashMap).toString();
    }

    public p(View view) {
        super(view);
        this.F = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.c.p.6

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14769a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.android.efix.d.c(new Object[]{view2}, this, f14769a, false, 21813).f1422a) {
                    return;
                }
                p.this.k(view2.getContext(), 98851, EventStat.Op.CLICK);
                com.xunmeng.pinduoduo.express.util.f.b(p.this.itemView, false);
                p.this.f.r = false;
                com.xunmeng.pinduoduo.express.util.f.h();
            }
        };
        this.G = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.c.p.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14770a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.android.efix.d.c(new Object[]{view2}, this, f14770a, false, 21815).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073kt", "0");
                p.this.k(view2.getContext(), 1334339, EventStat.Op.CLICK);
                if (com.xunmeng.pinduoduo.express.util.a.f() && p.this.g != null) {
                    com.xunmeng.pinduoduo.popup.j.w().b(com.xunmeng.pinduoduo.aop_defensor.r.a(p.this.c).buildUpon().appendQueryParameter("highlayer", "1").build().toString()).c("express_examine_coupon").d(p.this.l()).g(p.this.l()).l().s(new com.xunmeng.pinduoduo.popup.highlayer.e()).A(p.this.g.getActivity());
                    return;
                }
                PopupData popupData = new PopupData();
                popupData.setUrl(p.this.c);
                popupData.setStatData(p.this.l());
                com.xunmeng.pinduoduo.popup.i.a().e(view2.getContext(), popupData, null);
            }
        };
        this.q = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090482);
        this.b = (MarqueeView) view.findViewById(R.id.pdd_res_0x7f09185e);
        this.e = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a72);
        this.s = view.findViewById(R.id.pdd_res_0x7f090a74);
        this.r = view.findViewById(R.id.pdd_res_0x7f090e9c);
        this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a73);
        this.o = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0904b2);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f0911f1);
        this.t = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090742);
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f091a08);
        this.v = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090b6c);
        this.w = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f0906d2);
        this.x = (ImageView) view.findViewById(R.id.pdd_res_0x7f090fc2);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f091865);
        this.z = (TextView) view.findViewById(R.id.pdd_res_0x7f091866);
        this.A = (CountDownTextView) view.findViewById(R.id.pdd_res_0x7f091867);
        this.B = (TextView) view.findViewById(R.id.pdd_res_0x7f091864);
        this.C = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0915e1);
        int displayWidth = ScreenUtil.getDisplayWidth(view.getContext());
        this.D = displayWidth;
        this.E = displayWidth - n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(NewShipping newShipping, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073ku", "0");
        AlertDialogHelper.build(view.getContext()).showCloseBtn(true).content(newShipping.title).confirm(ImString.getString((int) R.string.app_express_delay_tip_dialog_confirm)).show();
    }
}
