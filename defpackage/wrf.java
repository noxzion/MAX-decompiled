package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;

/* loaded from: classes.dex */
public final class wrf extends zrf {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final o85 f = new o85(0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator();

    public static void e(View view, asf asfVar) {
        u12 u12VarJ = j(view);
        if (u12VarJ != null) {
            u12VarJ.b(asfVar);
            if (u12VarJ.a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), asfVar);
            }
        }
    }

    public static void f(View view, asf asfVar, WindowInsets windowInsets, boolean z) {
        u12 u12VarJ = j(view);
        if (u12VarJ != null) {
            u12VarJ.b = windowInsets;
            if (!z) {
                u12VarJ.c(asfVar);
                z = u12VarJ.a == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), asfVar, windowInsets, z);
            }
        }
    }

    public static void g(View view, nsf nsfVar, List list) {
        u12 u12VarJ = j(view);
        if (u12VarJ != null) {
            nsfVar = u12VarJ.d(nsfVar, list);
            if (u12VarJ.a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), nsfVar, list);
            }
        }
    }

    public static void h(View view, asf asfVar, s5c s5cVar) {
        u12 u12VarJ = j(view);
        if (u12VarJ != null) {
            u12VarJ.e(asfVar, s5cVar);
            if (u12VarJ.a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), asfVar, s5cVar);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(wpb.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static u12 j(View view) {
        Object tag = view.getTag(wpb.tag_window_insets_animation_callback);
        if (tag instanceof vrf) {
            return ((vrf) tag).a;
        }
        return null;
    }
}
