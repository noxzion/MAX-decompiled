package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public abstract class u9f {
    public static nsf a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        nsf nsfVarF = nsf.f(null, rootWindowInsets);
        lsf lsfVar = nsfVarF.a;
        lsfVar.q(nsfVarF);
        lsfVar.d(view.getRootView());
        return nsfVarF;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i) {
        view.setScrollIndicators(i);
    }

    public static void d(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
