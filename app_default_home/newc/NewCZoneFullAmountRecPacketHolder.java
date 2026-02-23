package com.xunmeng.pinduoduo.app_default_home.newc;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_default_home.header.AbsHeaderViewHolder;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NewCZoneFullAmountRecPacketHolder extends AbsHeaderViewHolder {
    private PDDFragment fragment;
    private ImageView mAvatarFirstImageView;
    private ImageView mAvatarSecondImageView;
    private JsonObject mData;
    private a mRedHolder;
    private TextView mSubTextView;
    private TextView mTitleTextView;
    private b mYellowHolder;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        private View b;
        private ImageView c;
        private TextView d;
        private TextView e;

        public void a(int i, JsonObject jsonObject) {
            if (i == 1) {
                l.T(this.b, 0);
                Context context = this.c.getContext();
                GlideUtils.with(context).load(com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "img_url")).diskCacheStrategy(DiskCacheStrategy.RESULT).build().into(this.c);
                l.O(this.d, com.xunmeng.pinduoduo.basekit.util.l.j(com.xunmeng.pinduoduo.basekit.util.l.g(jsonObject, "red_envelope"), "word"));
                String j = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "button_text");
                if (TextUtils.isEmpty(j)) {
                    j = ImString.getString((int) R.string.app_default_home_instantly_open);
                }
                l.O(this.e, j);
                return;
            }
            l.T(this.b, 8);
        }

        private a(View view) {
            this.b = view.findViewById(R.id.pdd_res_0x7f0908a4);
            this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bc1);
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091ac6);
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091ace);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b {
        private View b;
        private ImageView c;
        private ImageView d;
        private TextView e;
        private TextView f;

        public void a(int i, JsonObject jsonObject) {
            if (i == 2) {
                l.T(this.b, 0);
                Context context = this.c.getContext();
                GlideUtils.with(context).load(com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "img_url")).diskCacheStrategy(DiskCacheStrategy.RESULT).build().into(this.c);
                JsonObject g = com.xunmeng.pinduoduo.basekit.util.l.g(jsonObject, "red_envelope");
                GlideUtils.with(context).load(com.xunmeng.pinduoduo.basekit.util.l.j(g, "image_url")).diskCacheStrategy(DiskCacheStrategy.RESULT).build().into(this.d);
                l.O(this.e, com.xunmeng.pinduoduo.basekit.util.l.j(g, "word"));
                String j = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "button_text");
                if (TextUtils.isEmpty(j)) {
                    j = ImString.getString((int) R.string.app_default_home_instantly_open);
                }
                l.O(this.f, j);
                return;
            }
            l.T(this.b, 8);
        }

        private b(View view) {
            this.b = view.findViewById(R.id.pdd_res_0x7f0908a5);
            this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c89);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c8b);
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091c7b);
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091c7e);
        }
    }

    private int getShowHolderType() {
        JsonObject jsonObject = this.mData;
        if (jsonObject == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000722T", "0");
            return 0;
        }
        String j = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "template_name");
        if (l.R("pdd.home.fresh_user.full_amount.hongbao_red", j)) {
            return 1;
        }
        if (l.R("pdd.home.fresh_user.full_amount.hongbao_yellow", j)) {
            return 2;
        }
        PLog.logE("PddHome.NewCZoneFullAmountRecPacketHolder", "getShowHolderType(), template_name is not valid, mData =" + this.mData, "0");
        return 0;
    }

    private void updateUi() {
        String str;
        JsonObject jsonObject = this.mData;
        if (jsonObject == null) {
            return;
        }
        l.O(this.mTitleTextView, com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "new_user_title"));
        this.mTitleTextView.getPaint().setFakeBoldText(true);
        l.O(this.mSubTextView, com.xunmeng.pinduoduo.basekit.util.l.j(this.mData, "sub_title_suf"));
        com.google.gson.g k = com.xunmeng.pinduoduo.basekit.util.l.k(this.mData, "avatars");
        String str2 = null;
        if (k != null && k.f() > 1) {
            str2 = com.xunmeng.pinduoduo.basekit.util.l.b(k.g(0));
            str = com.xunmeng.pinduoduo.basekit.util.l.b(k.g(1));
        } else {
            str = null;
        }
        setAvatarImageUrl(this.mAvatarFirstImageView, str2);
        setAvatarImageUrl(this.mAvatarSecondImageView, str);
        int showHolderType = getShowHolderType();
        this.mRedHolder.a(showHolderType, this.mData);
        this.mYellowHolder.a(showHolderType, this.mData);
    }

    public void bindData(JsonObject jsonObject) {
        if (jsonObject == null) {
            hideView();
            return;
        }
        PLog.logD("PddHome.NewCZoneFullAmountRecPacketHolder", "bindData(), " + jsonObject, "0");
        showView();
        this.mData = jsonObject;
        updateUi();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.header.AbsHeaderViewHolder
    public void impr() {
        JsonObject jsonObject = this.mData;
        if (jsonObject == null) {
            return;
        }
        com.xunmeng.pinduoduo.app_default_home.header.c.m(jsonObject, this.fragment);
    }

    private NewCZoneFullAmountRecPacketHolder(View view, PDDFragment pDDFragment) {
        super(view);
        this.fragment = pDDFragment;
        initView(view);
    }

    public static NewCZoneFullAmountRecPacketHolder create(LayoutInflater layoutInflater, ViewGroup viewGroup, PDDFragment pDDFragment) {
        return new NewCZoneFullAmountRecPacketHolder(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01c3, viewGroup, false), pDDFragment);
    }

    private void initView(View view) {
        this.mTitleTextView = (TextView) view.findViewById(R.id.pdd_res_0x7f091acd);
        this.mAvatarFirstImageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f091393);
        this.mAvatarSecondImageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f091394);
        this.mSubTextView = (TextView) view.findViewById(R.id.pdd_res_0x7f091acc);
        this.mRedHolder = new a(view);
        this.mYellowHolder = new b(view);
        this.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_default_home.newc.a

            /* renamed from: a  reason: collision with root package name */
            private final NewCZoneFullAmountRecPacketHolder f7245a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f7245a.lambda$initView$0$NewCZoneFullAmountRecPacketHolder(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7245a = this;
            }
        });
    }

    private void setAvatarImageUrl(ImageView imageView, String str) {
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.with(imageView.getContext()).load(str).error(R.drawable.pdd_res_0x7f0704a5).diskCacheStrategy(DiskCacheStrategy.RESULT).build().into(imageView);
        } else {
            l.U(imageView, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$0$NewCZoneFullAmountRecPacketHolder(View view) {
        JsonObject jsonObject;
        if (aa.a() || (jsonObject = this.mData) == null) {
            return;
        }
        i.c(this.fragment, jsonObject, "stat_track");
    }
}
