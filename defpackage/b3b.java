package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class b3b extends mye {
    public static final z2b x = new z2b();
    public static final vd6 y = pa2.A();
    public a3b p;
    public Executor q;
    public y1d r;
    public xc4 s;
    public o4e t;
    public y4e u;
    public ydc v;
    public z1d w;

    @Override // defpackage.mye
    public final void C(Rect rect) {
        this.i = rect;
        hu1 hu1VarC = c();
        o4e o4eVar = this.t;
        if (hu1VarC == null || o4eVar == null) {
            return;
        }
        gt0.I(new as0(o4eVar, h(hu1VarC, n(hu1VarC)), b(), 5));
    }

    public final void F() {
        z1d z1dVar = this.w;
        if (z1dVar != null) {
            z1dVar.b();
            this.w = null;
        }
        xc4 xc4Var = this.s;
        if (xc4Var != null) {
            xc4Var.a();
            this.s = null;
        }
        ydc ydcVar = this.v;
        if (ydcVar != null) {
            ydcVar.release();
            this.v = null;
        }
        o4e o4eVar = this.t;
        if (o4eVar != null) {
            o4eVar.c();
            this.t = null;
        }
        this.u = null;
    }

    public final void G(a3b a3bVar) {
        gt0.i();
        if (a3bVar == null) {
            this.p = null;
            this.c = 2;
            r();
            return;
        }
        this.p = a3bVar;
        this.q = y;
        va0 va0Var = this.g;
        if ((va0Var != null ? va0Var.a : null) != null) {
            H((c3b) this.f, va0Var);
            q();
        }
        p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(c3b c3bVar, va0 va0Var) {
        Rect rect;
        gt0.i();
        hu1 hu1VarC = c();
        Objects.requireNonNull(hu1VarC);
        F();
        e07.p(null, this.t == null);
        Matrix matrix = this.j;
        boolean zN = hu1VarC.n();
        Size size = va0Var.a;
        Rect rect2 = this.i;
        if (rect2 != null) {
            rect = rect2;
        } else {
            rect = size != null ? new Rect(0, 0, size.getWidth(), size.getHeight()) : null;
        }
        Objects.requireNonNull(rect);
        o4e o4eVar = new o4e(1, 34, va0Var, matrix, zN, rect, h(hu1VarC, n(hu1VarC)), b(), hu1VarC.n() && n(hu1VarC));
        this.t = o4eVar;
        k5f k5fVar = this.m;
        if (k5fVar != null) {
            this.v = new ydc(hu1VarC, new s4e(k5fVar));
            this.t.a(new eq6(26, this));
            o4e o4eVar2 = this.t;
            int i = o4eVar2.f;
            int i2 = o4eVar2.i;
            Rect rect3 = o4eVar2.d;
            ba0 ba0Var = new ba0(UUID.randomUUID(), i, o4eVar2.a, rect3, hqe.g(hqe.e(rect3), i2), o4eVar2.i, o4eVar2.e, false);
            o4e o4eVar3 = (o4e) this.v.J(new ab0(this.t, Collections.singletonList(ba0Var))).get(ba0Var);
            Objects.requireNonNull(o4eVar3);
            o4eVar3.a(new hg9(this, 15, hu1VarC));
            this.u = o4eVar3.d(hu1VarC, true);
            o4e o4eVar4 = this.t;
            o4eVar4.getClass();
            gt0.i();
            o4eVar4.b();
            e07.p("Consumer can only be linked once.", !o4eVar4.j);
            o4eVar4.j = true;
            this.s = o4eVar4.l;
        } else {
            o4eVar.a(new eq6(26, this));
            y4e y4eVarD = this.t.d(hu1VarC, true);
            this.u = y4eVarD;
            this.s = y4eVarD.l;
        }
        if (this.p != null) {
            hu1 hu1VarC2 = c();
            o4e o4eVar5 = this.t;
            if (hu1VarC2 != null && o4eVar5 != null) {
                gt0.I(new as0(o4eVar5, h(hu1VarC2, n(hu1VarC2)), b(), 5));
            }
            a3b a3bVar = this.p;
            a3bVar.getClass();
            y4e y4eVar = this.u;
            y4eVar.getClass();
            this.q.execute(new hg9(a3bVar, 16, y4eVar));
        }
        y1d y1dVarD = y1d.d(c3bVar, va0Var.a);
        w30 w30Var = y1dVarD.b;
        w30Var.getClass();
        ((fc9) w30Var.f).j(pw1.k, va0Var.c);
        int iY = c3bVar.y();
        if (iY != 0) {
            w30Var.getClass();
            if (iY != 0) {
                ((fc9) w30Var.f).j(pye.t0, Integer.valueOf(iY));
            }
        }
        ia3 ia3Var = va0Var.d;
        if (ia3Var != null) {
            w30Var.c(ia3Var);
        }
        if (this.p != null) {
            y1dVarD.b(this.s, va0Var.b, ((Integer) ((br6) this.f).d(br6.E, -1)).intValue());
        }
        z1d z1dVar = this.w;
        if (z1dVar != null) {
            z1dVar.b();
        }
        z1d z1dVar2 = new z1d(new fp6(3, this));
        this.w = z1dVar2;
        y1dVarD.f = z1dVar2;
        this.r = y1dVarD;
        Object[] objArr = {y1dVarD.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
    }

    @Override // defpackage.mye
    public final pye f(boolean z, sye syeVar) {
        x.getClass();
        c3b c3bVar = z2b.a;
        ia3 ia3VarA = syeVar.a(c3bVar.t(), 1);
        if (z) {
            ia3VarA = ia3.s(ia3VarA, c3bVar);
        }
        if (ia3VarA == null) {
            return null;
        }
        return new c3b(hga.a(((hp6) l(ia3VarA)).b));
    }

    @Override // defpackage.mye
    public final Set j() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // defpackage.mye
    public final oye l(ia3 ia3Var) {
        return new hp6(fc9.e(ia3Var), 2);
    }

    public final String toString() {
        return "Preview:".concat(g());
    }

    @Override // defpackage.mye
    public final pye u(fu1 fu1Var, oye oyeVar) {
        ((fc9) oyeVar.o()).j(qq6.z, 34);
        return oyeVar.r();
    }

    @Override // defpackage.mye
    public final va0 x(ia3 ia3Var) {
        this.r.a(ia3Var);
        Object[] objArr = {this.r.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        uwb uwbVarA = this.g.a();
        uwbVarA.e = ia3Var;
        return uwbVarA.i();
    }

    @Override // defpackage.mye
    public final va0 y(va0 va0Var, va0 va0Var2) {
        H((c3b) this.f, va0Var);
        return va0Var;
    }

    @Override // defpackage.mye
    public final void z() {
        F();
    }
}
