package defpackage;

import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class b00 {
    public final mbe a;
    public final g15 b;
    public final bf5 c;
    public final q16 d;
    public final y15 e;
    public final n83 f;

    public b00(bf5 bf5Var, mbe mbeVar, g15 g15Var) {
        this.a = mbeVar;
        this.b = g15Var;
        this.c = bf5Var;
        q16 q16Var = new q16(200, 0);
        this.d = q16Var;
        mbeVar.getClass();
        nbe nbeVar = (nbe) mbeVar;
        ExecutorService executorServiceF = ((x4a) nbeVar.a.getValue()).f(5, "preview-disk-cache");
        oid oidVar = cnc.a;
        this.e = new y15(executorServiceF, true);
        n83 n83Var = new n83();
        this.f = n83Var;
        vx7 vx7VarF = new nx7(new fx7(new a00(this)), new a00(this), 1).h(nbeVar.a()).f(nbeVar.b());
        bx7 bx7Var = new bx7(new rgc(6, q16Var), new a00(this), z3d.i);
        vx7VarF.a(bx7Var);
        n83Var.a(bx7Var);
    }
}
