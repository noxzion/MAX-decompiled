package defpackage;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class m3f extends ibe implements h9f, g9f {
    public i26 X;
    public rz Y;
    public Long Z;
    public i26 o;
    public ObjectAnimator w0;
    public final AccelerateDecelerateInterpolator x0;

    public m3f() {
        super(new u1c(27));
        this.x0 = new AccelerateDecelerateInterpolator();
    }

    @Override // defpackage.g9f
    public final float[] e(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.b;
        if (viewGroup == null) {
            viewGroup = null;
        }
        float[] fArr = ((on8) viewGroup.getBackground()).p;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        if (z) {
            fArrCopyOf[0] = 0.0f;
            fArrCopyOf[1] = 0.0f;
            fArrCopyOf[2] = 0.0f;
            fArrCopyOf[3] = 0.0f;
        }
        return fArrCopyOf;
    }

    @Override // defpackage.h9f
    public final boolean m() {
        return ek8.L((t97) this.c);
    }

    @Override // defpackage.h9f
    public final void o(b9f b9fVar, rz rzVar, long j, boolean z, boolean z2) {
        ObjectAnimator objectAnimator;
        int i = 12;
        this.Z = Long.valueOf(j);
        this.Y = rzVar;
        ((f9f) Q()).a(b9fVar);
        f9f f9fVar = (f9f) Q();
        ViewGroup viewGroup = (ViewGroup) this.b;
        if (viewGroup == null) {
            viewGroup = null;
        }
        g9f g9fVar = viewGroup instanceof g9f ? (g9f) viewGroup : null;
        f9fVar.setCorners(g9fVar != null ? g9fVar.e(z) : e(z));
        ((f9f) Q()).setVideoContentMode(rzVar instanceof h5f ? c9f.b : c9f.a);
        a24.Z(Q(), 300L, new wfc(i, this));
        ((f9f) Q()).setOnLongClickListener(new wk0(10, this));
        u();
        if (z2 && ((f9f) Q()).getAlpha() < 1.0f && ((objectAnimator = this.w0) == null || !objectAnimator.isRunning())) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(Q(), (Property<View, Float>) View.ALPHA, ((f9f) Q()).getAlpha(), 1.0f);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.setInterpolator(this.x0);
            objectAnimatorOfFloat.start();
            this.w0 = objectAnimatorOfFloat;
        }
        View viewQ = Q();
        if (viewQ.isAttachedToWindow()) {
            viewQ.addOnAttachStateChangeListener(new q40(viewQ, i, this));
            return;
        }
        f9f f9fVar2 = (f9f) Q();
        if (f9fVar2.b == null || f9fVar2.getChildCount() <= 0) {
            return;
        }
        t();
    }

    @Override // defpackage.h9f
    public final boolean r() {
        t97 t97Var = (t97) this.c;
        if (t97Var.a()) {
            f9f f9fVar = (f9f) t97Var.getValue();
            if (f9fVar.b != null && f9fVar.getChildCount() > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.h9f
    public final void setVideoClickListener(i26 i26Var) {
        this.o = i26Var;
    }

    @Override // defpackage.h9f
    public final void setVideoLongClickListener(i26 i26Var) {
        this.X = i26Var;
    }

    @Override // defpackage.h9f
    public final void t() {
        t97 t97Var = (t97) this.c;
        if (t97Var.a()) {
            f9f f9fVar = (f9f) t97Var.getValue();
            ObjectAnimator objectAnimator = this.w0;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            f9fVar.setAlpha(0.0f);
            f9fVar.setVisibility(8);
            f9fVar.b();
        }
    }
}
