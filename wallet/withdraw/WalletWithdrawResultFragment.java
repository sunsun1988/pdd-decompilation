package com.xunmeng.pinduoduo.wallet.withdraw;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.sa.aop.b;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ai;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.wallet.common.bean.RichTextData;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.network.g;
import com.xunmeng.pinduoduo.wallet.common.util.f;
import com.xunmeng.pinduoduo.wallet.common.util.n;
import com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper;
import com.xunmeng.pinduoduo.wallet.widget.yellowbar.MarqueeTextView;
import com.xunmeng.pinduoduo.wallet.withdraw.PropsBean;
import com.xunmeng.pinduoduo.wallet.withdraw.a;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WalletWithdrawResultFragment extends PDDFragment implements View.OnClickListener {
    private ai e;
    private PropsBean f;
    private MarqueeTextView g;
    private TextView h;
    private View i;
    private FlexibleTextView j;
    private ImageView k;
    private View l;
    private TextView m;
    private TextView n;
    private TextView o;
    private TextView p;
    @EventTrackInfo(key = "page_name", value = "balance_withdraw_finished")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "93924")
    private String pageSn;

    private static CharSequence q(List<a.b> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CollectionUtils.removeNull(list);
        Iterator V = l.V(list);
        int i = 0;
        while (V.hasNext()) {
            a.b bVar = (a.b) V.next();
            if (bVar.f25919a != null) {
                int m = l.m(bVar.f25919a) + i;
                spannableStringBuilder.append((CharSequence) bVar.f25919a).setSpan(new ForegroundColorSpan(r.b(bVar.b, -15395562)), i, m, 33);
                i = m;
            }
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(a aVar) {
        if (aVar.f25917a) {
            l.T(this.l, 0);
            a.c cVar = aVar.b;
            String str = com.pushsdk.a.d;
            if (cVar != null && cVar.d()) {
                a.C0943a c0943a = cVar.f25920a;
                if (c0943a != null && c0943a.d()) {
                    List<a.b> list = cVar.b;
                    if (list != null && !list.isEmpty()) {
                        l.O(this.h, q(list));
                        String str2 = cVar.c;
                        if (!TextUtils.isEmpty(str2)) {
                            GlideUtils.with(this).load(str2).into(this.k);
                        }
                        this.j.setText(c0943a.f25918a);
                        ITracker.event().with(getContext()).pageSection("4894588").pageElSn(4894590).impr().track();
                        if (c0943a.c == 1) {
                            str = c0943a.b;
                        } else if (c0943a.c == 0) {
                            str = new Uri.Builder().path("index.html").appendQueryParameter("index", "0").toString();
                        }
                        this.j.setTag(str);
                        this.j.setOnClickListener(this);
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Oe", "0");
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Od", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Oc", "0");
            return;
        }
        l.T(this.l, 8);
    }

    private String t(String str) {
        try {
            return String.format("¥%.2f", Double.valueOf(Double.parseDouble(str)));
        } catch (Exception e) {
            Logger.e("DDPay.WalletWithdrawResultFragment", e);
            return com.pushsdk.a.d;
        }
    }

    private void v(String str) {
        int i;
        if (this.g == null) {
            return;
        }
        boolean a2 = this.g.a(JSONFormatUtils.fromJson2List(str, RichTextData.class));
        MarqueeTextView marqueeTextView = this.g;
        if (a2) {
            i = 0;
        } else {
            i = 8;
        }
        marqueeTextView.setVisibility(i);
    }

    public void a() {
        n.h(null, new g().c("service_code", 100123), new com.xunmeng.pinduoduo.wallet.common.network.a<a>() { // from class: com.xunmeng.pinduoduo.wallet.withdraw.WalletWithdrawResultFragment.1
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseSuccess(int i, a aVar) {
                if (aVar != null && aVar.c()) {
                    WalletWithdrawResultFragment.this.r(aVar);
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ob", "0");
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseErrorWithAction(int i, HttpError httpError, a aVar, Action action) {
                String str;
                if (httpError != null) {
                    str = httpError.toString();
                } else {
                    str = com.pushsdk.a.d;
                }
                Logger.logI("DDPay.WalletWithdrawResultFragment", "error code is " + i + " msg " + str, "0");
            }
        });
    }

    public void b(List<PropsBean.WithdrawResult.Item> list) {
        if (list != null && l.u(list) == 2) {
            l.T(this.i, 0);
            PropsBean.WithdrawResult.Item item = (PropsBean.WithdrawResult.Item) f.a(list, 0);
            if (item == null) {
                return;
            }
            l.O(this.m, item.status_desc);
            l.O(this.n, item.content);
            PropsBean.WithdrawResult.Item item2 = (PropsBean.WithdrawResult.Item) f.a(list, 1);
            if (item2 == null) {
                return;
            }
            l.O(this.o, item2.status_desc);
            l.O(this.p, item2.content);
            if (!TextUtils.isEmpty(item2.content)) {
                final String str = item2.phone + com.pushsdk.a.d;
                if (!TextUtils.isEmpty(str)) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.xunmeng.pinduoduo.wallet.withdraw.WalletWithdrawResultFragment.3
                        @Override // android.text.style.ClickableSpan
                        public void onClick(View view) {
                            Context context = WalletWithdrawResultFragment.this.getContext();
                            if (context == null) {
                                return;
                            }
                            ITracker.event().with(context).pageSection("4894587").pageElSn(4894592).click().track();
                            Intent intent = new Intent("android.intent.action.DIAL", com.xunmeng.pinduoduo.aop_defensor.r.a("tel:" + str));
                            intent.setFlags(268435456);
                            b.a(context, intent, "com.xunmeng.pinduoduo.wallet.withdraw.WalletWithdrawResultFragment$3#onClick");
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public void updateDrawState(TextPaint textPaint) {
                            textPaint.setColor(-16289793);
                            textPaint.setUnderlineText(false);
                        }
                    };
                    this.p.setClickable(true);
                    String str2 = item2.content + " ";
                    spannableStringBuilder.append((CharSequence) str2).append((CharSequence) str);
                    spannableStringBuilder.setSpan(clickableSpan, l.m(str2), l.m(str2) + l.m(str), 33);
                    this.p.setMovementMethod(LinkMovementMethod.getInstance());
                    l.O(this.p, spannableStringBuilder);
                    return;
                }
                l.O(this.p, item2.content);
                return;
            }
            return;
        }
        l.T(this.i, 8);
    }

    private void s(View view) {
        ForwardProps forwardProps = getForwardProps();
        if (forwardProps != null) {
            this.f = PropsBean.e(forwardProps.getProps());
        }
        if (this.f == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075On", "0");
            finish();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).setBackgroundColor(R.color.pdd_res_0x7f060086);
        }
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091c67);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090c47);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0915a5);
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f0915a3);
        TextView textView3 = (TextView) view.findViewById(R.id.pdd_res_0x7f091c64);
        TextView textView4 = (TextView) view.findViewById(R.id.pdd_res_0x7f0915a4);
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f090795);
        View findViewById3 = view.findViewById(R.id.pdd_res_0x7f090796);
        this.g = (MarqueeTextView) view.findViewById(R.id.pdd_res_0x7f091f03);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091c65);
        this.j = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091c66);
        this.k = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c82);
        this.l = view.findViewById(R.id.pdd_res_0x7f0904da);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f091c69);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091c6b);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f091c6a);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f091c6c);
        if (this.f.d != null) {
            v(this.f.d.yellow_notice);
        }
        flexibleTextView.setOnClickListener(this);
        l.T(findViewById, 8);
        l.O(textView2, t(this.f.b));
        l.O(textView3, this.f.c);
        String str = this.f.f25913a;
        String u = u(this.f.b, str);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(u)) {
            l.O(textView4, t(str));
            l.O(textView, t(u));
            l.T(findViewById2, 0);
            l.T(findViewById3, 0);
        } else {
            l.T(findViewById2, 8);
            l.T(findViewById3, 8);
        }
        this.i = view.findViewById(R.id.pdd_res_0x7f090fb8);
        if (this.f.d != null) {
            b(this.f.d.status_list);
        }
        PddTitleBar pddTitleBar = (PddTitleBar) view.findViewById(R.id.pdd_res_0x7f091ef3);
        pddTitleBar.setTitle(ImString.getString((int) R.string.app_wallet_withdraw_title));
        pddTitleBar.setOnTitleBarListener(new PddTitleBarHelper.TitleBarListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.withdraw.WalletWithdrawResultFragment.2
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper.TitleBarListenerAdapter, com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onBack(View view2) {
                WalletWithdrawResultFragment.this.w();
            }
        });
    }

    private String u(String str, String str2) {
        try {
            return String.valueOf(Double.parseDouble(str) - Double.parseDouble(str2));
        } catch (Exception e) {
            Logger.e("DDPay.WalletWithdrawResultFragment", e);
            return com.pushsdk.a.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c06ed, viewGroup, false);
        s(inflate);
        a();
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ai aiVar = new ai(this, null);
        this.e = aiVar;
        aiVar.b();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091c67) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ITracker.event().with(activity).pageSection("4894589").pageElSn(4894591).click().track();
                activity.onBackPressed();
            }
        } else if (id == R.id.pdd_res_0x7f091c66) {
            Object tag = view.getTag();
            if (tag instanceof String) {
                ITracker.event().with(getContext()).pageSection("4894588").pageElSn(4894590).click().track();
                RouterService.getInstance().go(getContext(), (String) tag, null);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        super.onReceive(message0);
        ai aiVar = this.e;
        if (aiVar != null) {
            aiVar.a(message0);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }
}
