package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class s9f implements View.OnApplyWindowInsetsListener {
    public nsf a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ uw9 c;

    public s9f(View view, uw9 uw9Var) {
        this.b = view;
        this.c = uw9Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        nsf nsfVarF = nsf.f(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        uw9 uw9Var = this.c;
        if (i < 30) {
            t9f.a(windowInsets, this.b);
            if (nsfVarF.equals(this.a)) {
                return uw9Var.M(view, nsfVarF).e();
            }
        }
        this.a = nsfVarF;
        nsf nsfVarM = uw9Var.M(view, nsfVarF);
        if (i >= 30) {
            return nsfVarM.e();
        }
        WeakHashMap weakHashMap = eaf.a;
        r9f.c(view);
        return nsfVarM.e();
    }
}
