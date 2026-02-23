package com.xunmeng.pinduoduo.search.rank;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.r.af;
import com.xunmeng.pinduoduo.search.s.j;
import com.xunmeng.pinduoduo.search.s.z;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.search.rank.a.b f20375a;
    private final int c;
    private final ImageView d;
    private final ImageView e;
    private final TextView f;
    private final TextView g;
    private final TextView h;
    private final TextView i;
    private final TextView j;
    private final View k;

    private String l(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "https://im-emoticon.pinduoduo.com/emotion_pack/duoduoji01/pic_search/ /82e64c56-3af0-467a-b966-d26cc0588d13.png";
                }
                return "https://im-emoticon.pinduoduo.com/emotion_pack/duoduoji01/pic_search/ /89243a54-10f2-44de-9842-490d1365d663.png";
            }
            return "https://im-emoticon.pinduoduo.com/emotion_pack/duoduoji01/pic_search/ /7606b16b-6d06-4bcf-a7d5-bba88deeaf51.png";
        }
        return "https://im-emoticon.pinduoduo.com/emotion_pack/duoduoji01/pic_search/ /fc32e2fe-2978-4067-ac15-5dc35077af4b.png";
    }

    public void b(com.xunmeng.pinduoduo.search.rank.a.b bVar) {
        this.f20375a = bVar;
        if (bVar == null) {
            l.T(this.itemView, 8);
            return;
        }
        l.T(this.itemView, 0);
        GlideUtils.with(this.itemView.getContext()).load(bVar.b()).transform(new com.xunmeng.pinduoduo.glide.d(this.itemView.getContext(), ScreenUtil.dip2px(3.0f), ScreenUtil.dip2px(0.5f), -723724)).into(this.d);
        int adapterPosition = getAdapterPosition();
        l.O(this.f, String.valueOf(adapterPosition + 1));
        GlideUtils.with(this.itemView.getContext()).load(l(adapterPosition)).into(this.e);
        l.O(this.g, bVar.f());
        m(bVar);
    }

    public b(final View view, final BaseFragment baseFragment, int i) {
        super(view);
        this.c = ScreenUtil.dip2px(2.0f) + i;
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090815);
        this.d = imageView;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            layoutParams.height = i;
            imageView.setLayoutParams(layoutParams);
        }
        this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f0912dc);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0912de);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f090814);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f0916c9);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091b03);
        this.i = textView;
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        this.j = textView2;
        this.k = view.findViewById(R.id.pdd_res_0x7f091253);
        z.d(textView2);
        z.d(textView);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.rank.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (b.this.f20375a != null) {
                    af.f(baseFragment).pageElSn(8450730).appendSafely("goods_id", (Object) Long.valueOf(b.this.f20375a.g())).appendSafely("idx", (Object) Integer.valueOf(b.this.getAdapterPosition())).appendSafely("i_rec", (Object) b.this.f20375a.a()).click().track();
                    Context context = view.getContext();
                    if (context instanceof FragmentActivity) {
                        ((SuggestBackVisibleKeyBoardViewModel) ViewModelProviders.of((FragmentActivity) context).get(SuggestBackVisibleKeyBoardViewModel.class)).b(true);
                    }
                    j.c(context, RouterService.getInstance().url2ForwardProps(b.this.f20375a.c()), null);
                }
            }
        });
    }

    private void m(com.xunmeng.pinduoduo.search.rank.a.b bVar) {
        int i;
        String str;
        String str2;
        int h = bVar.h();
        String e = bVar.e();
        boolean z = true;
        if (h == 1) {
            i = 15;
        } else {
            i = 17;
        }
        if ((h == 1 || h == 2) && !TextUtils.isEmpty(e)) {
            str = e;
        } else if (h == 0) {
            str = SourceReFormat.regularFormatPrice(bVar.d());
        } else {
            l.T(this.k, 8);
            return;
        }
        int i2 = 0;
        l.T(this.k, 0);
        this.j.setTextSize(1, i);
        l.O(this.j, com.xunmeng.android_ui.util.c.o(str, i));
        int b = com.xunmeng.pinduoduo.search.g.e.b(this.i) + com.xunmeng.pinduoduo.search.g.e.b(this.j);
        if (b <= this.c) {
            if ((h != 2 || TextUtils.isEmpty(e)) ? false : false) {
                str2 = "券后";
            } else {
                str2 = com.pushsdk.a.d;
            }
            if (b + com.xunmeng.pinduoduo.search.g.e.c(this.h, str2) <= this.c) {
                l.O(this.h, str2);
                this.h.setVisibility(0);
                return;
            }
            this.h.setVisibility(8);
            return;
        }
        while (b > this.c) {
            i2--;
            int i3 = i + i2;
            this.j.setTextSize(1, i3);
            l.O(this.j, com.xunmeng.android_ui.util.c.o(str, i3));
            this.i.setTextSize(1, 12 + i2);
            b = com.xunmeng.pinduoduo.search.g.e.b(this.i) + com.xunmeng.pinduoduo.search.g.e.b(this.j);
        }
    }
}
