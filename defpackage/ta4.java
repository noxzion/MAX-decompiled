package defpackage;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ta4 extends imd {
    public final ra4 c;
    public AnimatorSet d;

    public ta4(ra4 ra4Var) {
        this.c = ra4Var;
    }

    @Override // defpackage.imd
    public final void a(ViewGroup viewGroup) {
        AnimatorSet animatorSet = this.d;
        ra4 ra4Var = this.c;
        if (animatorSet == null) {
            ((jmd) ra4Var.b).c(this);
            return;
        }
        jmd jmdVar = (jmd) ra4Var.b;
        if (jmdVar.g) {
            va4.a.a(animatorSet);
        } else {
            animatorSet.end();
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            jmdVar.toString();
        }
    }

    @Override // defpackage.imd
    public final void b(ViewGroup viewGroup) {
        jmd jmdVar = (jmd) this.c.b;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            jmdVar.c(this);
            return;
        }
        animatorSet.start();
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(jmdVar);
        }
    }

    @Override // defpackage.imd
    public final void c(gd0 gd0Var) {
        jmd jmdVar = (jmd) this.c.b;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            jmdVar.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !jmdVar.c.C0) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            jmdVar.toString();
        }
        long jA = ua4.a.a(animatorSet);
        long j = (long) (gd0Var.c * jA);
        if (j == 0) {
            j = 1;
        }
        if (j == jA) {
            j = jA - 1;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            animatorSet.toString();
            jmdVar.toString();
        }
        va4.a.b(animatorSet, j);
    }

    @Override // defpackage.imd
    public final void d(ViewGroup viewGroup) throws Resources.NotFoundException {
        ra4 ra4Var = this.c;
        if (ra4Var.U1()) {
            return;
        }
        nu7 nu7VarZ1 = ra4Var.Z1(viewGroup.getContext());
        this.d = nu7VarZ1 != null ? (AnimatorSet) nu7VarZ1.b : null;
        jmd jmdVar = (jmd) ra4Var.b;
        a aVar = jmdVar.c;
        boolean z = jmdVar.a == 3;
        View view = aVar.Y0;
        viewGroup.startViewTransition(view);
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.addListener(new sa4(viewGroup, view, z, jmdVar, this));
        }
        AnimatorSet animatorSet2 = this.d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
