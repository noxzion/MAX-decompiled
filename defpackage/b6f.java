package defpackage;

/* loaded from: classes2.dex */
public final class b6f implements j7f {
    public final t97 a;
    public final t97 b;
    public final grd c;
    public final t0c o;

    public b6f(t97 t97Var) {
        this.a = t97Var;
        this.b = ez3.O(3, new r9c(12, t97Var));
        grd grdVarA = hrd.a(null);
        this.c = grdVarA;
        this.o = new t0c(grdVarA);
    }

    public final k7f a() {
        return (k7f) this.b.getValue();
    }

    public final void b() {
        k7f k7fVarA = a();
        udd.q(k7fVarA.c, "Player. Clear");
        n45 n45Var = k7fVarA.o;
        n45Var.w2();
        n45Var.p2(null);
        n45Var.k2(0, 0);
        k7fVarA.Y = null;
        k7fVarA.Z = null;
        ((yya) this.a.getValue()).a(a());
    }

    public final void c(long j, h5f h5fVar, v2f v2fVar) {
        this.c.m(null, new t6f(j, h5fVar.b, h5fVar, 0.0f, v2fVar, 1, a(), (yya) this.a.getValue()));
        k7f k7fVarA = a();
        k7fVarA.g(1.0f);
        k7fVarA.K0(false);
        k7fVarA.Y = this;
        k7fVarA.H0(v2fVar);
    }

    @Override // defpackage.j7f
    public final void h() {
        grd grdVar;
        Object value;
        t6f t6fVar;
        if (this.b.a()) {
            do {
                grdVar = this.c;
                value = grdVar.getValue();
                t6fVar = (t6f) value;
            } while (!grdVar.b(value, t6fVar != null ? t6f.a(t6fVar, 3) : null));
        }
    }

    @Override // defpackage.j7f
    public final void i() {
        grd grdVar;
        Object value;
        t6f t6fVar;
        if (this.b.a()) {
            do {
                grdVar = this.c;
                value = grdVar.getValue();
                t6fVar = (t6f) value;
            } while (!grdVar.b(value, t6fVar != null ? t6f.a(t6fVar, 2) : null));
        }
    }

    @Override // defpackage.j7f
    public final void o() {
        grd grdVar;
        Object value;
        t6f t6fVar;
        if (this.b.a()) {
            do {
                grdVar = this.c;
                value = grdVar.getValue();
                t6fVar = (t6f) value;
            } while (!grdVar.b(value, t6fVar != null ? t6f.a(t6fVar, 4) : null));
            b();
        }
    }

    @Override // defpackage.j7f
    public final void t(float f) {
        a().g(f);
    }

    @Override // defpackage.j7f
    public final void u() {
        grd grdVar;
        Object value;
        t6f t6fVar;
        if (this.b.a()) {
            do {
                grdVar = this.c;
                value = grdVar.getValue();
                t6fVar = (t6f) value;
            } while (!grdVar.b(value, t6fVar != null ? t6f.a(t6fVar, 4) : null));
            b();
        }
    }
}
