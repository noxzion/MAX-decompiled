package defpackage;

import android.animation.ObjectAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class xc7 extends ibe {
    public static final py1 y0 = new py1(8, Float.class, "animationFraction");
    public final p85 X;
    public final gd7 Y;
    public int Z;
    public ObjectAnimator o;
    public boolean w0;
    public float x0;

    public xc7(gd7 gd7Var) {
        super(3);
        this.Z = 1;
        this.Y = gd7Var;
        this.X = new p85();
    }

    @Override // defpackage.ibe
    public final void S() {
        h0();
    }

    @Override // defpackage.ibe
    public final void a0(mi0 mi0Var) {
    }

    @Override // defpackage.ibe
    public final void c0() {
    }

    @Override // defpackage.ibe
    public final void e0() {
        if (this.o == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, y0, 0.0f, 1.0f);
            this.o = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.o.setInterpolator(null);
            this.o.setRepeatCount(-1);
            this.o.addListener(new l6(7, this));
        }
        h0();
        this.o.start();
    }

    @Override // defpackage.ibe
    public final void f0() {
    }

    public final void h0() {
        this.w0 = true;
        this.Z = 1;
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            pn4 pn4Var = (pn4) it.next();
            gd7 gd7Var = this.Y;
            pn4Var.c = gd7Var.c[0];
            pn4Var.d = gd7Var.g / 2;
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
