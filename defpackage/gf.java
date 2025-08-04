package defpackage;

import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public abstract class gf extends rrd {
    public final int j;
    public int k;

    public gf(View view, sy6 sy6Var, int i, u16 u16Var, int i2) {
        super(view, sy6Var, (i2 & 16) != 0 ? null : u16Var, 7);
        this.j = 8;
        this.k = -1;
        eaf.l(view, new ff(i, this));
    }

    public static final nsf f(gf gfVar, nsf nsfVar) {
        if (gfVar.f == 0) {
            return nsfVar;
        }
        qy6 qy6VarF = nsfVar.a.f(7);
        if (qy6VarF.d > gfVar.f) {
            return nsfVar;
        }
        esf dsfVar = Build.VERSION.SDK_INT >= 30 ? new dsf(nsfVar) : new csf(nsfVar);
        dsfVar.c(7, qy6.b(qy6VarF.a, qy6VarF.b, qy6VarF.c, gfVar.f));
        return dsfVar.b();
    }

    @Override // defpackage.rrd
    public final void b(nsf nsfVar, up0 up0Var) {
        lsf lsfVar = nsfVar.a;
        qy6 qy6VarF = lsfVar.f(this.d);
        int i = this.j;
        qy6 qy6VarF2 = lsfVar.f(i);
        if (lsfVar.o(i)) {
            qy6VarF = qy6VarF2;
        }
        a(qy6VarF, up0Var);
    }

    @Override // defpackage.rrd
    public final void c(nsf nsfVar) {
        if (this.k != -1) {
            esf dsfVar = Build.VERSION.SDK_INT >= 30 ? new dsf(nsfVar) : new csf(nsfVar);
            dsfVar.c(8, qy6.e);
            dsfVar.h(8, false);
            nsfVar = dsfVar.b();
        }
        super.c(nsfVar);
    }

    @Override // defpackage.rrd
    public final nsf d(nsf nsfVar) {
        return nsfVar;
    }

    @Override // defpackage.rrd
    public final void e() {
        this.g = false;
        View view = this.a;
        if (!view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(new ef(view, 0));
        } else {
            WeakHashMap weakHashMap = eaf.a;
            r9f.c(view);
        }
    }

    public void g(nsf nsfVar, s5c s5cVar) {
    }

    public abstract nsf h(nsf nsfVar);

    public abstract void i();

    public void j() {
    }
}
