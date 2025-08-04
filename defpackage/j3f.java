package defpackage;

import java.util.HashMap;

/* loaded from: classes2.dex */
public final class j3f {
    public final u98 a;
    public final l3f b;
    public final bf5 c;
    public final bd d;
    public final xmc e;
    public final qmc f;
    public final vmc g;
    public final zef h = new zef();
    public final HashMap i = new HashMap();

    public j3f(u98 u98Var, l3f l3fVar, bf5 bf5Var, bd bdVar, xmc xmcVar, qmc qmcVar, vmc vmcVar) {
        this.a = u98Var;
        this.b = l3fVar;
        this.c = bf5Var;
        this.d = bdVar;
        this.e = xmcVar;
        this.f = qmcVar;
        this.g = vmcVar;
    }

    public final synchronized void a(a3f a3fVar) {
        this.i.remove(a3fVar);
        iu7.a0(new w63(this.b.a(), 2, new g3f(a3fVar, 2)).l(), z3d.j, new g3f(a3fVar, 0), new f5(21, a3fVar));
    }
}
