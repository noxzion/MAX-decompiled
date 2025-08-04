package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class l23 implements em {
    public final /* synthetic */ n23 a;

    public l23(n23 n23Var) {
        this.a = n23Var;
    }

    @Override // defpackage.cm
    public final void U(fm fmVar, int i) {
        n23 n23Var = this.a;
        n23Var.Q0 = i;
        nsf nsfVar = n23Var.S0;
        int iD = nsfVar != null ? nsfVar.d() : 0;
        int childCount = n23Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = n23Var.getChildAt(i2);
            k23 k23Var = (k23) childAt.getLayoutParams();
            gbf gbfVarB = n23.b(childAt);
            int i3 = k23Var.a;
            if (i3 == 1) {
                gbfVarB.b(xy6.j(-i, 0, ((n23Var.getHeight() - n23.b(childAt).b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((k23) childAt.getLayoutParams())).bottomMargin));
            } else if (i3 == 2) {
                gbfVarB.b(Math.round((-i) * k23Var.b));
            }
        }
        n23Var.d();
        if (n23Var.H0 != null && iD > 0) {
            WeakHashMap weakHashMap = eaf.a;
            n23Var.postInvalidateOnAnimation();
        }
        int height = n23Var.getHeight();
        WeakHashMap weakHashMap2 = eaf.a;
        int minimumHeight = (height - n23Var.getMinimumHeight()) - iD;
        float f = minimumHeight;
        float fMin = Math.min(1.0f, (height - n23Var.getScrimVisibleHeightTrigger()) / f);
        j23 j23Var = n23Var.C0;
        j23Var.d = fMin;
        j23Var.e = us8.g(1.0f, fMin, 0.5f, fMin);
        j23Var.f = n23Var.Q0 + minimumHeight;
        j23Var.p(Math.abs(i) / f);
    }
}
