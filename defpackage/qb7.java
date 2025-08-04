package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class qb7 implements jc7, ms1 {
    public final nc7 b;
    public final ev1 c;
    public final Object a = new Object();
    public boolean o = false;

    public qb7(nc7 nc7Var, ev1 ev1Var) {
        this.b = nc7Var;
        this.c = ev1Var;
        if (nc7Var.R().d.a(ob7.o)) {
            ev1Var.e();
        } else {
            ev1Var.s();
        }
        nc7Var.R().a(this);
    }

    @Override // defpackage.ms1
    public final fu1 a() {
        return this.c.G0;
    }

    public final nc7 c() {
        nc7 nc7Var;
        synchronized (this.a) {
            nc7Var = this.b;
        }
        return nc7Var;
    }

    public final List e() {
        List listUnmodifiableList;
        synchronized (this.a) {
            listUnmodifiableList = Collections.unmodifiableList(this.c.w());
        }
        return listUnmodifiableList;
    }

    public final void i() {
        synchronized (this.a) {
            try {
                if (this.o) {
                    return;
                }
                onStop(this.b);
                this.o = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @lx9(nb7.ON_DESTROY)
    public void onDestroy(nc7 nc7Var) {
        synchronized (this.a) {
            ev1 ev1Var = this.c;
            ev1Var.z((ArrayList) ev1Var.w());
        }
    }

    @lx9(nb7.ON_PAUSE)
    public void onPause(nc7 nc7Var) {
        this.c.a.j(false);
    }

    @lx9(nb7.ON_RESUME)
    public void onResume(nc7 nc7Var) {
        this.c.a.j(true);
    }

    @lx9(nb7.ON_START)
    public void onStart(nc7 nc7Var) {
        synchronized (this.a) {
            try {
                if (!this.o) {
                    this.c.e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @lx9(nb7.ON_STOP)
    public void onStop(nc7 nc7Var) {
        synchronized (this.a) {
            try {
                if (!this.o) {
                    this.c.s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q() {
        synchronized (this.a) {
            try {
                if (this.o) {
                    this.o = false;
                    if (this.b.R().d.a(ob7.o)) {
                        onStart(this.b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
