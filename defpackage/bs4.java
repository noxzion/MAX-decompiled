package defpackage;

import android.graphics.RectF;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public abstract class bs4 {
    public final ou3 a;
    public final grd b;
    public final grd c;
    public final hcd d;
    public final hcd e;
    public final pj5 f;
    public final t97 g;
    public final t97 h;
    public final grd i;
    public final grd j;
    public es4 k;
    public final AtomicLong l;
    public final AtomicLong m;

    public bs4(ou3 ou3Var) {
        this.a = ou3Var;
        t97 t97VarD = z7b.a.d();
        grd grdVarA = hrd.a(null);
        this.b = grdVarA;
        grd grdVarA2 = hrd.a(hw4.a);
        this.c = grdVarA2;
        this.d = icd.b(0, 0, 0, 7);
        this.e = icd.b(0, 0, 0, 7);
        this.f = ez3.J(new v11(new ik5(grdVarA, 2), grdVarA2, new z9(3, (Continuation) null, 10), 4), ((n3a) ((pae) t97VarD.getValue())).a());
        this.g = ez3.O(3, new xd3(20));
        this.h = ez3.O(3, new xd3(21));
        this.i = hrd.a(null);
        grd grdVarA3 = hrd.a(null);
        this.j = grdVarA3;
        this.l = new AtomicLong();
        this.m = new AtomicLong();
        ez3.N(ez3.J(new ck5(grdVarA3, new zr4(this, null), 5), ((n3a) ((pae) t97VarD.getValue())).a()), ou3Var);
    }

    public abstract void a(int i);

    public abstract void b();

    public final ds4 c() {
        return (ds4) this.h.getValue();
    }

    public abstract boolean d();

    public abstract long e();

    public final ur4 f() {
        return (ur4) this.g.getValue();
    }

    public abstract void g(int i);

    public abstract Object h(String str, RectF rectF, Continuation continuation);

    public abstract jue i();

    public abstract void j();

    public abstract void k();

    public abstract Object l(Continuation continuation);

    public abstract void m(int i, String str);
}
