package defpackage;

import android.util.Log;
import android.util.Size;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class xc4 {
    public static final Size k = new Size(0, 0);
    public static final AtomicInteger l = new AtomicInteger(0);
    public static final AtomicInteger m = new AtomicInteger(0);
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public sn1 d;
    public final vn1 e;
    public sn1 f;
    public final vn1 g;
    public final Size h;
    public final int i;
    public Class j;

    public xc4(Size size, int i) {
        this.h = size;
        this.i = i;
        final int i2 = 0;
        vn1 vn1VarF = hwf.f(new tn1(this) { // from class: vc4
            public final /* synthetic */ xc4 b;

            {
                this.b = this;
            }

            @Override // defpackage.tn1
            public final String z(sn1 sn1Var) {
                int i3 = i2;
                xc4 xc4Var = this.b;
                switch (i3) {
                    case 0:
                        synchronized (xc4Var.a) {
                            xc4Var.d = sn1Var;
                        }
                        return "DeferrableSurface-termination(" + xc4Var + ")";
                    default:
                        synchronized (xc4Var.a) {
                            xc4Var.f = sn1Var;
                        }
                        return "DeferrableSurface-close(" + xc4Var + ")";
                }
            }
        });
        this.e = vn1VarF;
        final int i3 = 1;
        this.g = hwf.f(new tn1(this) { // from class: vc4
            public final /* synthetic */ xc4 b;

            {
                this.b = this;
            }

            @Override // defpackage.tn1
            public final String z(sn1 sn1Var) {
                int i32 = i3;
                xc4 xc4Var = this.b;
                switch (i32) {
                    case 0:
                        synchronized (xc4Var.a) {
                            xc4Var.d = sn1Var;
                        }
                        return "DeferrableSurface-termination(" + xc4Var + ")";
                    default:
                        synchronized (xc4Var.a) {
                            xc4Var.f = sn1Var;
                        }
                        return "DeferrableSurface-close(" + xc4Var + ")";
                }
            }
        });
        if (hwf.l(3, "DeferrableSurface")) {
            m.incrementAndGet();
            l.get();
            toString();
            vn1VarF.b.c(new wc4(this, Log.getStackTraceString(new Exception())), pa2.j());
        }
    }

    public void a() {
        sn1 sn1Var;
        synchronized (this.a) {
            try {
                if (this.c) {
                    sn1Var = null;
                } else {
                    this.c = true;
                    this.f.b(null);
                    if (this.b == 0) {
                        sn1Var = this.d;
                        this.d = null;
                    } else {
                        sn1Var = null;
                    }
                    if (hwf.l(3, "DeferrableSurface")) {
                        toString();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sn1Var != null) {
            sn1Var.b(null);
        }
    }

    public final void b() {
        sn1 sn1Var;
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i2 = i - 1;
                this.b = i2;
                if (i2 == 0 && this.c) {
                    sn1Var = this.d;
                    this.d = null;
                } else {
                    sn1Var = null;
                }
                if (hwf.l(3, "DeferrableSurface")) {
                    toString();
                    if (this.b == 0) {
                        m.get();
                        l.decrementAndGet();
                        toString();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sn1Var != null) {
            sn1Var.b(null);
        }
    }

    public final ch7 c() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return new as6(1, new DeferrableSurface$SurfaceClosedException(this, "DeferrableSurface already closed."));
                }
                return e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0 && this.c) {
                    throw new DeferrableSurface$SurfaceClosedException(this, "Cannot begin use on a closed surface.");
                }
                this.b = i + 1;
                if (hwf.l(3, "DeferrableSurface")) {
                    if (this.b == 1) {
                        m.get();
                        l.incrementAndGet();
                        toString();
                    }
                    toString();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract ch7 e();
}
