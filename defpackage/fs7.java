package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import one.me.main.MainScreen;

/* loaded from: classes2.dex */
public final class fs7 extends FrameLayout {
    public final /* synthetic */ MainScreen a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs7(MainScreen mainScreen, Context context) {
        super(context);
        this.a = mainScreen;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        nsf nsfVarF = nsf.f(null, windowInsets);
        qy6 qy6VarF = nsfVarF.a.f(7);
        View childAt = getChildAt(0);
        FrameLayout frameLayout = childAt instanceof FrameLayout ? (FrameLayout) childAt : null;
        if (frameLayout == null) {
            return super.dispatchApplyWindowInsets(windowInsets);
        }
        j06 j06Var = MainScreen.Z;
        this.a.n0().dispatchApplyWindowInsets(windowInsets);
        n0a.b.getClass();
        int iE = gk9.e(this);
        esf dsfVar = Build.VERSION.SDK_INT >= 30 ? new dsf(nsfVarF) : new csf(nsfVarF);
        dsfVar.c(7, qy6.b(qy6VarF.a, qy6VarF.b, qy6VarF.c, qy6VarF.d + iE));
        frameLayout.dispatchApplyWindowInsets(dsfVar.b().e());
        return windowInsets;
    }
}
