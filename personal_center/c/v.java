package com.xunmeng.pinduoduo.personal_center.c;

import android.content.Context;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.personal_center.entity.OrderBannerData;
import com.xunmeng.pinduoduo.personal_center.entity.WalletInfo;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.pay.SafetyPayNumberView;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v extends RecyclerView.ViewHolder implements View.OnClickListener {
    private TextView c;
    private FlexibleTextView d;
    private FlexibleLinearLayout e;
    private View f;
    private View g;
    private WalletInfo h;
    private Context i;
    private FrameLayout j;
    private m k;

    public static boolean a(WalletInfo walletInfo) {
        if (walletInfo != null && (!TextUtils.isEmpty(walletInfo.getTitle()) || (com.xunmeng.pinduoduo.app_dynamic_view.e.e.b(walletInfo) && com.xunmeng.pinduoduo.app_dynamic_view.a.a.b(walletInfo.getDynamicTemplateEntity())))) {
            return true;
        }
        return false;
    }

    private Context m() {
        return this.itemView.getContext();
    }

    private void n(View view, DynamicViewEntity dynamicViewEntity, String str) {
        Logger.logI("WalletViewHolder", "abFixTemplateChange mPersonalDynamicViewHolder:" + this.k, "0");
        if (this.k == null) {
            this.k = new m();
        }
        com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> a2 = this.k.a(view, dynamicViewEntity);
        int displayWidth = ScreenUtil.getDisplayWidth(this.i);
        int b = com.xunmeng.pinduoduo.personal_center.util.i.a(dynamicViewEntity, new com.xunmeng.pinduoduo.app_dynamic_view.e.a(displayWidth, 0)).b();
        if (b == 0) {
            b = ScreenUtil.dip2px(49.0f);
        }
        a2.u(displayWidth, b);
        a2.bindData(dynamicViewEntity);
        new com.xunmeng.pinduoduo.app_dynamic_view.d.a(this.i, dynamicViewEntity, a2.af(), null, -1, str).track();
    }

    public void b(WalletInfo walletInfo, String str) {
        TextView textView;
        float f;
        String str2;
        String str3;
        if (walletInfo == null) {
            return;
        }
        this.j.setVisibility(8);
        View view = this.f;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
        if (com.xunmeng.pinduoduo.app_dynamic_view.e.e.b(walletInfo) && com.xunmeng.pinduoduo.app_dynamic_view.a.a.b(walletInfo.getDynamicTemplateEntity())) {
            DynamicTemplateEntity dynamicTemplateEntity = walletInfo.getDynamicTemplateEntity();
            String str4 = com.pushsdk.a.d;
            if (dynamicTemplateEntity != null) {
                str4 = dynamicTemplateEntity.getModuleSn();
                str3 = dynamicTemplateEntity.getTemplateSn();
                str2 = dynamicTemplateEntity.getTemplateUrl();
            } else {
                str2 = com.pushsdk.a.d;
                str3 = str2;
            }
            Logger.logI("WalletViewHolder", "dynamic templates wallet, module_sn:" + str4 + ", template_sn:" + str3 + ", file_url:" + str2, "0");
            this.j.setVisibility(0);
            n(this.j, walletInfo, str);
        } else if (!TextUtils.isEmpty(walletInfo.getTitle())) {
            if (this.g == null) {
                View inflate = ((ViewStub) this.itemView.findViewById(R.id.pdd_res_0x7f091ec9)).inflate();
                this.g = inflate;
                this.f = inflate.findViewById(R.id.pdd_res_0x7f09142b);
                this.c = (TextView) this.g.findViewById(R.id.pdd_res_0x7f091c63);
                this.d = (FlexibleTextView) this.g.findViewById(R.id.pdd_res_0x7f091c5e);
                this.e = (FlexibleLinearLayout) this.g.findViewById(R.id.pdd_res_0x7f091c5f);
                this.f.setOnClickListener(this);
            }
            Logger.logI("WalletViewHolder", "not dynamic templates wallet, wallet_title:" + walletInfo.getTitle(), "0");
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 0);
            this.h = walletInfo;
            int pageElSn = walletInfo.getPageElSn();
            if (pageElSn != 0) {
                ITracker.event().with(m()).pageElSn(pageElSn).impr().track();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, this.h.getTitle());
            if (com.xunmeng.pinduoduo.personal_center.util.e.m() && walletInfo.richSlogan != null && com.xunmeng.pinduoduo.aop_defensor.l.u(walletInfo.richSlogan) > 0) {
                if (Build.VERSION.SDK_INT >= 16) {
                    if (TextUtils.isEmpty(walletInfo.getButtonBgColor())) {
                        this.e.setBackground(null);
                        this.e.setPadding(0, 0, ScreenUtil.dip2px(4.0f), 0);
                    } else {
                        this.e.getRender().T(com.xunmeng.pinduoduo.util.r.b(walletInfo.getButtonBgColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#E02E24")));
                        this.e.getRender().ai(ScreenUtil.dip2px(12.5f));
                        this.e.setPadding(ScreenUtil.dip2px(8.0f), 0, ScreenUtil.dip2px(8.0f), 0);
                    }
                }
                this.d.setVisibility(8);
                this.e.setVisibility(0);
                this.e.removeAllViews();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(walletInfo.richSlogan);
                while (V.hasNext()) {
                    OrderBannerData.b bVar = (OrderBannerData.b) V.next();
                    if (bVar != null) {
                        if (bVar.f19176a == 1) {
                            if (com.xunmeng.pinduoduo.aop_defensor.l.R("wallet", bVar.h)) {
                                textView = new SafetyPayNumberView(m());
                            } else {
                                textView = new TextView(m());
                            }
                            textView.setIncludeFontPadding(false);
                            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, bVar.b);
                            textView.setTextColor(com.xunmeng.pinduoduo.util.r.b(bVar.d, -10987173));
                            if (bVar.c != 0) {
                                f = bVar.c;
                            } else {
                                f = 13.0f;
                            }
                            textView.setTextSize(1, f);
                            textView.setSingleLine();
                            textView.setMaxLines(1);
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                            this.e.addView(textView);
                        } else if (bVar.f19176a == 2 && !TextUtils.isEmpty(bVar.e)) {
                            ImageView imageView = new ImageView(this.itemView.getContext());
                            GlideUtils.with(this.itemView.getContext()).load(bVar.e).override(ScreenUtil.dip2px(bVar.f), ScreenUtil.dip2px(bVar.g)).into(imageView);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                            int dip2px = ScreenUtil.dip2px(1.0f);
                            layoutParams.rightMargin = dip2px;
                            layoutParams.leftMargin = dip2px;
                            this.e.addView(imageView, layoutParams);
                        }
                    }
                }
                return;
            }
            this.d.setVisibility(0);
            this.e.setVisibility(8);
            if (TextUtils.isEmpty(this.h.getEntranceText())) {
                this.d.setVisibility(8);
                return;
            }
            this.d.setText(this.h.getEntranceText());
            this.d.getRender().aI(com.xunmeng.pinduoduo.util.r.b(this.h.getEntranceTextColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#999999")));
            this.d.setVisibility(0);
            if (Build.VERSION.SDK_INT >= 16) {
                if (TextUtils.isEmpty(this.h.getButtonBgColor())) {
                    this.d.setBackground(null);
                    this.d.setPadding(0, 0, ScreenUtil.dip2px(4.0f), 0);
                    return;
                }
                this.d.getRender().T(com.xunmeng.pinduoduo.util.r.b(this.h.getButtonBgColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#E02E24")));
                this.d.getRender().ai(ScreenUtil.dip2px(12.5f));
                this.d.setPadding(ScreenUtil.dip2px(8.0f), 0, ScreenUtil.dip2px(8.0f), 0);
            }
        }
    }

    public v(View view) {
        super(view);
        l(view);
    }

    private void l(View view) {
        this.j = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090794);
        this.i = view.getContext();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        WalletInfo walletInfo;
        if (!aa.a() && view.getId() == R.id.pdd_res_0x7f09142b && (walletInfo = this.h) != null && !TextUtils.isEmpty(walletInfo.getUrl())) {
            Logger.logI("WalletViewHolder", "normal style wallet url:" + this.h.getUrl(), "0");
            NewEventTrackerUtils.with(m()).pageElSn(this.h.getPageElSn()).click().track();
            RouterService.getInstance().go(m(), this.h.getUrl(), null);
        }
    }
}
