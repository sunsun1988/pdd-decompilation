package com.xunmeng.pinduoduo.sku;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.widget.NestedScrollView;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.entity.GoodsDetailTransition;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.sku.n.a;
import com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN;
import com.xunmeng.pinduoduo.sku.view.RichCheckView;
import com.xunmeng.pinduoduo.sku.view.h;
import com.xunmeng.pinduoduo.sku.view.label.YellowLabelListView;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuIcon;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.sku_service.util.ISkuManager;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import com.xunmeng.pinduoduo.ui.widget.KeyboardAwareLinearLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bg extends com.xunmeng.pinduoduo.aop_defensor.o implements ISkuView, a, com.xunmeng.pinduoduo.sku.l.a, h.a {
    public static com.android.efix.a ak;
    protected LinearLayout aA;
    protected View aB;
    protected TextView aC;
    protected ViewGroup aD;
    protected EditText aE;
    protected NestedScrollView aF;
    protected GoodsNumberLayoutN aH;
    protected View aI;
    protected Activity aJ;
    protected aj aK;
    protected boolean aL;
    protected boolean aM;
    protected boolean aN;
    protected o aO;
    protected Map<String, String> aP;
    protected Map<String, List<SkuItem>> aQ;
    protected ICommentTrack aR;
    protected FrameLayout aS;
    protected View aT;
    protected String aU;
    protected int aV;
    protected int aW;
    protected String aX;
    protected int aY;
    protected SkuSection.SkuSizeRec aZ;
    protected ImageView al;
    protected TextView am;
    protected TextView an;
    protected TextView ao;
    protected FrameLayout ap;
    protected TextView at;
    protected TextView au;
    protected YellowLabelListView av;
    protected TextView aw;
    protected RecyclerView ax;
    protected TextView ay;
    protected RichCheckView az;
    private List<l> bD;
    private ae bE;
    private com.xunmeng.pinduoduo.goods.model.z bF;
    private boolean bG;
    private boolean bH;
    private Map<String, String> bI;
    private Map<String, String> bJ;
    private String bK;
    private String bL;
    private List<ISkuManager.d> bM;
    private ISkuManager bN;
    private long bO;
    private com.xunmeng.pinduoduo.sku.m.a bP;
    private com.xunmeng.pinduoduo.sku.j.d bQ;
    private View bR;
    private TextView bS;
    private View bT;
    private int bU;
    private com.xunmeng.pinduoduo.sku.view.h bV;
    private int bW;
    private final boolean bX;
    private int bY;
    private boolean bZ;
    protected int ba;
    protected View bb;
    protected View bc;
    protected View bd;
    protected boolean be;
    private LinearLayout ca;
    private TextView cb;

    /* renamed from: cc  reason: collision with root package name */
    private com.xunmeng.pinduoduo.sku.view.c f20885cc;
    private boolean cd;
    private int ce;

    public bg(Activity activity, int i) {
        this(activity, i, 0);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.sku.k_5");
    }

    private boolean cf(MotionEvent motionEvent, View view) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent, view}, this, ak, false, 22904);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
            return false;
        }
        int[] iArr = {0, 0};
        view.getLocationOnScreen(iArr);
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0);
        int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1);
        int height = view.getHeight() + b2;
        int width = view.getWidth() + b;
        if (motionEvent.getRawX() > b && motionEvent.getRawX() < width && motionEvent.getRawY() > b2 && motionEvent.getRawY() < height) {
            return false;
        }
        return true;
    }

    private void cg() {
        if (com.android.efix.d.c(new Object[0], this, ak, false, 22908).f1422a) {
            return;
        }
        this.aE = (EditText) this.aH.findViewById(R.id.pdd_res_0x7f09061d);
        View findViewById = this.aH.findViewById(R.id.pdd_res_0x7f090b43);
        if (findViewById != null) {
            findViewById.setContentDescription(ImString.getString((int) R.string.app_sku_decrease_number));
        }
        View findViewById2 = this.aH.findViewById(R.id.pdd_res_0x7f090b96);
        if (findViewById2 != null) {
            findViewById2.setContentDescription(ImString.getString((int) R.string.app_sku_increase_number));
        }
        EditText editText = this.aE;
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: com.xunmeng.pinduoduo.sku.bg.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f20886a;

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    if (com.android.efix.d.c(new Object[]{editable}, this, f20886a, false, 22882).f1422a) {
                        return;
                    }
                    bg.this.aH.f(true);
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }
            });
        }
    }

    private void ch(String str, SkuIcon skuIcon) {
        if (com.android.efix.d.c(new Object[]{str, skuIcon}, this, ak, false, 22956).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.view.b bVar = new com.xunmeng.pinduoduo.sku.view.b(this.aw, skuIcon);
        int b = bVar.b();
        ScreenUtil.dip2px(skuIcon.getHeight());
        int aj = aj();
        StringBuilder sb = new StringBuilder();
        CharSequence ellipsize = TextUtils.ellipsize(str, this.aw.getPaint(), aj - b, TextUtils.TruncateAt.END, false, new TextUtils.EllipsizeCallback() { // from class: com.xunmeng.pinduoduo.sku.bg.4
            @Override // android.text.TextUtils.EllipsizeCallback
            public void ellipsized(int i, int i2) {
            }
        });
        sb.append(ellipsize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb);
        String text = skuIcon.getText();
        String textSuffix = skuIcon.getTextSuffix();
        if (text == null) {
            text = com.pushsdk.a.d;
        }
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) text);
        if (textSuffix == null) {
            textSuffix = com.pushsdk.a.d;
        }
        append.append((CharSequence) textSuffix);
        spannableStringBuilder.setSpan(bVar, com.xunmeng.pinduoduo.aop_defensor.l.t(ellipsize), spannableStringBuilder.length(), 33);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.aw, spannableStringBuilder);
    }

    private void ci(String str, final SkuIcon skuIcon) {
        View.OnClickListener onClickListener;
        if (com.android.efix.d.c(new Object[]{str, skuIcon}, this, ak, false, 22961).f1422a) {
            return;
        }
        int dip2px = ScreenUtil.dip2px(skuIcon.getWidth());
        int dip2px2 = ScreenUtil.dip2px(skuIcon.getHeight());
        int aj = aj();
        StringBuilder sb = new StringBuilder();
        sb.append(TextUtils.ellipsize(str, this.aw.getPaint(), (aj - dip2px) - ScreenUtil.dip2px(4.0f), TextUtils.TruncateAt.END, false, new TextUtils.EllipsizeCallback() { // from class: com.xunmeng.pinduoduo.sku.bg.5
            @Override // android.text.TextUtils.EllipsizeCallback
            public void ellipsized(int i, int i2) {
            }
        }));
        boolean z = !TextUtils.isEmpty(skuIcon.getClickNotice());
        TextView textView = this.aw;
        GlideCenterImageSpan.a p = new GlideCenterImageSpan.a().n(skuIcon.getPictureUrl()).o(skuIcon.getClickUrl()).l(dip2px2).k(dip2px).q(ScreenUtil.dip2px(4.0f)).r(0).p(0);
        if (z) {
            onClickListener = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.sku.bg.6

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f20891a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (com.android.efix.d.c(new Object[]{view}, this, f20891a, false, 22886).f1422a) {
                        return;
                    }
                    AlertDialogHelper.build(bg.this.aw.getContext()).showCloseBtn(true).content(skuIcon.getClickNotice()).confirm(ImString.getString((int) R.string.app_sku_pre_sale_dialog_confirm_text)).show();
                }
            };
        } else {
            onClickListener = null;
        }
        GlideCenterImageSpan glideCenterImageSpan = new GlideCenterImageSpan(textView, p, onClickListener);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.setSpan(glideCenterImageSpan, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.aw, spannableStringBuilder);
    }

    private void ck(Iterator<String> it) {
        if (com.android.efix.d.c(new Object[]{it}, this, ak, false, 23021).f1422a) {
            return;
        }
        while (it.hasNext()) {
            String next = it.next();
            if (!TextUtils.isEmpty(next)) {
                cl(next, null);
            }
        }
    }

    private String cl(String str, Object obj) {
        String preload;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, obj}, this, ak, false, 23022);
        if (c.f1422a) {
            return (String) c.b;
        }
        Activity activity = this.aJ;
        if (activity != null && activity.isFinishing()) {
            return com.pushsdk.a.d;
        }
        String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.bJ, str);
        if (TextUtils.isEmpty(str2)) {
            GlideUtils.Builder imageCDNParams = GlideUtils.with(this.aJ).load(str).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN);
            int i = this.bU;
            GlideUtils.Builder diskCache = imageCDNParams.override(i, i).transform(new com.bumptech.glide.load.resource.bitmap.h(getContext())).memoryCache(true).diskCache(DiskCacheStrategy.ALL);
            if (obj instanceof ImageView) {
                preload = diskCache.build().into((ImageView) obj);
                PLog.logD(com.pushsdk.a.d, "\u0005\u00074WA\u0005\u0007%s", "0", preload);
            } else if (obj instanceof Target) {
                preload = diskCache.build().into((Target) obj);
            } else {
                preload = diskCache.build().preload();
            }
            str2 = preload;
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.bJ, str, str2);
        } else {
            GlideUtils.Builder imageCDNParams2 = GlideUtils.with(this.aJ).load(str2).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN);
            int i2 = this.bU;
            GlideUtils.Builder diskCache2 = imageCDNParams2.override(i2, i2).transform(new com.bumptech.glide.load.resource.bitmap.h(getContext())).memoryCache(true).fade().diskCache(DiskCacheStrategy.ALL);
            if (obj instanceof ImageView) {
                diskCache2.build().into((ImageView) obj);
                PLog.logD(com.pushsdk.a.d, "\u0005\u00074WB\u0005\u0007%s", "0", str2);
            } else if (obj instanceof Target) {
                diskCache2.build().into((Target) obj);
            }
        }
        return str2;
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void A(long j) {
        ae aeVar;
        if (!com.android.efix.d.c(new Object[]{new Long(j)}, this, ak, false, 22916).f1422a && (aeVar = this.bE) != null) {
            aeVar.m = j;
            this.bE.notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void B(final CharSequence charSequence) {
        if (com.android.efix.d.c(new Object[]{charSequence}, this, ak, false, 22926).f1422a) {
            return;
        }
        if (this.aK.ay()) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).post("SkuSelectWindowImpl#showPrice", new Runnable() { // from class: com.xunmeng.pinduoduo.sku.bg.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f20888a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f20888a, false, 22885).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(bg.this.am, charSequence);
                    bg.this.bn();
                }
            });
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.am, charSequence);
        if (com.xunmeng.pinduoduo.sku.n.c.m()) {
            com.xunmeng.pinduoduo.sku.n.c.l(this.am, 22.0f);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void C(int i, CharSequence charSequence, CharSequence charSequence2) {
        float displayWidth;
        int dip2px;
        if (com.android.efix.d.c(new Object[]{new Integer(i), charSequence, charSequence2}, this, ak, false, 22970).f1422a) {
            return;
        }
        if (i != 1 && i != 2 && i != 4 && i != 5) {
            if (i != 6) {
                this.at.setVisibility(8);
                this.au.setVisibility(8);
                this.ap.setVisibility(8);
            } else {
                this.at.setVisibility(8);
                this.au.setVisibility(0);
                this.au.setTextColor(-10987173);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.au, charSequence);
                this.ap.setVisibility(0);
            }
        } else {
            this.at.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.at, charSequence);
            this.at.setTextColor(-2085340);
            this.au.setVisibility(8);
            this.ap.setVisibility(0);
        }
        this.av.setVisibility(8);
        if (TextUtils.isEmpty(charSequence2)) {
            this.an.setVisibility(8);
            bg();
            return;
        }
        ((ViewGroup.MarginLayoutParams) this.an.getLayoutParams()).leftMargin = ScreenUtil.dip2px(6.0f);
        this.an.setTextColor(-2085340);
        if (com.xunmeng.pinduoduo.sku.n.c.m()) {
            com.xunmeng.pinduoduo.sku.n.c.l(this.an, 16.0f);
        } else {
            this.an.setTextSize(1, 14.0f);
        }
        if (this.aK.aA()) {
            displayWidth = ScreenUtil.getDisplayWidth(getContext()) - com.xunmeng.pinduoduo.util.ak.a(this.am);
            dip2px = ScreenUtil.dip2px(126.0f);
        } else {
            displayWidth = ScreenUtil.getDisplayWidth(getContext()) - com.xunmeng.pinduoduo.util.ak.a(this.am);
            dip2px = ScreenUtil.dip2px(153.0f);
        }
        if (((int) com.xunmeng.pinduoduo.util.ak.b(this.an, String.valueOf(charSequence2))) > ((int) (displayWidth - dip2px))) {
            this.an.setVisibility(8);
            TextView textView = this.ao;
            if (textView != null) {
                textView.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.ao, charSequence2);
                return;
            }
            return;
        }
        this.an.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.an, charSequence2);
        bg();
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void D(String str, SkuIcon skuIcon) {
        if (com.android.efix.d.c(new Object[]{str, skuIcon}, this, ak, false, 22928).f1422a) {
            return;
        }
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        if (skuIcon != null) {
            if (com.xunmeng.pinduoduo.sku.a.b.c() && !TextUtils.isEmpty(skuIcon.getText())) {
                ch(str, skuIcon);
            } else {
                ci(str, skuIcon);
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.aw, str);
            this.aw.setMovementMethod(null);
        }
        if (com.xunmeng.pinduoduo.sku.n.c.m()) {
            com.xunmeng.pinduoduo.sku.n.c.l(this.aw, 16.0f);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void D_(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, ak, false, 23063).f1422a) {
            return;
        }
        this.aK.D_(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void E(SkuItem skuItem, String str, String str2) {
        if (com.android.efix.d.c(new Object[]{skuItem, str, str2}, this, ak, false, 22981).f1422a) {
            return;
        }
        this.bL = str2;
        if (TextUtils.equals(str, this.bK)) {
            return;
        }
        this.bK = str;
        cl(str, this.al);
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void F(boolean z) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ak, false, 22983).f1422a) {
            return;
        }
        if (!z) {
            i = 8;
        }
        LinearLayout linearLayout = this.ca;
        if (linearLayout != null) {
            linearLayout.setVisibility(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void G(boolean z) {
        long currentNumber;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ak, false, 22985).f1422a) {
            return;
        }
        ae aeVar = this.bE;
        if (aeVar != null) {
            aeVar.notifyDataSetChanged();
        }
        if (this.aK != null) {
            this.aH.g();
            long A = this.aK.A();
            if (this.aK.k) {
                currentNumber = this.aK.d;
                if (z && currentNumber >= this.aK.n) {
                    this.aK.y();
                    return;
                }
            } else {
                currentNumber = this.aH.getCurrentNumber();
            }
            PLog.logI("SkuPresenterImpl", "SkuSelectWindow refresh  " + currentNumber + ":" + A, "0");
            if (currentNumber > A) {
                currentNumber = A;
            }
            this.aH.setMaxNumber(A);
            this.aH.b(currentNumber, true);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void H(Set<String> set) {
        if (!com.android.efix.d.c(new Object[]{set}, this, ak, false, 23016).f1422a && set != null && !set.isEmpty()) {
            ck(set.iterator());
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void I() {
        List<ISkuManager.d> list;
        if (!com.android.efix.d.c(new Object[0], this, ak, false, 23036).f1422a && (list = this.bM) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ISkuManager.d dVar = (ISkuManager.d) V.next();
                if (dVar != null) {
                    dVar.p();
                    dVar.r();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public boolean J(ISkuManager.c cVar) {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar}, this, ak, false, 23023);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<ISkuManager.d> list = this.bM;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ISkuManager.d dVar = (ISkuManager.d) V.next();
                if (dVar != null) {
                    if (dVar.b(cVar)) {
                        return true;
                    }
                    if (this.ce == R.id.pdd_res_0x7f091b86) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (dVar.q(cVar, i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public long L(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, this, ak, false, 23047);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        GoodsNumberLayoutN goodsNumberLayoutN = this.aH;
        if (goodsNumberLayoutN != null) {
            if (j < goodsNumberLayoutN.getMinNumber()) {
                j = this.aH.getMinNumber();
            } else if (j > this.aH.getMaxNumber()) {
                j = this.aH.getMaxNumber();
            }
            this.aH.b(j, true);
        }
        return j;
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void N(String str) {
        float f;
        aj ajVar;
        if (com.android.efix.d.c(new Object[]{str}, this, ak, false, 23053).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.sku.a.b.n() && (ajVar = this.aK) != null && ajVar.aE() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.aK.aE()) > 0) {
            this.az.setVisibility(0);
            this.aA.setVisibility(8);
            ViewGroup viewGroup = this.aD;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.az.b(false, com.pushsdk.a.d, this.aK.aE(), null, false);
            return;
        }
        this.aA.setVisibility(0);
        this.az.setVisibility(8);
        TextView textView = this.ay;
        if (!TextUtils.isEmpty(this.aK.q)) {
            str = this.aK.q;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        String str2 = this.aK.r;
        if (this.aD != null && this.aC != null) {
            if (TextUtils.isEmpty(str2)) {
                this.aD.setVisibility(8);
                this.aC.setVisibility(8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.aC, str2);
                this.aC.setVisibility(0);
                this.aD.setVisibility(0);
            }
        }
        if (com.xunmeng.pinduoduo.sku.n.c.m()) {
            TextView textView2 = this.ay;
            if (this.aK.az()) {
                f = 22.0f;
            } else {
                f = 19.0f;
            }
            com.xunmeng.pinduoduo.sku.n.c.l(textView2, f);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView, com.xunmeng.pinduoduo.sku.l.a
    public Window O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 23062);
        if (c.f1422a) {
            return (Window) c.b;
        }
        return getWindow();
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void Q(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, ak, false, 23084).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.bS.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.bT, 8);
            return;
        }
        this.bS.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.bT, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.bS, str);
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void R(long j, CombineGroup combineGroup) {
        int i;
        if (com.android.efix.d.c(new Object[]{new Long(j), combineGroup}, this, ak, false, 23085).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.sku.n.c.m()) {
            this.bV.g(j, combineGroup, false);
        }
        if (j <= 0) {
            i = R.string.app_sku_common_confirm_default;
        } else {
            i = R.string.app_sku_common_single_buy_default;
        }
        N(ImString.getString(i));
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void S(CharSequence charSequence, String str, int i) {
        if (com.android.efix.d.c(new Object[]{charSequence, str, new Integer(i)}, this, ak, false, 23088).f1422a) {
            return;
        }
        bg();
        if (TextUtils.isEmpty(charSequence)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.an, com.pushsdk.a.d);
            this.an.setVisibility(8);
            return;
        }
        if (!com.xunmeng.pinduoduo.sku.n.c.m()) {
            this.an.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.an.getLayoutParams()).leftMargin = ScreenUtil.dip2px(6.0f);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.an, charSequence);
        this.bW = 14;
        this.an.setTextColor(-10987173);
        if (com.xunmeng.pinduoduo.sku.n.c.m()) {
            com.xunmeng.pinduoduo.sku.n.c.l(this.an, 16.0f);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void T(List<com.xunmeng.pinduoduo.sku_service.entity.h> list) {
        int displayWidthV2;
        int dip2px;
        if (com.android.efix.d.c(new Object[]{list}, this, ak, false, 23096).f1422a) {
            return;
        }
        this.ap.setVisibility(0);
        this.at.setVisibility(8);
        this.au.setVisibility(8);
        this.av.setVisibility(0);
        if (this.aK.az()) {
            displayWidthV2 = ScreenUtil.getDisplayWidthV2(getContext()) - ScreenUtil.dip2px(24.0f);
            dip2px = bo();
        } else {
            displayWidthV2 = ScreenUtil.getDisplayWidthV2(getContext());
            dip2px = ScreenUtil.dip2px(122.0f);
        }
        this.av.a(list, displayWidthV2 - dip2px);
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void U(int i) {
        LinearLayoutManager linearLayoutManager;
        View findViewByPosition;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, ak, false, 23086).f1422a && i >= 0 && (linearLayoutManager = (LinearLayoutManager) this.ax.getLayoutManager()) != null && (findViewByPosition = linearLayoutManager.findViewByPosition(i)) != null) {
            this.aF.smoothScrollTo(0, (int) findViewByPosition.getY());
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void V() {
        com.xunmeng.pinduoduo.sku.m.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, ak, false, 23109).f1422a && (aVar = this.bP) != null) {
            aVar.k();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void W(int i) {
        com.xunmeng.pinduoduo.sku.j.d dVar;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, ak, false, 23087).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074X9\u0005\u0007%d", "0", Integer.valueOf(i));
        if (i != 0 && i != 1) {
            if (i == 2 && (dVar = this.bQ) != null) {
                dVar.d(this.aF);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.sku.m.a aVar = this.bP;
        if (aVar != null) {
            aVar.q(this.aF, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void X(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, ak, false, 23181).f1422a) {
            return;
        }
        TextView textView = (TextView) this.bb.findViewById(R.id.pdd_res_0x7f0918c2);
        View findViewById = this.bb.findViewById(R.id.pdd_res_0x7f090e79);
        if (textView != null && findViewById != null) {
            textView.setMaxWidth(ScreenUtil.getDisplayWidth(textView.getContext()) - ScreenUtil.dip2px(90.0f));
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku.bl

                /* renamed from: a  reason: collision with root package name */
                private final bg f20897a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f20897a.bs(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20897a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void Y() {
        aj ajVar;
        TextView textView;
        if (!com.android.efix.d.c(new Object[0], this, ak, false, 22931).f1422a && (ajVar = this.aK) != null && (textView = this.cb) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ajVar.N(textView));
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void Z(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, ak, false, 22937).f1422a && this.aK != null && this.f20885cc != null) {
            if (!TextUtils.isEmpty(str)) {
                this.cd = com.xunmeng.pinduoduo.sku.a.b.m();
            }
            if (this.cd) {
                this.f20885cc.e(str, str2);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void a(com.xunmeng.pinduoduo.goods.model.z zVar, com.xunmeng.pinduoduo.goods.model.aa aaVar, com.xunmeng.pinduoduo.interfaces.c cVar) {
        if (com.android.efix.d.c(new Object[]{zVar, aaVar, cVar}, this, ak, false, 22899).f1422a) {
            return;
        }
        this.bF = zVar;
        aj ajVar = this.aK;
        if (ajVar != null) {
            ajVar.v(zVar, aaVar, cVar);
            long j = this.aK.d;
            long A = this.aK.A();
            this.bO = A;
            GoodsNumberLayoutN goodsNumberLayoutN = this.aH;
            if (j <= 0) {
                j = 1;
            }
            goodsNumberLayoutN.d(1L, A, j, false, false, false);
        }
        this.aU = com.xunmeng.pinduoduo.sku.n.c.a(aaVar);
        this.aV = com.xunmeng.pinduoduo.sku.n.k.K(aaVar);
        this.aW = com.xunmeng.pinduoduo.sku.n.k.G(aaVar);
        this.aX = com.xunmeng.pinduoduo.sku.n.k.E(aaVar);
        this.aY = com.xunmeng.pinduoduo.sku.n.k.I(aaVar);
        this.aZ = com.xunmeng.pinduoduo.sku.n.k.C(aaVar);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void aG(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, ak, false, 23184).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.l.b.b(this, i);
    }

    public View aa(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, ak, false, 22902);
        if (c.f1422a) {
            return (View) c.b;
        }
        return LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c054c, (ViewGroup) null);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public com.xunmeng.pinduoduo.goods.model.aa aa() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 23064);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.model.aa) c.b;
        }
        return this.aK.aa();
    }

    public void ab(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, ak, false, 22905).f1422a) {
            return;
        }
        this.aT = view.findViewById(R.id.pdd_res_0x7f091e1c);
        this.bb = view.findViewById(R.id.pdd_res_0x7f0906b9);
        this.bd = view.findViewById(R.id.pdd_res_0x7f091dbd);
        this.bc = view.findViewById(R.id.pdd_res_0x7f091419);
        this.bV = new com.xunmeng.pinduoduo.sku.view.h((ViewGroup) view.findViewById(R.id.pdd_res_0x7f091eca), this);
        this.aS = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090722);
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090952);
        this.al = imageView;
        if (imageView != null) {
            imageView.setContentDescription(ImString.getString((int) R.string.app_sku_browse_large_image));
            this.al.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku.bh

                /* renamed from: a  reason: collision with root package name */
                private final bg f20894a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f20894a.bA(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20894a = this;
                }
            });
        }
        this.am = (TextView) view.findViewById(R.id.pdd_res_0x7f091b89);
        this.an = (TextView) view.findViewById(R.id.pdd_res_0x7f091894);
        this.ao = (TextView) view.findViewById(R.id.pdd_res_0x7f091895);
        this.ap = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09074e);
        this.at = (TextView) view.findViewById(R.id.pdd_res_0x7f091b7e);
        this.au = (TextView) view.findViewById(R.id.pdd_res_0x7f09185b);
        this.av = (YellowLabelListView) view.findViewById(R.id.pdd_res_0x7f09029e);
        this.aw = (TextView) view.findViewById(R.id.pdd_res_0x7f091b8a);
        this.ax = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091328);
        this.bR = view.findViewById(R.id.pdd_res_0x7f0900de);
        this.aH = (GoodsNumberLayoutN) view.findViewById(R.id.pdd_res_0x7f09080f);
        this.ca = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e6b);
        this.cb = (TextView) view.findViewById(R.id.pdd_res_0x7f091b65);
        cg();
        this.aF = (NestedScrollView) view.findViewById(R.id.pdd_res_0x7f0900c7);
        this.ay = (TextView) view.findViewById(R.id.pdd_res_0x7f091b83);
        this.az = (RichCheckView) view.findViewById(R.id.pdd_res_0x7f0912ee);
        this.aA = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f6b);
        this.aB = view.findViewById(R.id.pdd_res_0x7f091b84);
        this.aD = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091b85);
        this.aC = (TextView) view.findViewById(R.id.pdd_res_0x7f091b86);
        this.am.setFocusable(true);
        this.am.setFocusableInTouchMode(true);
        this.am.requestFocus();
        this.bS = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6c);
        this.f20885cc = new com.xunmeng.pinduoduo.sku.view.c((ViewGroup) view.findViewById(R.id.pdd_res_0x7f091265));
        this.bT = view.findViewById(R.id.pdd_res_0x7f090335);
        this.ay.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku.bi

            /* renamed from: a  reason: collision with root package name */
            private final bg f20895a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20895a.bz(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20895a = this;
            }
        });
        this.az.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku.bo

            /* renamed from: a  reason: collision with root package name */
            private final bg f20900a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20900a.by(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20900a = this;
            }
        });
        TextView textView = this.aC;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku.bp

                /* renamed from: a  reason: collision with root package name */
                private final bg f20901a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f20901a.bz(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20901a = this;
                }
            });
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090f6a);
        com.xunmeng.pinduoduo.sku.n.b.a(findViewById, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku.bq

            /* renamed from: a  reason: collision with root package name */
            private final bg f20902a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20902a.bi(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20902a = this;
            }
        });
        com.xunmeng.pinduoduo.sku.n.b.b(findViewById, ImString.getString((int) R.string.app_sku_close));
        com.xunmeng.pinduoduo.sku.n.b.a(view.findViewById(R.id.pdd_res_0x7f091418), new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku.br

            /* renamed from: a  reason: collision with root package name */
            private final bg f20903a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20903a.bi(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20903a = this;
            }
        });
        this.aO = o.g(view).e(new KeyboardAwareLinearLayout.OnKeyboardChangedListener(this) { // from class: com.xunmeng.pinduoduo.sku.bs

            /* renamed from: a  reason: collision with root package name */
            private final bg f20904a;

            @Override // com.xunmeng.pinduoduo.ui.widget.KeyboardAwareLinearLayout.OnKeyboardChangedListener
            public void onChanged(boolean z) {
                this.f20904a.bv(z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20904a = this;
            }
        });
        if (com.xunmeng.pinduoduo.sku.n.c.m()) {
            com.xunmeng.pinduoduo.sku.n.c.l(this.aE, 18.0f);
        }
        ac();
        aj ajVar = this.aK;
        if (ajVar != null) {
            ajVar.t = this.an;
        }
    }

    public void ac() {
        if (com.android.efix.d.c(new Object[0], this, ak, false, 23002).f1422a) {
            return;
        }
        int screenHeight = (int) ScreenUtil.getScreenHeight();
        int dip2px = ScreenUtil.dip2px(510.0f);
        View view = this.aT;
        if (view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = this.aT.getLayoutParams();
            if (screenHeight < dip2px) {
                layoutParams.height = screenHeight - ScreenUtil.dip2px(430.0f);
            } else {
                layoutParams.height = screenHeight - dip2px;
            }
            if (this.be) {
                layoutParams.height = (int) (screenHeight * 0.1f);
                this.aT.setLayoutParams(layoutParams);
            }
        }
    }

    public void ad() {
        if (com.android.efix.d.c(new Object[0], this, ak, false, 22909).f1422a) {
            return;
        }
        this.aH.setOnChangedListener(this.aK);
        this.aH.e(2, true);
        this.aK.w(1L);
        this.bD = new LinkedList();
        ae aeVar = new ae(R.layout.pdd_res_0x7f0c0548, this.aJ, this);
        this.bE = aeVar;
        this.ax.setAdapter(aeVar);
        this.ax.setLayoutManager(new LinearLayoutManager(getContext()));
        this.ax.setNestedScrollingEnabled(false);
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.xunmeng.pinduoduo.sku.bg.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20887a;

            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{dialogInterface, new Integer(i), keyEvent}, this, f20887a, false, 22884);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (i == 4 && keyEvent.getAction() == 1) {
                    bg.this.bj();
                }
                return false;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String ag(SkuItem skuItem) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuItem}, this, ak, false, 23123);
        if (c.f1422a) {
            return (String) c.b;
        }
        aj ajVar = this.aK;
        if (ajVar != null) {
            return ajVar.ag(skuItem);
        }
        return null;
    }

    public int aj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 22962);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return ScreenUtil.getDisplayWidth(getContext()) - ScreenUtil.dip2px(122.0f);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String aq() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 23069);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.aK.aq();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String ar() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 23078);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.aK.ar();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String as() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 23079);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.aK.as();
    }

    @Override // com.xunmeng.pinduoduo.sku.view.h.a
    public void bC() {
        if (com.android.efix.d.c(new Object[0], this, ak, false, 23187).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.view.j.a(this);
    }

    public void bf(Activity activity) {
        if (com.android.efix.d.c(new Object[]{activity}, this, ak, false, 22901).f1422a) {
            return;
        }
        this.aJ = activity;
        this.aI = aa(activity);
        this.aK = new aj(this.aJ, this);
        setContentView(this.aI);
        ab(this.aI);
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(18);
            window.setWindowAnimations(0);
            ViewGroup.LayoutParams layoutParams = this.aI.getLayoutParams();
            layoutParams.width = ScreenUtil.getDisplayWidth(getContext());
            this.aI.setLayoutParams(layoutParams);
            window.setGravity(80);
        }
        this.aR = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);
        this.bU = ScreenUtil.getDisplayWidth(getContext()) / 3;
        ad();
    }

    public void bg() {
        TextView textView;
        if (com.android.efix.d.c(new Object[0], this, ak, false, 22974).f1422a || (textView = this.ao) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public void bh() {
        if (com.android.efix.d.c(new Object[0], this, ak, false, 22994).f1422a) {
            return;
        }
        if (getWindow() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getWindow().getDecorView(), AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
            ofFloat.setDuration(300L);
            ofFloat.start();
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.aI, "translationY", ScreenUtil.getDisplayHeight(), 0.0f);
        ofFloat2.setDuration(300L);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku.bg.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                bg.this.aN = false;
                bg.this.aL = true;
                bg.this.aM = false;
            }
        });
        ofFloat2.start();
    }

    public void bi(View view) {
        String str;
        if (com.android.efix.d.c(new Object[]{view}, this, ak, false, 23004).f1422a) {
            return;
        }
        dismiss();
        bj();
        List<ISkuManager.d> list = this.bM;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ISkuManager.d dVar = (ISkuManager.d) V.next();
                if (dVar != null) {
                    dVar.d();
                }
            }
        }
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap("sku_btn", "close_btn");
        com.xunmeng.pinduoduo.goods.model.z zVar = this.bF;
        if (zVar != null) {
            str = String.valueOf(zVar.getHasLocalGroup());
        } else {
            str = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "has_local_group", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_el_sn", "98835");
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "sku_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aK.g).h(bt.f20905a).h(bu.f20906a).j(com.pushsdk.a.d));
        ICommentTrack iCommentTrack = this.aR;
        if (iCommentTrack != null && iCommentTrack.getExtraParams() != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "exps", this.aR.getExtraParams());
        }
        EventTrackSafetyUtils.trackEvent(this.aJ, EventStat.Event.GOODS_SKU_BTN_CLICK, pageMap);
    }

    public void bj() {
        List<ISkuManager.d> list;
        if (!com.android.efix.d.c(new Object[0], this, ak, false, 23005).f1422a && (list = this.bM) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ISkuManager.d dVar = (ISkuManager.d) V.next();
                if (dVar != null) {
                    dVar.k();
                }
            }
        }
    }

    /* renamed from: bk */
    public void bz(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, ak, false, 23006).f1422a) {
            return;
        }
        if (view != null) {
            this.ce = view.getId();
        } else {
            this.ce = 0;
        }
        if (this.aL) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074W2", "0");
            this.aK.ad();
            Map<String, String> map = this.aP;
            if (map == null) {
                map = NewEventTrackerUtils.getPageMap("sku_btn", "confirm_btn");
            }
            if (this.bX && this.ce == R.id.pdd_res_0x7f091b86) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "page_el_sn", "8243075");
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "page_el_sn", "98834");
            }
            ICommentTrack iCommentTrack = this.aR;
            if (iCommentTrack != null && iCommentTrack.getExtraParams() != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "exps", this.aR.getExtraParams());
            }
            EventTrackSafetyUtils.trackEvent(this.aJ, EventStat.Event.GOODS_SKU_BTN_CLICK, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONArray bl(List<com.xunmeng.pinduoduo.sku.c.b> list) {
        com.xunmeng.pinduoduo.sku_service.entity.a priceDisplay;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, ak, false, 23008);
        if (c.f1422a) {
            return (JSONArray) c.b;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.sku.c.b bVar = (com.xunmeng.pinduoduo.sku.c.b) V.next();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, bVar.f20909a);
                jSONObject.put("label", bVar.b);
                jSONObject.put("price", bVar.c);
                SkuEntity skuEntity = bVar.d;
                aj ajVar = this.aK;
                if (ajVar != null && !ajVar.e && skuEntity != null && (priceDisplay = skuEntity.getPriceDisplay()) != null) {
                    try {
                        jSONObject.put("price_display", new JSONObject(JSONFormatUtils.toJson(priceDisplay)));
                    } catch (Exception e) {
                        Logger.e("SkuSelectWindowImpl", e);
                    }
                }
                jSONObject.put("share_label", bVar.e);
                jSONObject.put("sku_id", bVar.f);
                jSONArray.put(jSONObject);
            } catch (JSONException unused) {
            }
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONObject bm(JSONArray jSONArray, int i, int i2, boolean z, boolean z2, boolean z3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONArray, new Integer(i), new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, ak, false, 23013);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("browse_items", jSONArray);
            jSONObject.put("current_index", i);
            if (i2 != 0) {
                jSONObject.put("identify", i2);
            }
            jSONObject.put("show_indicator", z);
            jSONObject.put("show_label", z2);
            jSONObject.put("is_loop", z3);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public int bo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 23095);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int measuredWidth = this.aH.getMeasuredWidth();
        if (measuredWidth == 0) {
            this.aH.measure(0, 0);
            measuredWidth = this.aH.getMeasuredWidth();
        }
        return measuredWidth + ScreenUtil.dip2px(49.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void bp(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        if (com.android.efix.d.c(new Object[]{aaVar}, this, ak, false, 23107).f1422a) {
            return;
        }
        if (this.bP == null) {
            this.bP = new com.xunmeng.pinduoduo.sku.m.a(getOwnerActivity(), this.aI, this.aK);
        }
        this.bP.j(aaVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void bq(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        if (com.android.efix.d.c(new Object[]{aaVar}, this, ak, false, 23108).f1422a) {
            return;
        }
        if (this.bQ == null) {
            this.bQ = new com.xunmeng.pinduoduo.sku.j.d(getOwnerActivity(), this.aI, this.aK);
        }
        this.bQ.c(aaVar);
    }

    @Override // com.xunmeng.pinduoduo.sku.view.h.a
    public void br(final CombineGroup combineGroup) {
        if (com.android.efix.d.c(new Object[]{combineGroup}, this, ak, false, 23171).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.a.b(this.am, 1, 0, CommandConfig.VIDEO_DUMP, new a.InterfaceC0859a(this, combineGroup) { // from class: com.xunmeng.pinduoduo.sku.bj
            private final bg b;
            private final CombineGroup c;

            @Override // com.xunmeng.pinduoduo.sku.n.a.InterfaceC0859a
            public void a() {
                this.b.bu(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = combineGroup;
            }
        });
        com.xunmeng.pinduoduo.sku.n.a.c(this.ay, -1, 16777215, CommandConfig.VIDEO_DUMP, null);
        this.bV.k();
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).postDelayed("SkuSelectWindowImpl#checkoutPinGroup", new Runnable(this) { // from class: com.xunmeng.pinduoduo.sku.bk

            /* renamed from: a  reason: collision with root package name */
            private final bg f20896a;

            @Override // java.lang.Runnable
            public void run() {
                this.f20896a.bt();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20896a = this;
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bv(boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074Xb\u0005\u0007%s", "0", String.valueOf(z));
        View view = this.aB;
        int i = 8;
        if (view != null) {
            if (z) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            } else {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).post("SkuSelectWindowImpl#KeyboardAwareLinearLayout.OnKeyboardChangedListener.onChanged", new Runnable(this) { // from class: com.xunmeng.pinduoduo.sku.bm

                    /* renamed from: a  reason: collision with root package name */
                    private final bg f20898a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f20898a.bx();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20898a = this;
                    }
                });
            }
        }
        this.bV.m(z);
        if (this.bV.f) {
            com.xunmeng.pinduoduo.sku.view.h hVar = this.bV;
            if (!z) {
                i = 0;
            }
            hVar.l(i);
        }
        if (z) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).post("SkuSelectWindowImpl#KeyboardAwareLinearLayout.OnKeyboardChangedListener.onChanged", new Runnable(this) { // from class: com.xunmeng.pinduoduo.sku.bn

                /* renamed from: a  reason: collision with root package name */
                private final bg f20899a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20899a.bw();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20899a = this;
                }
            });
            Q(com.pushsdk.a.d);
            return;
        }
        EditText editText = this.aE;
        if (editText != null) {
            editText.clearFocus();
            this.aE.setCursorVisible(false);
        }
        aj ajVar = this.aK;
        if (ajVar != null) {
            Q(ajVar.L());
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void d(GoodsDetailTransition goodsDetailTransition) {
        if (com.android.efix.d.c(new Object[]{goodsDetailTransition}, this, ak, false, 22992).f1422a || !com.xunmeng.pinduoduo.sku.n.o.a(this.aJ)) {
            return;
        }
        aj ajVar = this.aK;
        if (ajVar != null) {
            ajVar.E(goodsDetailTransition, this.bI);
            if (this.aK.g != null && this.aK.g.G() > 130) {
                this.be = com.xunmeng.pinduoduo.sku.a.b.o();
            }
        }
        if (!this.aL && !this.aM) {
            this.aM = true;
            show();
            bh();
            EventTrackSafetyUtils.with(this.aJ).pageElSn(398684).impr().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        com.xunmeng.pinduoduo.sku.view.c cVar;
        if (com.android.efix.d.c(new Object[0], this, ak, false, 23003).f1422a) {
            return;
        }
        if (this.ba != 0) {
            super.dismiss();
        } else if (this.aN) {
        } else {
            this.aN = true;
            if (com.xunmeng.pinduoduo.sku.a.b.n()) {
                this.aK.J();
            }
            if (com.xunmeng.pinduoduo.sku.a.b.l() && (cVar = this.f20885cc) != null) {
                cVar.f();
            }
            if (this.az.getVisibility() == 0) {
                this.az.setPause(true);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074VB", "0");
            Message0 message0 = new Message0(BotMessageConstants.GOODS_DETAIL_DIALOG_SHOW);
            message0.put("show", true);
            Activity activity = this.aJ;
            if (activity != null) {
                message0.put("hashcode", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(activity)));
            }
            MessageCenter.getInstance().send(message0);
            this.aI.startAnimation(AnimationUtils.loadAnimation(NewBaseApplication.getContext(), R.anim.pdd_res_0x7f01005f));
            if (getWindow() != null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getWindow().getDecorView(), AnimationItem.TYPE_ALPHA, 1.0f, 0.0f);
                ofFloat.setDuration(300L);
                ofFloat.start();
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.aI, "translationY", 0.0f, ScreenUtil.getDisplayHeight());
            ofFloat2.setDuration(300L);
            ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku.bg.8

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f20893a;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (com.android.efix.d.c(new Object[]{animator}, this, f20893a, false, 22887).f1422a) {
                        return;
                    }
                    bg.this.aL = false;
                    if (com.xunmeng.pinduoduo.sku.n.o.a(bg.this.getContext())) {
                        bg.super.dismiss();
                    }
                }
            });
            ofFloat2.start();
            com.xunmeng.pinduoduo.basekit.util.v.a(this.aJ, this.aI);
            List<ISkuManager.d> list = this.bM;
            if (list != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    ISkuManager.d dVar = (ISkuManager.d) V.next();
                    if (dVar != null) {
                        dVar.c();
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        EditText editText;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, ak, false, 22903);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        o oVar = this.aO;
        if (oVar != null && oVar.c && (editText = this.aE) != null && cf(motionEvent, editText)) {
            com.xunmeng.pinduoduo.basekit.util.v.a(getContext(), this.aI);
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            PLog.w("SkuSelectWindowImpl", e);
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void e() {
        if (com.android.efix.d.c(new Object[0], this, ak, false, 22993).f1422a) {
            return;
        }
        dismiss();
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void f(ISkuManager.d dVar, ISkuManager iSkuManager) {
        if (com.android.efix.d.c(new Object[]{dVar, iSkuManager}, this, ak, false, 23043).f1422a) {
            return;
        }
        this.bN = iSkuManager;
        if (dVar == null) {
            return;
        }
        if (this.bM == null) {
            this.bM = new LinkedList();
        }
        if (!this.bM.contains(dVar)) {
            this.bM.add(dVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public SkuEntity g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 23045);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        aj ajVar = this.aK;
        if (ajVar != null) {
            return ajVar.ak();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void j() {
        View view;
        if (!com.android.efix.d.c(new Object[0], this, ak, false, 23097).f1422a && (view = this.aI) != null && view.getLayoutParams() != null) {
            this.aI.getLayoutParams().width = ScreenUtil.getDisplayWidth(getContext());
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void k(boolean z) {
        aj ajVar;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ak, false, 23099).f1422a && (ajVar = this.aK) != null) {
            ajVar.an(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void o(List<String> list, String str) {
        aj ajVar;
        if (!com.android.efix.d.c(new Object[]{list, str}, this, ak, false, 23100).f1422a && (ajVar = this.aK) != null) {
            ajVar.ao(list, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void q(LinkedList<Pair<String, String>> linkedList) {
        if (com.android.efix.d.c(new Object[]{linkedList}, this, ak, false, 23142).f1422a) {
            return;
        }
        this.aK.au(linkedList);
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public int r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 23143);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aT).h(bv.f20907a).j(null);
        if (layoutParams != null) {
            return layoutParams.height;
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        if (com.android.efix.d.c(new Object[0], this, ak, false, 22995).f1422a || !com.xunmeng.pinduoduo.sku.n.o.a(this.aJ)) {
            return;
        }
        super.show();
        if (com.xunmeng.pinduoduo.sku.a.b.d()) {
            ac();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Vz", "0");
        Message0 message0 = new Message0(BotMessageConstants.GOODS_DETAIL_DIALOG_SHOW);
        message0.put("show", false);
        Activity activity = this.aJ;
        if (activity != null) {
            message0.put("hashcode", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(activity)));
        }
        MessageCenter.getInstance().send(message0);
        o oVar = this.aO;
        if (oVar != null) {
            oVar.f();
        }
        EditText editText = this.aE;
        if (editText != null) {
            editText.clearFocus();
        }
        List<ISkuManager.d> list = this.bM;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ISkuManager.d dVar = (ISkuManager.d) V.next();
                if (dVar != null) {
                    dVar.e();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public Map<String, SkuItem> t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 23158);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return this.aK.ax();
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public Bitmap u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 23166);
        if (c.f1422a) {
            return (Bitmap) c.b;
        }
        return com.xunmeng.pinduoduo.sku.n.k.w(this.aI);
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public CharSequence v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 23025);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        TextView textView = this.am;
        if (textView != null) {
            return textView.getText();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public Map<String, List<SkuItem>> w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ak, false, 23030);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return this.aK.aB();
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void x() {
        if (com.android.efix.d.c(new Object[0], this, ak, false, 23031).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074WD", "0");
        if (this.az.getVisibility() == 0) {
            this.az.setPause(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void y() {
        if (com.android.efix.d.c(new Object[0], this, ak, false, 23034).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074WE", "0");
        if (this.az.getVisibility() == 0) {
            this.az.setPause(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void z(List<String> list, Map<String, List<SkuItem>> map, boolean z) {
        int u;
        if (com.android.efix.d.c(new Object[]{list, map, new Byte(z ? (byte) 1 : (byte) 0)}, this, ak, false, 22910).f1422a) {
            return;
        }
        if (this.bD == null) {
            this.bD = new LinkedList();
        }
        if (this.bD.isEmpty()) {
            if (list == null) {
                u = 0;
            } else {
                u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            }
            for (int i = 0; i < u; i++) {
                this.bD.add(new l(this.aJ, this.aK));
            }
        }
        this.aQ = map;
        ae aeVar = this.bE;
        if (aeVar != null) {
            aeVar.b(list);
            this.bE.l = z;
            this.bE.p(map);
            this.bE.o(this.bD);
            this.bE.f = this.aU;
            this.bE.g = this.aV;
            this.bE.h = this.aW;
            this.bE.i = this.aX;
            this.bE.j = this.aY;
            this.bE.k = this.aZ;
        }
    }

    private void cj() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        String str;
        if (com.android.efix.d.c(new Object[0], this, ak, false, 23007).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(this.bK)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074W3\u0005\u0007%s", "0", this.bK);
            return;
        }
        LinkedList linkedList = new LinkedList();
        aj ajVar = this.aK;
        if (ajVar != null) {
            int W = ajVar.W(linkedList, this.bK, false);
            if (W == -1) {
                com.xunmeng.pinduoduo.aop_defensor.l.C(linkedList, 0, new com.xunmeng.pinduoduo.sku.c.b(this.bK, ImString.getString((int) R.string.app_sku_default_goods_tip), null));
            }
            i = W;
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.q(this.aK);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.C(linkedList, 0, new com.xunmeng.pinduoduo.sku.c.b(this.bK, this.bL, null));
            i = 0;
            i2 = 0;
        }
        HashMap hashMap = new HashMap(1);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, com.pushsdk.a.d, (EasyTransitionOptions.ViewAttrs) com.xunmeng.pinduoduo.aop_defensor.l.z(EasyTransitionOptions.a(this.al), 0));
        EventTrackSafetyUtils.with(this.aJ).pageElSn(398684).click().track();
        JSONArray bl = bl(linkedList);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 1) {
            z = true;
        } else {
            z = false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject bm = bm(bl, i, i2, z, true, z2);
        try {
            str = JSONFormatUtils.toJson(hashMap);
        } catch (Exception unused) {
            str = com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074W5\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList)));
        this.aJ.overridePendingTransition(0, 0);
        Bundle bundle = new Bundle();
        bundle.putString("photo_browse", bm.toString());
        bundle.putString("view_attrs", str);
        bundle.putString("start_label", com.pushsdk.a.d);
        bundle.putString("goods_name", this.aK.ap());
        bundle.putString("goods_id", this.aK.aq());
        bundle.putString("min_price", this.aK.at());
        bundle.putString("share_url", this.aK.av());
        Router.build("SkuPhotoBrowseActivity").with(bundle).anim(0, 0).go(this.aJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x020d A[EDGE_INSN: B:112:0x020d->B:97:0x020d ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0204 A[LOOP:1: B:63:0x0165->B:96:0x0204, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void bn() {
        /*
            Method dump skipped, instructions count: 563
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku.bg.bn():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bs(View view) {
        List<ISkuManager.d> list = this.bM;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ISkuManager.d dVar = (ISkuManager.d) V.next();
                if (dVar != null) {
                    dVar.l();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bw() {
        this.aF.scrollBy(0, ScreenUtil.dip2px(32.0f));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bx() {
        View view = this.aB;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public String h() {
        aj ajVar = this.aK;
        if (ajVar != null) {
            return ajVar.f;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public long i() {
        aj ajVar = this.aK;
        if (ajVar != null) {
            return ajVar.d;
        }
        return 1L;
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void l(boolean z) {
        aj ajVar = this.aK;
        if (ajVar != null) {
            ajVar.p = z;
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void m(String str) {
        aj ajVar = this.aK;
        if (ajVar != null) {
            ajVar.q = str;
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void n(String str) {
        aj ajVar = this.aK;
        if (ajVar != null) {
            ajVar.r = str;
        }
    }

    public bg(Activity activity, int i, int i2) {
        super(activity, i);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.aL = false;
        this.aM = false;
        this.aN = false;
        this.bG = false;
        this.bH = true;
        this.bJ = new HashMap(16);
        this.bO = 100000L;
        this.aV = 0;
        this.ba = 0;
        this.bW = 14;
        this.bX = com.xunmeng.pinduoduo.sku.a.b.g();
        this.bY = 0;
        this.bZ = false;
        this.cd = false;
        this.be = false;
        this.ce = 0;
        setOwnerActivity(activity);
        this.ba = i2;
        bf(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bA(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.bH) {
            cj();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bt() {
        if (!com.xunmeng.pinduoduo.util.x.a(getContext())) {
            return;
        }
        ActivityToastUtil.showActivityToastWithWindow(getContext(), O(), ImString.getString((int) R.string.app_sku_common_checkout_toast));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bu(CombineGroup combineGroup) {
        if (!com.xunmeng.pinduoduo.util.x.a(getContext())) {
            return;
        }
        this.aK.aw(combineGroup);
        N(ImString.getString((int) R.string.app_sku_common_confirm_default));
        com.xunmeng.pinduoduo.sku.n.a.c(this.ay, 16777215, -1, CommandConfig.VIDEO_DUMP, null);
        com.xunmeng.pinduoduo.sku.n.a.b(this.am, 0, 1, CommandConfig.VIDEO_DUMP, null);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void ae(Boolean bool, boolean z, SkuItem... skuItemArr) {
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void M(SkuItem skuItem) {
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String af(SkuItem skuItem) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void b(boolean z) {
        this.bH = z;
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void c(Map<String, String> map) {
        this.aP = map;
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void p(Map<String, String> map) {
        this.bI = map;
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void ah(Map<String, EasyTransitionOptions.ViewAttrs> map, SkuItem skuItem) {
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView
    public void K() {
    }

    @Override // com.xunmeng.pinduoduo.sku.ISkuView, com.xunmeng.pinduoduo.sku.l.a
    public View P() {
        return this.bb;
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public boolean ai() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public boolean s() {
        return this.aL;
    }
}
