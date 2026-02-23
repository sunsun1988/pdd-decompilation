package com.xunmeng.pinduoduo.comment.j;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.v4.app.FragmentActivity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.comment.model.CommentCameraViewModel;
import com.xunmeng.pinduoduo.comment.model.c;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public FlexibleConstraintLayout f13597a;
    public TextView b;
    public ImageView c;
    public boolean d;
    public ImageView e;
    private FlexibleConstraintLayout h;
    private TextView i;

    public void g(View view, c.d dVar) {
        if (dVar == null) {
            return;
        }
        this.h = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0910a9);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f0910aa);
        this.e = (ImageView) view.findViewById(R.id.new_album_tips_icon_start);
        List<c.b> list = dVar.f13663a;
        if (list != null && !list.isEmpty()) {
            this.d = true;
            this.h.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                c.b bVar = (c.b) V.next();
                if (bVar != null) {
                    if (bVar.f13661a == 0 && bVar.c != null) {
                        if (dVar.b == 7) {
                            com.xunmeng.pinduoduo.comment_base.c.c.b(spannableStringBuilder, bVar.c.f13664a, bVar.c.c, bVar.c.b);
                        } else {
                            com.xunmeng.pinduoduo.comment_base.c.c.a(spannableStringBuilder, bVar.c.f13664a, "#FFFFFF", 0, 1);
                        }
                    } else if (bVar.f13661a == 1) {
                        c.C0587c c0587c = bVar.b;
                        if (c0587c != null && !TextUtils.isEmpty(c0587c.f13662a)) {
                            if (dVar.b == 7) {
                                com.xunmeng.pinduoduo.comment_base.c.c.c(spannableStringBuilder, this.i, c0587c.f13662a, c0587c.c, c0587c.b, 0, 4, 1);
                            } else {
                                GlideUtils.with(view.getContext()).load(c0587c.f13662a).asBitmap().listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.comment.j.g.2
                                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                                    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                                        g.this.e.setImageBitmap((Bitmap) obj);
                                        com.xunmeng.pinduoduo.aop_defensor.l.U(g.this.e, 0);
                                        return false;
                                    }

                                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                                    public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                                        return false;
                                    }
                                }).build().into(this.e);
                            }
                        }
                    } else {
                        com.xunmeng.pinduoduo.comment_base.a.s("has avatar info in album page");
                    }
                }
            }
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, spannableStringBuilder);
            }
        }
    }

    public void f(View view, final String str, String str2, String str3) {
        CommentCameraViewModel commentCameraViewModel;
        this.f13597a = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090161);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f090162);
        Context context = view.getContext();
        if (context instanceof FragmentActivity) {
            commentCameraViewModel = CommentCameraViewModel.a((FragmentActivity) context);
        } else {
            commentCameraViewModel = new CommentCameraViewModel();
        }
        if (TextUtils.isEmpty(commentCameraViewModel.b().e().scene)) {
            this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090160);
        } else {
            this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f09015f);
        }
        GlideUtils.with(view.getContext()).load(str2).asBitmap().listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.comment.j.g.1
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                g.this.f13597a.setVisibility(8);
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                g.this.f13597a.setVisibility(0);
                g.this.c.setImageBitmap((Bitmap) obj);
                com.xunmeng.pinduoduo.aop_defensor.l.U(g.this.c, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(g.this.b, str);
                g.this.d = true;
                return false;
            }
        }).build().into(this.c);
        if (!TextUtils.isEmpty(str3)) {
            this.f13597a.setBackgroundColor(com.xunmeng.pinduoduo.util.r.b(str3, 1381911));
        }
    }
}
