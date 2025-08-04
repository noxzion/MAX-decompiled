package defpackage;

import android.animation.ObjectAnimator;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class qy2 extends ibe {
    public static final int[] A0 = {0, 1350, 2700, 4050};
    public static final int[] B0 = {667, 2017, 3367, 4717};
    public static final int[] C0 = {1000, 2350, 3700, 5050};
    public static final py1 D0 = new py1(5, Float.class, "animationFraction");
    public static final py1 E0 = new py1(6, Float.class, "completeEndFraction");
    public ObjectAnimator X;
    public final p85 Y;
    public final uy2 Z;
    public ObjectAnimator o;
    public int w0;
    public float x0;
    public float y0;
    public ne z0;

    public qy2(uy2 uy2Var) {
        super(1);
        this.w0 = 0;
        this.z0 = null;
        this.Z = uy2Var;
        this.Y = new p85();
    }

    @Override // defpackage.ibe
    public final void S() {
        this.w0 = 0;
        ((pn4) ((ArrayList) this.c).get(0)).c = this.Z.c[0];
        this.y0 = 0.0f;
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
        if (((pv6) this.b).isVisible()) {
            this.X.start();
        } else {
            x();
        }
    }

    @Override // defpackage.ibe
    public final void e0() {
        if (this.o == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, D0, 0.0f, 1.0f);
            this.o = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.o.setInterpolator(null);
            this.o.setRepeatCount(-1);
            this.o.addListener(new py2(this, 0));
        }
        if (this.X == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, E0, 0.0f, 1.0f);
            this.X = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.X.setInterpolator(this.Y);
            this.X.addListener(new py2(this, 1));
        }
        this.w0 = 0;
        ((pn4) ((ArrayList) this.c).get(0)).c = this.Z.c[0];
        this.y0 = 0.0f;
        this.o.start();
    }

    @Override // defpackage.ibe
    public final void f0() {
        this.z0 = null;
    }

    @Override // defpackage.ibe
    public final void x() {
        ObjectAnimator objectAnimator = this.o;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }
}
