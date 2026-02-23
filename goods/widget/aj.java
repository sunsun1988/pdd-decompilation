package com.xunmeng.pinduoduo.goods.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.util.am;
import com.xunmeng.pinduoduo.goods.widget.CountDownView;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aj extends com.xunmeng.pinduoduo.aop_defensor.o {
    @Deprecated
    private static Dialog p;

    /* renamed from: a  reason: collision with root package name */
    public FlexibleTextView f16259a;
    public com.xunmeng.pinduoduo.goods.model.m b;
    public boolean c;
    public Context d;
    public ImageView e;
    private View h;
    private TextView i;
    private ImageView j;
    private CombineGroup k;
    private View l;
    private View m;
    private View n;
    private Dialog o;
    private CountDownView q;

    private void r() {
        View inflate = LayoutInflater.from(this.d).inflate(R.layout.pdd_res_0x7f0c075f, (ViewGroup) null);
        this.n = inflate;
        setContentView(inflate);
        this.l = findViewById(R.id.pdd_res_0x7f09030a);
        this.h = findViewById(R.id.pdd_res_0x7f0913ca);
        this.m = findViewById(R.id.pdd_res_0x7f0904e8);
        this.i = (TextView) findViewById(R.id.tv_title);
        this.j = (ImageView) findViewById(R.id.pdd_res_0x7f0909c6);
        this.f16259a = (FlexibleTextView) findViewById(R.id.pdd_res_0x7f091925);
        this.q = (CountDownView) findViewById(R.id.pdd_res_0x7f09055b);
        this.e = (ImageView) findViewById(R.id.pdd_res_0x7f090a55);
        this.f16259a.setSelected(true);
        this.m.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.widget.aj.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073G7", "0");
                com.xunmeng.pinduoduo.goods.utils.track.b.b(aj.this.getContext()).b(4265024).n().p();
                if (aj.this.b != null) {
                    com.xunmeng.pinduoduo.goods.util.an.a(aj.this.b.f, aj.this.b.u());
                }
                aj.this.dismiss();
            }
        });
        if (ScreenUtil.px2dip(ScreenUtil.getDisplayWidth()) < 360) {
            this.h.getLayoutParams().width = ScreenUtil.dip2px(260.0f);
        }
    }

    private void s(final CombineGroup combineGroup, final com.xunmeng.pinduoduo.goods.model.m mVar) {
        String nickname = combineGroup.getNickname(0);
        int requireNum = combineGroup.getRequireNum();
        String charSequence = TextUtils.ellipsize(nickname, this.i.getPaint(), ScreenUtil.dip2px(150.0f), TextUtils.TruncateAt.END).toString();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.goods_detail_join_group_title_new), charSequence));
        if (com.xunmeng.pinduoduo.goods.util.j.bR() && !TextUtils.isEmpty(combineGroup.getButtonDesc())) {
            this.f16259a.setText(combineGroup.getButtonDesc());
        }
        long mills = DateUtil.getMills(com.xunmeng.pinduoduo.basekit.commonutil.b.b(combineGroup.getExpireTime()));
        if (mills > com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime())) {
            if (com.xunmeng.pinduoduo.goods.util.j.bR() && combineGroup.getEnhanceButtonTagIcon() != null) {
                if (combineGroup.getEnhanceButtonTagIcon() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.goods_detail_join_group_title_new), TextUtils.ellipsize(charSequence, this.i.getPaint(), com.xunmeng.pinduoduo.goods.utils.a.az, TextUtils.TruncateAt.END).toString()));
                    spannableStringBuilder.append((CharSequence) "，");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.goods_detail_can_group_buy_immediately), new Object[0]));
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#e02e24")), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new StyleSpan(1), length, spannableStringBuilder.length(), 33);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, spannableStringBuilder);
                }
                ImageView imageView = this.e;
                if (imageView != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
                    t(this.e, combineGroup.getEnhanceButtonTagIcon());
                }
            } else {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.e, 8);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ImString.getString(R.string.goods_detail_join_group_content, Integer.valueOf(requireNum)));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-2085340), 2, 3, 33);
            spannableStringBuilder2.setSpan(new StyleSpan(1), 2, 3, 33);
            this.q.b(spannableStringBuilder2).c(ImString.getString((int) R.string.goods_detail_join_group_content_right)).d(new CountDownView.b() { // from class: com.xunmeng.pinduoduo.goods.widget.aj.2
                @Override // com.xunmeng.pinduoduo.goods.widget.CountDownView.b, com.xunmeng.pinduoduo.goods.widget.CountDownView.a
                public void b() {
                    super.b();
                    aj.this.f16259a.setText(ImString.get(R.string.goods_detail_group_end_new));
                    aj.this.f16259a.setSelected(false);
                    com.xunmeng.pinduoduo.amui.flexibleview.a.b render = aj.this.f16259a.getRender();
                    render.T(com.xunmeng.pinduoduo.app_base_ui.helper.b.a(aj.this.d, "#FBE0DE", R.color.pdd_res_0x7f0602e4));
                    render.ai(com.xunmeng.pinduoduo.goods.utils.a.g);
                    com.xunmeng.pinduoduo.goods.utils.b.j(aj.this.e, 8);
                    aj.this.c = true;
                }
            }).e(mills);
        } else {
            this.f16259a.setText(ImString.get(R.string.goods_detail_group_end_new));
            this.f16259a.setSelected(false);
            com.xunmeng.pinduoduo.amui.flexibleview.a.b render = this.f16259a.getRender();
            render.T(com.xunmeng.pinduoduo.app_base_ui.helper.b.a(this.d, "#FBE0DE", R.color.pdd_res_0x7f0602e4));
            render.ai(com.xunmeng.pinduoduo.goods.utils.a.g);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ImString.getString(R.string.goods_detail_join_group_content, Integer.valueOf(requireNum)));
            spannableStringBuilder3.setSpan(new ForegroundColorSpan(-2085340), 2, 3, 33);
            spannableStringBuilder3.setSpan(new StyleSpan(1), 2, 3, 33);
            this.q.b(spannableStringBuilder3).c(ImString.getString((int) R.string.goods_detail_join_group_content_right));
            com.xunmeng.pinduoduo.goods.utils.b.j(this.e, 8);
        }
        GlideUtils.with(getContext()).load(combineGroup.getAvatar(0)).build().into(this.j);
        this.f16259a.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.widget.aj.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073G0", "0");
                if (com.xunmeng.pinduoduo.util.aa.a()) {
                    return;
                }
                if (aj.this.c) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073Gi", "0");
                    com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 60201, "is_expired", "isExpired is true");
                    return;
                }
                com.xunmeng.pinduoduo.goods.utils.track.b.b(aj.this.getContext()).b(4265023).n().p();
                com.xunmeng.pinduoduo.goods.util.am.a(aj.this.getOwnerActivity(), combineGroup, mVar, new am.a() { // from class: com.xunmeng.pinduoduo.goods.widget.aj.3.1
                    @Override // com.xunmeng.pinduoduo.goods.util.am.a
                    public void a() {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073FX", "0");
                        aj.this.dismiss();
                    }

                    @Override // com.xunmeng.pinduoduo.goods.util.am.a
                    public void b() {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073FY", "0");
                        aj.this.dismiss();
                    }
                });
            }
        });
        this.b = mVar;
        this.k = combineGroup;
    }

    private void t(ImageView imageView, com.xunmeng.pinduoduo.goods.entity.l lVar) {
        com.xunmeng.pinduoduo.goods.util.ay.m(imageView, com.xunmeng.pinduoduo.goods.utils.a.ak);
        com.xunmeng.pinduoduo.goods.util.ay.l(imageView, com.xunmeng.pinduoduo.goods.utils.a.v);
        GlideUtils.with(imageView.getContext()).load(lVar.n).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).memoryCache(true).into(imageView);
    }

    private void u() {
        this.n.startAnimation(com.xunmeng.pinduoduo.goods.util.t.a());
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Dialog dialog = p;
        if (dialog != null) {
            dialog.dismiss();
            p = null;
        }
        Dialog dialog2 = this.o;
        if (dialog2 != null) {
            dialog2.dismiss();
            this.o = null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073G8", "0");
        super.dismiss();
        this.q.g();
    }

    public aj(Context context, int i) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.c = false;
        if (context instanceof Activity) {
            setOwnerActivity((Activity) context);
        }
        this.d = context;
        r();
    }

    public aj(Context context, Dialog dialog) {
        this(context, (int) R.style.pdd_res_0x7f11021a);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.goods.widget.JoinGroupDialogV2");
        if (com.xunmeng.pinduoduo.goods.util.j.ak()) {
            this.o = dialog;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(Activity activity, CombineGroup combineGroup, com.xunmeng.pinduoduo.goods.model.m mVar, Dialog dialog) {
        if (!com.xunmeng.pinduoduo.goods.util.j.ak()) {
            p = dialog;
        }
        g(dialog, activity, combineGroup, mVar);
    }

    public static void g(Dialog dialog, Activity activity, CombineGroup combineGroup, com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (com.xunmeng.pinduoduo.util.x.a(activity) && combineGroup != null && combineGroup.getRequireNum() <= 1) {
            aj ajVar = new aj(activity, dialog);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.goods.widget.JoinGroupDialogV2");
            ajVar.s(combineGroup, mVar);
            try {
                ajVar.show();
                ajVar.u();
            } catch (Exception e) {
                Logger.e("JoinGroupDialogV2", e);
                com.xunmeng.pinduoduo.goods.m.a.c.a(ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, "join_group_dialog", e.toString());
            }
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (p != null && getWindow() != null) {
            getWindow().getDecorView().setBackgroundResource(R.color.pdd_res_0x7f060089);
        }
        if (this.o != null && getWindow() != null) {
            getWindow().getDecorView().setBackgroundResource(R.color.pdd_res_0x7f060089);
        }
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        super.show();
        Logger.logI("JoinGroupDialogV2", "show", "0");
        com.xunmeng.pinduoduo.goods.utils.track.b.b(getContext()).b(4265022).o().p();
    }
}
