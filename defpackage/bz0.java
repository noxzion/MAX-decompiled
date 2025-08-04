package defpackage;

import org.apache.http.HttpStatus;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class bz0 extends taf implements vj1 {
    public final t97 X;
    public final t97 Y;
    public final grd Z;
    public final po1 b;
    public final t97 c;
    public final t97 o;
    public final t0c w0;
    public final l05 x0;

    public bz0(t97 t97Var, po1 po1Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.b = po1Var;
        this.c = t97Var2;
        this.o = t97Var3;
        this.X = t97Var;
        this.Y = t97Var4;
        grd grdVarA = hrd.a(hw4.a);
        this.Z = grdVarA;
        this.w0 = new t0c(grdVarA);
        this.x0 = new l05(0);
        vx0 vx0Var = (vx0) t97Var2.getValue();
        vx0Var.getClass();
        r((ea) ((py0) vx0Var).F0.getValue());
        ez3.N(new ck5(((py0) ((vx0) t97Var2.getValue())).D0, new zy0(this, null), 5), this.a);
        ez3.N(new ck5(((py0) ((vx0) t97Var2.getValue())).F0, new az0(this, null), 5), this.a);
        ((ep1) ((so1) t97Var.getValue())).d(this);
    }

    @Override // defpackage.vj1
    public final void j() {
        taf.o(this.x0, ch1.C);
    }

    public final vx0 q() {
        return (vx0) this.c.getValue();
    }

    public final void r(ea eaVar) {
        bz0 bz0Var = this;
        while (true) {
            grd grdVar = bz0Var.Z;
            Object value = grdVar.getValue();
            lg7 lg7VarC = hwf.c();
            hge hgeVar = new hge(r1a.t);
            int i = p1a.c;
            lg7VarC.add(new wy0(0, hgeVar));
            lg7VarC.add(new vy0(1, new hge(r1a.f), 0, o1a.a, null, new z6d(eaVar.b, true), Integer.valueOf(n1a.g), HttpStatus.SC_NOT_MODIFIED));
            lg7VarC.add(new vy0(2, new hge(r1a.h), 0, o1a.h, null, new z6d(eaVar.c, true), Integer.valueOf(n1a.j), HttpStatus.SC_NOT_MODIFIED));
            t97 t97Var = bz0Var.o;
            kb5 kb5Var = (kb5) ((jb5) t97Var.getValue());
            kb5Var.getClass();
            if (kb5Var.m(PmsKey.gsse, false)) {
                lg7VarC.add(new vy0(2, new hge(r1a.y), 0, o1a.j, null, new z6d(eaVar.d, true), Integer.valueOf(n1a.s), HttpStatus.SC_NOT_MODIFIED));
            }
            kb5 kb5Var2 = (kb5) ((jb5) t97Var.getValue());
            kb5Var2.getClass();
            if (kb5Var2.m(PmsKey.grse, false)) {
                lg7VarC.add(new vy0(3, new hge(r1a.w), 0, o1a.i, null, new z6d(eaVar.e, true), Integer.valueOf(n1a.k), HttpStatus.SC_NOT_MODIFIED));
            }
            lg7VarC.add(new xy0(new hge(r1a.u)));
            kb5 kb5Var3 = (kb5) ((jb5) t97Var.getValue());
            kb5Var3.getClass();
            if (kb5Var3.m(PmsKey.gcwr, false)) {
                lg7VarC.add(new wy0(1, new hge(r1a.j)));
                lg7VarC.add(new vy0(4, new hge(r1a.A), 1, o1a.k, new hge(r1a.B), new z6d(eaVar.g, true), Integer.valueOf(n1a.G0), 272));
            }
            if (grdVar.b(value, hwf.a(lg7VarC))) {
                return;
            } else {
                bz0Var = this;
            }
        }
    }
}
