package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* loaded from: classes.dex */
public final class qa4 extends imd {
    public final ra4 c;

    public qa4(ra4 ra4Var) {
        this.c = ra4Var;
    }

    @Override // defpackage.imd
    public final void a(ViewGroup viewGroup) {
        ra4 ra4Var = this.c;
        jmd jmdVar = (jmd) ra4Var.b;
        View view = jmdVar.c.Y0;
        view.clearAnimation();
        viewGroup.endViewTransition(view);
        ((jmd) ra4Var.b).c(this);
        if (Log.isLoggable("FragmentManager", 2)) {
            jmdVar.toString();
        }
    }

    @Override // defpackage.imd
    public final void b(ViewGroup viewGroup) throws Resources.NotFoundException {
        ra4 ra4Var = this.c;
        boolean zU1 = ra4Var.U1();
        jmd jmdVar = (jmd) ra4Var.b;
        if (zU1) {
            jmdVar.c(this);
            return;
        }
        Context context = viewGroup.getContext();
        View view = jmdVar.c.Y0;
        nu7 nu7VarZ1 = ra4Var.Z1(context);
        if (nu7VarZ1 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        Animation animation = (Animation) nu7VarZ1.a;
        if (animation == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        if (jmdVar.a != 1) {
            view.startAnimation(animation);
            jmdVar.c(this);
            return;
        }
        viewGroup.startViewTransition(view);
        ix5 ix5Var = new ix5(animation, viewGroup, view);
        ix5Var.setAnimationListener(new pa4(jmdVar, viewGroup, view, this));
        view.startAnimation(ix5Var);
        if (Log.isLoggable("FragmentManager", 2)) {
            jmdVar.toString();
        }
    }
}
