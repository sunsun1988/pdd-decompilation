package com.xunmeng.pinduoduo.search.sort.dynamic_sort.a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends h {

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f20431a;
    public Bitmap b;
    protected ImageView c;
    private String f;

    @Override // com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.h, com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: d */
    public void bindData(final com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar) {
        Bitmap bitmap;
        if (aVar == null || this.c == null) {
            return;
        }
        String str = aVar.i;
        if (!TextUtils.isEmpty(str)) {
            if (l.R(this.f, str) && this.b != null && this.f20431a != null) {
                ImageView imageView = this.c;
                if (aVar.isSelected()) {
                    bitmap = this.b;
                } else {
                    bitmap = this.f20431a;
                }
                imageView.setImageBitmap(bitmap);
            } else {
                GlideUtils.with(this.c.getContext()).load(str).asBitmap().fitCenter().into(new com.bumptech.glide.request.target.h() { // from class: com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.b.1
                    @Override // com.bumptech.glide.request.target.Target
                    public void onResourceReady(Object obj, com.bumptech.glide.request.a.e eVar) {
                        if (obj instanceof Bitmap) {
                            if (aVar.isSelected()) {
                                Bitmap bitmap2 = (Bitmap) obj;
                                Bitmap createBitmap = Bitmap.createBitmap(bitmap2.getWidth(), bitmap2.getHeight(), bitmap2.getConfig());
                                Canvas canvas = new Canvas(createBitmap);
                                Paint paint = new Paint();
                                paint.setColorFilter(new PorterDuffColorFilter(-2085340, PorterDuff.Mode.SRC_IN));
                                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
                                b.this.b = createBitmap;
                                if (b.this.c != null) {
                                    b.this.c.setImageBitmap(b.this.b);
                                    return;
                                }
                                return;
                            }
                            b.this.f20431a = (Bitmap) obj;
                            if (b.this.c != null) {
                                b.this.c.setImageBitmap(b.this.f20431a);
                            }
                        }
                    }
                });
            }
            this.f = str;
        }
        m(aVar.getDisplayText(), aVar.isSelected());
    }

    public b(View view) {
        super(view);
        this.f = com.pushsdk.a.d;
        this.c = (ImageView) findById(R.id.image);
    }

    public static b e(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0479, viewGroup, false));
    }
}
