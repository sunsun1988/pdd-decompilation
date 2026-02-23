package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.a;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.gson.JsonObject;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.legoBuiltIn.LegoBuiltInM2TemplateEnum;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.au;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Size;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.MomentsChatVideoInfoEntity;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video.VideoInfoEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.b i;

    public static boolean b(String str) {
        if (TextUtils.equals(str, "data_sdk_ui") && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_reply_new_style_5540", true)) {
            return true;
        }
        if (TextUtils.equals(str, "b2c") && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_reply_new_style_5750", true)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MomentsChatVideoInfoEntity e(String str) {
        return (MomentsChatVideoInfoEntity) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, MomentsChatVideoInfoEntity.class);
    }

    private void k(final LstMessage lstMessage, LinearLayout linearLayout, String str) {
        int dip2px = ScreenUtil.dip2px(150.0f);
        Object tag = linearLayout.getTag();
        if (tag instanceof Integer) {
            dip2px = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag);
        }
        int min = Math.min(dip2px, ScreenUtil.dip2px(150.0f));
        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, ScreenUtil.dip2px(44.0f)));
        RoundedImageView roundedImageView = new RoundedImageView(linearLayout.getContext());
        roundedImageView.setCornerRadius(ScreenUtil.dip2px(2.0f));
        roundedImageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        Size size = (Size) m.a.a(lstMessage).g(v.f12498a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(lstMessage) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.a.w

            /* renamed from: a  reason: collision with root package name */
            private final LstMessage f12499a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return i.f(this.f12499a, (JsonObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12499a = lstMessage;
            }
        }).c(new Size(ScreenUtil.dip2px(150.0f), ScreenUtil.dip2px(44.0f)));
        if (TextUtils.equals(str, "b2c")) {
            size = (Size) m.a.a(lstMessage).g(x.f12500a).c(new Size(ScreenUtil.dip2px(150.0f), ScreenUtil.dip2px(44.0f)));
        }
        au.j(linearLayout.getContext(), q(lstMessage), roundedImageView, r(size, min), false);
        linearLayout2.addView(roundedImageView);
        linearLayout.removeAllViews();
        linearLayout.addView(linearLayout2);
    }

    private void m(LstMessage lstMessage, LinearLayout linearLayout, boolean z) {
        int dip2px = ScreenUtil.dip2px(214.0f);
        Object tag = linearLayout.getTag();
        if (tag instanceof Integer) {
            dip2px = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag);
        }
        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.a aVar = new com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.a(4);
        aVar.d = dip2px;
        aVar.i = z;
        aVar.c = linearLayout2;
        aVar.k(linearLayout2);
        aVar.o(lstMessage);
        linearLayout.removeAllViews();
        linearLayout.addView(linearLayout2);
    }

    private void n(LstMessage lstMessage, LinearLayout linearLayout) {
        if (this.i == null) {
            this.i = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.b();
        }
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e a2 = this.i.a(lstMessage.getType(), lstMessage.getSub_type());
        if (a2 == null) {
            a2 = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.o();
        }
        int dip2px = ScreenUtil.dip2px(214.0f);
        Object tag = linearLayout.getTag();
        if (tag instanceof Integer) {
            dip2px = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag);
        }
        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(dip2px, -2));
        View inflate = LayoutInflater.from(linearLayout.getContext()).inflate(a2.a(), (ViewGroup) linearLayout2, false);
        com.xunmeng.pinduoduo.chat.foundation.utils.b.a(inflate, 0, 0, 0, 0);
        a2.b(inflate, lstMessage, null, true);
        linearLayout2.addView(inflate);
        linearLayout.removeAllViews();
        linearLayout.addView(linearLayout2);
    }

    private void p(LstMessage lstMessage, LinearLayout linearLayout, boolean z) {
        int dip2px = ScreenUtil.dip2px(214.0f);
        Object tag = linearLayout.getTag();
        if (tag instanceof Integer) {
            dip2px = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag);
        }
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.o.a(linearLayout, (JsonObject) m.b.a(lstMessage).g(q.f12493a).b(), com.xunmeng.pinduoduo.chat.base.legoBuiltIn.e.c(LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_pure_order_info_quoted), dip2px, z);
    }

    private Size r(Size size, int i) {
        Size size2 = new Size(size.getWidth(), size.getHeight());
        size2.setImage_size(size.getImage_size());
        size2.setLocalPath(size.getLocalPath());
        size2.setOriginLocalPath(size.getOriginLocalPath());
        int dip2px = ScreenUtil.dip2px(44.0f);
        if (size2.getHeight() > dip2px) {
            double height = size2.getHeight();
            Double.isNaN(height);
            double d = dip2px;
            Double.isNaN(d);
            double d2 = (height * 1.0d) / d;
            double width = size2.getWidth();
            Double.isNaN(width);
            size2.setWidth(Math.min((int) (width / d2), i));
            size2.setHeight(dip2px);
        } else if (size2.getWidth() > i) {
            size2.setWidth(i);
        }
        if (size2.getWidth() <= 0) {
            size2.setWidth(i);
        }
        if (size2.getHeight() <= 0) {
            size2.setHeight(dip2px);
        }
        return size2;
    }

    public void c(LstMessage lstMessage, LinearLayout linearLayout, boolean z, String str) {
        if (lstMessage == null) {
            return;
        }
        int d = com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.d(lstMessage);
        if (d != 1) {
            if (d != 14) {
                if (d != 42 && d != 53) {
                    if (d != 57) {
                        if (d != 61) {
                            if (d != 63) {
                                if (d != 64) {
                                    if (d != 10005) {
                                        if (d != 10006) {
                                            return;
                                        }
                                    }
                                } else {
                                    m(lstMessage, linearLayout, z);
                                    return;
                                }
                            }
                        }
                        p(lstMessage, linearLayout, z);
                        return;
                    }
                    o(lstMessage, linearLayout);
                    return;
                }
                n(lstMessage, linearLayout);
                return;
            }
            l(lstMessage, linearLayout);
            return;
        }
        k(lstMessage, linearLayout, str);
    }

    public void d(ViewGroup viewGroup) {
        LegoView legoView;
        if (viewGroup == null) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof LegoView) && (legoView = (LegoView) childAt) != null) {
                legoView.n();
            }
        }
    }

    public static boolean a(LstMessage lstMessage) {
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.a.a(lstMessage).g(j.f12486a).c(0));
        if (b != 1 && b != 14 && b != 53 && b != 63 && b != 57 && b != 42 && ((b != 64 || !j(lstMessage)) && com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.d(lstMessage) != 10005 && ((com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.d(lstMessage) != 10006 || !com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_reply_1006_61_5840", true)) && (com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.d(lstMessage) != 61 || !com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_reply_1006_61_5840", true))))) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Size f(LstMessage lstMessage, JsonObject jsonObject) {
        return (Size) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), Size.class);
    }

    private static boolean j(LstMessage lstMessage) {
        return !TextUtils.isEmpty((String) m.a.a(lstMessage).g(k.f12487a).g(r.f12494a).g(s.f12495a).g(t.f12496a).g(u.f12497a).c(com.pushsdk.a.d));
    }

    private void l(LstMessage lstMessage, LinearLayout linearLayout) {
        VideoInfoEntity videoInfoEntity = (VideoInfoEntity) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), VideoInfoEntity.class);
        if (videoInfoEntity == null) {
            return;
        }
        int dip2px = ScreenUtil.dip2px(150.0f);
        Object tag = linearLayout.getTag();
        if (tag instanceof Integer) {
            dip2px = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag);
        }
        int min = Math.min(dip2px, ScreenUtil.dip2px(150.0f));
        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, ScreenUtil.dip2px(44.0f)));
        View inflate = LayoutInflater.from(linearLayout.getContext()).inflate(R.layout.pdd_res_0x7f0c0150, (ViewGroup) linearLayout2, false);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090c72);
        GlideUtils.with(imageView.getContext()).load("https://commimg.pddpic.com/nemo_console/2021-05-25/09b08ff1-3d1a-4436-8d71-c28f49f08dfc.png").build().into(imageView);
        Size r = r((Size) m.a.a(videoInfoEntity).g(y.f12501a).g(l.f12488a).c(new Size(min, ScreenUtil.dip2px(44.0f))), min);
        int min2 = Math.min(r.getWidth(), r.getHeight());
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i = min2 / 2;
        layoutParams.width = i;
        layoutParams.height = i;
        imageView.setLayoutParams(layoutParams);
        au.j(linearLayout.getContext(), q(lstMessage), (RoundedImageView) inflate.findViewById(R.id.pdd_res_0x7f090c78), r, false);
        linearLayout2.addView(inflate);
        linearLayout.removeAllViews();
        linearLayout.addView(linearLayout2);
    }

    private void o(LstMessage lstMessage, LinearLayout linearLayout) {
        VideoInfoEntity.Preview preview = (VideoInfoEntity.Preview) m.a.a(lstMessage).g(m.f12489a).g(n.f12490a).g(o.f12491a).g(p.f12492a).b();
        if (preview == null) {
            return;
        }
        int dip2px = ScreenUtil.dip2px(150.0f);
        Object tag = linearLayout.getTag();
        if (tag instanceof Integer) {
            dip2px = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag);
        }
        Math.min(dip2px, ScreenUtil.dip2px(150.0f));
        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        View inflate = LayoutInflater.from(linearLayout.getContext()).inflate(R.layout.pdd_res_0x7f0c014f, (ViewGroup) linearLayout2, false);
        ((IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f09098d)).setText(ImString.get(R.string.app_chat_sound_video_icon_ready));
        GlideUtils.with(linearLayout.getContext()).load(preview.getUrl()).diskCacheStrategy(DiskCacheStrategy.ALL).priority(Priority.IMMEDIATE).error(R.drawable.pdd_res_0x7f070145).placeHolder(R.drawable.pdd_res_0x7f070145).centerCrop().into((RoundedImageView) inflate.findViewById(R.id.pdd_res_0x7f090a4a));
        linearLayout2.addView(inflate);
        linearLayout.removeAllViews();
        linearLayout.addView(linearLayout2);
    }

    private Message q(LstMessage lstMessage) {
        com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6);
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.b(lstMessage);
    }
}
