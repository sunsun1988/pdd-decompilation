package com.xunmeng.pinduoduo.app_default_home.newc;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_default_home.header.AbsHeaderViewHolder;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.l;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NewCZoneHongbaoViewHolder extends AbsHeaderViewHolder {
    private PDDFragment fragment;
    private ImageView goodsIv1;
    private ImageView goodsIv2;
    private View goodsLayout1;
    private View goodsLayout2;
    private TextView goodsName1;
    private TextView goodsName2;
    private TextView goodsPrice1;
    private TextView goodsPrice2;
    private JsonObject mData;
    private int mScreenWidth;
    private ImageView newUserPrivIv;
    private ImageView redEvnelopeIV;
    private TextView rmbSign1;
    private TextView rmbSign2;
    private RoundedImageView socialAvatar1;
    private RoundedImageView socialAvatar2;
    private ViewGroup socialLayout;
    private TextView socialTitle1;
    private TextView socialTitle2;
    private TextView title1;
    private TextView title2;

    private int getRealDimension(int i) {
        return (this.mScreenWidth * i) / 375;
    }

    private void resetLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.redEvnelopeIV.getLayoutParams();
        layoutParams.width = getRealDimension(109);
        layoutParams.height = getRealDimension(157);
        this.redEvnelopeIV.setLayoutParams(layoutParams);
        resetViewHeightWidth(this.goodsIv1);
        resetViewHeightWidth(this.goodsIv2);
    }

    public void bindData(JsonObject jsonObject) {
        com.google.gson.g k;
        if (jsonObject == null) {
            hideView();
            return;
        }
        showView();
        this.mData = jsonObject;
        int displayWidth = ScreenUtil.getDisplayWidth(this.fragment.getContext());
        if (this.mScreenWidth != displayWidth) {
            PLog.logI("NewCZoneViewHolder", "screen width changed = " + displayWidth + ", reset layout params", "0");
            this.mScreenWidth = displayWidth;
            resetLayoutParams();
        }
        if (l.m(jsonObject, "has_new_user_privilege")) {
            JsonObject g = l.g(jsonObject, "new_user_privilege");
            if (g != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.newUserPrivIv, 0);
                i.d(this.newUserPrivIv, l.q(g, "height"), l.q(g, "width"), this.mScreenWidth);
                displayImage(this.newUserPrivIv, l.j(g, "image_url"));
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.newUserPrivIv, 8);
        }
        if (l.m(jsonObject, "has_social")) {
            this.socialLayout.setVisibility(0);
            JsonObject g2 = l.g(jsonObject, "social_info");
            if (g2 != null) {
                com.google.gson.g k2 = l.k(g2, "avatars");
                if (k2 != null) {
                    displayImage(this.socialAvatar1, l.a.a(k2, 0));
                    displayImage(this.socialAvatar2, l.a.a(k2, 1));
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.socialTitle1, l.j(g2, "friend_tips"));
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.socialTitle2, l.j(g2, "goods_tips"));
            }
        } else {
            this.socialLayout.setVisibility(8);
        }
        JsonObject g3 = l.g(jsonObject, "header_info");
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.title1, l.j(g3, "title"));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.title2, l.j(g3, "tip"));
        setFakeBold(this.title1);
        displayImage(this.redEvnelopeIV, l.j(l.g(jsonObject, "red_envelope"), "image_url"));
        JsonObject g4 = l.g(jsonObject, "goods_info");
        if (g4 != null && (k = l.k(g4, "goods")) != null && k.f() > 0) {
            bindProduct(0, k, this.goodsLayout1, this.goodsIv1, this.goodsName1, this.goodsPrice1);
            bindProduct(1, k, this.goodsLayout2, this.goodsIv2, this.goodsName2, this.goodsPrice2);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.header.AbsHeaderViewHolder
    public void impr() {
        JsonObject jsonObject = this.mData;
        if (jsonObject == null) {
            return;
        }
        com.xunmeng.pinduoduo.app_default_home.header.c.m(jsonObject, this.fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$bindProduct$4$NewCZoneHongbaoViewHolder(int i, View view) {
        i.b(this.fragment, this.mData, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$0$NewCZoneHongbaoViewHolder(View view) {
        i.c(this.fragment, this.mData, "view_all");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$1$NewCZoneHongbaoViewHolder(View view) {
        PDDFragment pDDFragment = this.fragment;
        JsonObject jsonObject = this.mData;
        i.c(pDDFragment, jsonObject, l.j(l.g(jsonObject, "red_envelope"), "stat_track_area_key"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$2$NewCZoneHongbaoViewHolder(View view) {
        PDDFragment pDDFragment = this.fragment;
        JsonObject jsonObject = this.mData;
        i.c(pDDFragment, jsonObject, l.j(l.g(jsonObject, "social_info"), "stat_track_area_key"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$3$NewCZoneHongbaoViewHolder(View view) {
        PDDFragment pDDFragment = this.fragment;
        JsonObject jsonObject = this.mData;
        i.c(pDDFragment, jsonObject, l.j(l.g(jsonObject, "new_user_privilege"), "stat_track_area_key"));
    }

    public NewCZoneHongbaoViewHolder(View view, PDDFragment pDDFragment) {
        super(view);
        view.setTag(R.id.pdd_res_0x7f091126, "32827");
        this.fragment = pDDFragment;
        this.mScreenWidth = ScreenUtil.getDisplayWidth(pDDFragment.getContext());
        initView(view);
    }

    private void bindProduct(final int i, com.google.gson.g gVar, View view, ImageView imageView, TextView textView, TextView textView2) {
        JsonObject b = l.a.b(gVar, i);
        if (b != null) {
            displayImage(imageView, l.j(b, "image_url"));
            view.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.app_default_home.newc.f

                /* renamed from: a  reason: collision with root package name */
                private final NewCZoneHongbaoViewHolder f7250a;
                private final int b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f7250a.lambda$bindProduct$4$NewCZoneHongbaoViewHolder(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7250a = this;
                    this.b = i;
                }
            });
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, l.j(b, "name"));
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, l.j(b, "price"));
            setFakeBold(textView2);
        }
    }

    public static NewCZoneHongbaoViewHolder create(LayoutInflater layoutInflater, ViewGroup viewGroup, PDDFragment pDDFragment) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c01c5, viewGroup, false);
        ((ViewGroup.MarginLayoutParams) inflate.getLayoutParams()).topMargin = ScreenUtil.dip2px(8.0f);
        return new NewCZoneHongbaoViewHolder(inflate, pDDFragment);
    }

    private void resetTopMargin(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = i;
        view.setLayoutParams(marginLayoutParams);
    }

    private void resetViewHeightWidth(ImageView imageView) {
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = getRealDimension(111);
        layoutParams.height = layoutParams.width;
        imageView.setLayoutParams(layoutParams);
    }

    private static void setFakeBold(TextView textView) {
        textView.getPaint().setFakeBoldText(true);
    }

    public void displayImage(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        GlideUtils.with(this.fragment.getActivity()).placeHolder(R.drawable.pdd_res_0x7f0706b3).load(str).build().into(imageView);
    }

    public void initView(View view) {
        this.title1 = (TextView) view.findViewById(R.id.pdd_res_0x7f091654);
        this.title2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091655);
        view.findViewById(R.id.pdd_res_0x7f091662).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_default_home.newc.b

            /* renamed from: a  reason: collision with root package name */
            private final NewCZoneHongbaoViewHolder f7246a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f7246a.lambda$initView$0$NewCZoneHongbaoViewHolder(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7246a = this;
            }
        });
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f091337);
        this.redEvnelopeIV = imageView;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_default_home.newc.c

            /* renamed from: a  reason: collision with root package name */
            private final NewCZoneHongbaoViewHolder f7247a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f7247a.lambda$initView$1$NewCZoneHongbaoViewHolder(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7247a = this;
            }
        });
        this.goodsLayout1 = view.findViewById(R.id.pdd_res_0x7f090838);
        this.goodsIv1 = (ImageView) view.findViewById(R.id.pdd_res_0x7f090835);
        this.goodsName1 = (TextView) view.findViewById(R.id.pdd_res_0x7f09083c);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09142d);
        this.rmbSign1 = textView;
        setFakeBold(textView);
        this.goodsPrice1 = (TextView) view.findViewById(R.id.pdd_res_0x7f090844);
        this.goodsLayout2 = view.findViewById(R.id.pdd_res_0x7f090839);
        this.goodsIv2 = (ImageView) view.findViewById(R.id.pdd_res_0x7f090836);
        this.goodsName2 = (TextView) view.findViewById(R.id.pdd_res_0x7f09083d);
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f09142e);
        this.rmbSign2 = textView2;
        setFakeBold(textView2);
        this.goodsPrice2 = (TextView) view.findViewById(R.id.pdd_res_0x7f090845);
        this.socialLayout = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f09156d);
        this.socialAvatar1 = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091568);
        this.socialAvatar2 = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091569);
        this.socialTitle1 = (TextView) view.findViewById(R.id.pdd_res_0x7f09156e);
        this.socialTitle2 = (TextView) view.findViewById(R.id.pdd_res_0x7f09156f);
        this.socialLayout.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_default_home.newc.d

            /* renamed from: a  reason: collision with root package name */
            private final NewCZoneHongbaoViewHolder f7248a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f7248a.lambda$initView$2$NewCZoneHongbaoViewHolder(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7248a = this;
            }
        });
        ImageView imageView2 = (ImageView) view.findViewById(R.id.pdd_res_0x7f0910ca);
        this.newUserPrivIv = imageView2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_default_home.newc.e

            /* renamed from: a  reason: collision with root package name */
            private final NewCZoneHongbaoViewHolder f7249a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f7249a.lambda$initView$3$NewCZoneHongbaoViewHolder(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7249a = this;
            }
        });
        resetLayoutParams();
    }
}
