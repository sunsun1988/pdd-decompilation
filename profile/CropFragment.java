package com.xunmeng.pinduoduo.profile;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.BarUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.image_crop.crop.ImageCropView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CropFragment extends PDDFragment implements View.OnClickListener {
    private ImageCropView e;
    private String f;
    private String g;
    private TextView h;

    public static boolean b(Bitmap bitmap, String str) {
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    FileOutputStream fileOutputStream = null;
                    try {
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                            try {
                                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream2);
                                com.aimi.android.common.util.g.d(fileOutputStream2);
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException e) {
                                    Logger.e("CropFragment", e);
                                }
                                Logger.logI("CropFragment", "saveImgOnPath succ " + str, "0");
                                return true;
                            } catch (Exception e2) {
                                e = e2;
                                fileOutputStream = fileOutputStream2;
                                Logger.e("CropFragment", "saveImgOnPath ex " + str, e);
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e3) {
                                        Logger.e("CropFragment", e3);
                                    }
                                }
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = fileOutputStream2;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e4) {
                                        Logger.e("CropFragment", e4);
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Exception e6) {
                Logger.e("CropFragment", e6);
            }
        }
        return false;
    }

    private void i(View view) {
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0905f2);
        this.h = textView;
        l.O(textView, ImString.get(R.string.app_profile_text_crop));
        view.findViewById(R.id.pdd_res_0x7f09182a).setOnClickListener(this);
        view.findViewById(R.id.pdd_res_0x7f091783).setOnClickListener(this);
        ImageCropView imageCropView = (ImageCropView) view.findViewById(R.id.pdd_res_0x7f090919);
        this.e = imageCropView;
        imageCropView.setGuidelines(1);
        a();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            BarUtils.d(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        ThreadPool.getInstance().uiTask(ThreadBiz.Personal, "CropFragment#setRadio", new Runnable() { // from class: com.xunmeng.pinduoduo.profile.CropFragment.2
            @Override // java.lang.Runnable
            public void run() {
                CropFragment.this.e.setFixedAspectRatio(true);
                CropFragment.this.e.setTargetRatio(1.0f);
            }
        });
    }

    public void a() {
        GlideUtils.with(this).load(this.f).override(ScreenUtil.getDisplayWidth(getContext()), ScreenUtil.getDisplayHeight(getContext()) - ScreenUtil.dip2px(70.0f)).asBitmap().diskCacheStrategy(DiskCacheStrategy.NONE).into(new com.bumptech.glide.request.target.h<Bitmap>() { // from class: com.xunmeng.pinduoduo.profile.CropFragment.1
            @Override // com.bumptech.glide.request.target.Target
            /* renamed from: b */
            public void onResourceReady(Bitmap bitmap, com.bumptech.glide.request.a.e eVar) {
                CropFragment.this.hideLoading();
                CropFragment.this.e.a(bitmap, true);
                CropFragment.this.j();
            }

            @Override // com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.Target
            public void onLoadFailed(Exception exc, Drawable drawable) {
                super.onLoadFailed(exc, drawable);
                CropFragment.this.hideLoading();
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c041b, viewGroup, false);
        i(inflate);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        showLoading(com.pushsdk.a.d, LoadingType.TRANSPARENT);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(0);
            activity.finish();
            return true;
        }
        return super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091783) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else if (id == R.id.pdd_res_0x7f09182a) {
            boolean b = b(this.e.getCroppedImage(), this.g);
            Logger.logI("CropFragment", "save result " + b, "0");
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.setResult(-1);
                activity2.finish();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        JSONObject jSONObject;
        super.onCreate(bundle);
        ForwardProps forwardProps = getForwardProps();
        if (forwardProps != null && forwardProps.getProps() != null) {
            try {
                jSONObject = k.a(forwardProps.getProps());
            } catch (JSONException e) {
                Logger.e("CropFragment", e);
                jSONObject = new JSONObject();
            }
            this.f = jSONObject.optString("EXTRA_IMAGE_PATH");
            this.g = jSONObject.optString("EXTRA_SAVE_IMAGE_PATH");
            if (!com.xunmeng.pinduoduo.sensitive_api.c.l(this.f)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074BM\u0005\u0007%s\u0005\u0007%s", "0", this.f, this.g);
                finish();
            }
        }
    }
}
