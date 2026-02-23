package com.xunmeng.pinduoduo.util;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.app.Fragment;
import android.support.v4.widget.SwipeRefreshLayout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class as {
    public static void a(Fragment fragment) {
        if (fragment == null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u000714T", "0");
        } else {
            b(fragment.getView());
        }
    }

    public static void b(View view) {
        if (view == null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u0007150", "0");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            c(view);
        } catch (Throwable th) {
            Logger.w("ViewUtils", "caught unexpected exception when unbind drawables.", th);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000715a\u0005\u0007%s", "0", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
    }

    private static void c(View view) {
        if (view != null && view.getContext() != null) {
            d(view);
            if (view instanceof ImageView) {
                e((ImageView) view);
            }
            if (view instanceof TextView) {
                f((TextView) view);
            }
            if (view instanceof ProgressBar) {
                g((ProgressBar) view);
            }
            if (view instanceof ListView) {
                h((ListView) view);
            }
            if (view instanceof FrameLayout) {
                i((FrameLayout) view);
            }
            if (view instanceof LinearLayout) {
                j((LinearLayout) view);
            }
            if (view instanceof ViewGroup) {
                k((ViewGroup) view);
            }
        }
    }

    private static void d(View view) {
        if (view != null && view.getBackground() != null && !(view instanceof SwipeRefreshLayout)) {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.xunmeng.pinduoduo.util.as.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    try {
                        view2.getBackground().setCallback(null);
                        view2.setBackgroundDrawable(null);
                    } catch (Throwable unused) {
                    }
                    try {
                        view2.destroyDrawingCache();
                    } catch (Throwable unused2) {
                    }
                    view2.removeOnAttachStateChangeListener(this);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                }
            });
        }
    }

    private static void e(ImageView imageView) {
        if (imageView != null) {
            imageView.destroyDrawingCache();
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                drawable.setCallback(null);
            }
            imageView.setImageDrawable(null);
        }
    }

    private static void f(TextView textView) {
        Drawable[] compoundDrawables;
        if (textView != null) {
            for (Drawable drawable : textView.getCompoundDrawables()) {
                if (drawable != null) {
                    drawable.setCallback(null);
                }
            }
            Drawable drawable2 = null;
            textView.setCompoundDrawables(drawable2, drawable2, drawable2, drawable2);
        }
    }

    private static void g(ProgressBar progressBar) {
        if (progressBar != null) {
            Drawable progressDrawable = progressBar.getProgressDrawable();
            if (progressDrawable != null) {
                progressBar.setProgressDrawable(null);
                progressDrawable.setCallback(null);
            }
            Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
            if (indeterminateDrawable != null) {
                progressBar.setIndeterminateDrawable(null);
                indeterminateDrawable.setCallback(null);
            }
        }
    }

    private static void h(ListView listView) {
        if (listView == null) {
            return;
        }
        Drawable selector = listView.getSelector();
        if (selector != null) {
            selector.setCallback(null);
        }
        try {
            listView.setOnScrollListener(null);
        } catch (Throwable unused) {
        }
        try {
            listView.setOnItemClickListener(null);
        } catch (Throwable unused2) {
        }
        try {
            listView.setOnItemLongClickListener(null);
        } catch (Throwable unused3) {
        }
        try {
            listView.setOnItemSelectedListener(null);
        } catch (Throwable unused4) {
        }
    }

    private static void i(FrameLayout frameLayout) {
        Drawable foreground;
        if (frameLayout != null && (foreground = frameLayout.getForeground()) != null) {
            foreground.setCallback(null);
            frameLayout.setForeground(null);
        }
    }

    private static void j(LinearLayout linearLayout) {
        Drawable drawable;
        if (linearLayout != null && 11 <= Build.VERSION.SDK_INT) {
            if (16 <= Build.VERSION.SDK_INT) {
                drawable = linearLayout.getDividerDrawable();
            } else {
                try {
                    Field declaredField = linearLayout.getClass().getDeclaredField("mDivider");
                    declaredField.setAccessible(true);
                    drawable = (Drawable) declaredField.get(linearLayout);
                } catch (Throwable unused) {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setCallback(null);
                linearLayout.setDividerDrawable(null);
            }
        }
    }

    private static void k(ViewGroup viewGroup) {
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                c(viewGroup.getChildAt(i));
            }
        }
    }
}
