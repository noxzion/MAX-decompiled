package defpackage;

import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class xee extends v2 {
    public la9 X;
    public bz5 Y;
    public final h96 Z;
    public ope o;

    public xee(h96 h96Var, ew0 ew0Var) {
        super(ew0Var);
        this.Z = h96Var;
    }

    @Override // defpackage.v2
    public final synchronized void h() {
        ope opeVar = this.o;
        opeVar.getClass();
        opeVar.p();
        super.h();
    }

    @Override // defpackage.m96
    public final void i() {
        this.o.getClass();
        ope opeVar = this.o;
        Objects.requireNonNull(opeVar);
        ((ew0) this.a).v(new mc4(4, opeVar));
    }

    @Override // defpackage.m96
    public final void k(p96 p96Var) {
        ((ew0) this.a).v(new my1(this, 4, p96Var));
    }

    @Override // defpackage.v2
    public final int l() {
        int size;
        ope opeVar = this.o;
        opeVar.getClass();
        synchronized (opeVar) {
            size = ((ArrayDeque) opeVar.c).size();
        }
        return size;
    }

    @Override // defpackage.v2
    public final void r(final int i, final long j) {
        final bz5 bz5Var = this.Y;
        bz5Var.getClass();
        this.X.getClass();
        ((ew0) this.a).v(new i4f() { // from class: wee
            @Override // defpackage.i4f
            public final void run() {
                xee xeeVar = this.a;
                int i2 = i;
                bz5 bz5Var2 = bz5Var;
                long j2 = j;
                xeeVar.getClass();
                p96 p96Var = new p96(i2, -1, bz5Var2.b, bz5Var2.c);
                ope opeVar = xeeVar.o;
                opeVar.getClass();
                opeVar.Q(p96Var, j2);
                LinkedHashMap linkedHashMap = b24.a;
                synchronized (b24.class) {
                }
            }
        });
    }

    @Override // defpackage.v2, defpackage.lf9
    public final void release() {
    }

    @Override // defpackage.v2
    public final void w(bz5 bz5Var) {
        this.Y = bz5Var;
    }

    @Override // defpackage.v2
    public final void x(la9 la9Var) {
        this.X = la9Var;
    }

    @Override // defpackage.v2
    public final void y(na4 na4Var) {
        this.o = new ope(this.Z, na4Var, (ew0) this.a);
    }

    @Override // defpackage.v2
    public final void z() {
        ((ew0) this.a).v(new mc4(3, this));
    }
}
