package defpackage;

import java.util.Queue;

/* loaded from: classes2.dex */
public final class g1d extends f1d {
    public final Queue D0;
    public f1d E0;

    /* JADX WARN: Illegal instructions before constructor call */
    public g1d(g0d g0dVar) {
        long j = g0dVar.a;
        Queue queue = (Queue) g0dVar.m;
        super(j, ((f1d) queue.peek()).o, ((f1d) queue.peek()).X, g0dVar.d, g0dVar.e, ((f1d) queue.peek()).x0, g0dVar.h, ((f1d) queue.peek()).z0, ((f1d) queue.peek()).A0, ((f1d) queue.peek()).B0, g0dVar.k);
        this.D0 = queue;
        this.E0 = (f1d) queue.poll();
    }

    @Override // defpackage.f1d, defpackage.c0d
    public final void x() {
        super.x();
        Queue queue = this.D0;
        if (queue.isEmpty()) {
            return;
        }
        g0d g0dVar = new g0d(this.c, queue, 2);
        g0dVar.d = this.y0;
        g0dVar.f = this.B0;
        g0dVar.e = this.Z;
        g0dVar.h = this.w0;
        g0dVar.k = this.C0;
        u().a(new g1d(g0dVar));
    }

    @Override // defpackage.f1d
    public final uo8 y() {
        f1d f1dVar = this.E0;
        f1dVar.a = this.a;
        uo8 uo8VarY = f1dVar.y();
        uo8VarY.H = this.E0.C0;
        return uo8VarY;
    }

    @Override // defpackage.f1d
    public final long z(long j, i22 i22Var) {
        f1d f1dVar = this.E0;
        f1dVar.a = this.a;
        boolean z = f1dVar instanceof d1d;
        nd4 nd4Var = this.C0;
        String str = this.A0;
        long j2 = this.z0;
        long j3 = i22Var.a;
        if (z) {
            d1d d1dVar = (d1d) f1dVar;
            c1d c1dVar = new c1d(j3, d1dVar.F0);
            c1dVar.m = d1dVar.D0;
            c1dVar.n = d1dVar.E0;
            c1dVar.b = d1dVar.o;
            c1dVar.c = d1dVar.X;
            c1dVar.e = d1dVar.Z;
            c1dVar.o = d1dVar.G0;
            c1dVar.h = d1dVar.w0;
            c1dVar.d = d1dVar.Y;
            c1dVar.i = j2;
            c1dVar.j = str;
            c1dVar.g = d1dVar.x0;
            c1dVar.f = d1dVar.B0;
            c1dVar.k = nd4Var;
            d1d d1dVar2 = new d1d(c1dVar);
            this.E0 = d1dVar2;
            d1dVar2.a = this.a;
            return d1dVar2.z(j, i22Var);
        }
        if (!(f1dVar instanceof i1d)) {
            return super.z(j, i22Var);
        }
        i1d i1dVar = (i1d) f1dVar;
        h1d h1dVar = new h1d(j3, i1dVar.D0, i1dVar.E0);
        h1dVar.b = i1dVar.o;
        h1dVar.c = i1dVar.X;
        h1dVar.e = i1dVar.Z;
        h1dVar.h = i1dVar.w0;
        h1dVar.d = i1dVar.Y;
        h1dVar.i = j2;
        h1dVar.j = str;
        h1dVar.g = i1dVar.x0;
        h1dVar.n = i1dVar.F0;
        h1dVar.f = i1dVar.B0;
        h1dVar.k = nd4Var;
        i1d i1dVar2 = new i1d(h1dVar);
        this.E0 = i1dVar2;
        i1dVar2.a = this.a;
        return i1dVar2.z(j, i22Var);
    }
}
