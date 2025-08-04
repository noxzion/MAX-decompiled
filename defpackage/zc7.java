package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class zc7 extends ibe {
    public static final int[] A0 = {533, 567, 850, 750};
    public static final int[] B0 = {1267, 1000, 333, 0};
    public static final py1 C0 = new py1(9, Float.class, "animationFraction");
    public ObjectAnimator X;
    public final Interpolator[] Y;
    public final gd7 Z;
    public ObjectAnimator o;
    public int w0;
    public boolean x0;
    public float y0;
    public ne z0;

    public zc7(Context context, gd7 gd7Var) {
        super(2);
        this.w0 = 0;
        this.z0 = null;
        this.Z = gd7Var;
        this.Y = new Interpolator[]{AnimationUtils.loadInterpolator(context, glb.linear_indeterminate_line1_head_interpolator), AnimationUtils.loadInterpolator(context, glb.linear_indeterminate_line1_tail_interpolator), AnimationUtils.loadInterpolator(context, glb.linear_indeterminate_line2_head_interpolator), AnimationUtils.loadInterpolator(context, glb.linear_indeterminate_line2_tail_interpolator)};
    }

    @Override // defpackage.ibe
    public final void S() {
        h0();
    }

    @Override // defpackage.ibe
    public final void a0(mi0 mi0Var) {
        this.z0 = mi0Var;
    }

    @Override // defpackage.ibe
    public final void c0() {
        ObjectAnimator objectAnimator = this.X;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        x();
        if (((pv6) this.b).isVisible()) {
            this.X.setFloatValues(this.y0, 1.0f);
            this.X.setDuration((long) ((1.0f - this.y0) * 1800.0f));
            this.X.start();
        }
    }

    @Override // defpackage.ibe
    public final void e0() {
        ObjectAnimator objectAnimator = this.o;
        py1 py1Var = C0;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, py1Var, 0.0f, 1.0f);
            this.o = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.o.setInterpolator(null);
            this.o.setRepeatCount(-1);
            this.o.addListener(new yc7(this, 0));
        }
        if (this.X == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, py1Var, 1.0f);
            this.X = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.X.setInterpolator(null);
            this.X.addListener(new yc7(this, 1));
        }
        h0();
        this.o.start();
    }

    @Override // defpackage.ibe
    public final void f0() {
        this.z0 = null;
    }

    public final void h0() {
        this.w0 = 0;
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((pn4) it.next()).c = this.Z.c[0];
        }
    }

    @Override // defpackage.ibe
    public final void x() {
        ObjectAnimator objectAnimator = this.o;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }
}
