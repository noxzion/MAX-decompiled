package defpackage;

/* loaded from: classes2.dex */
public final class f87 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public volatile boolean e;

    public f87(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        zsd zsdVar = (zsd) this.a.getValue();
        zsdVar.getClass();
        tic.a(new usd(zsdVar, 1), zsdVar.h, null, new xsd(11), null);
        fa5 fa5Var = (fa5) this.b.getValue();
        fa5Var.getClass();
        ov9 ov9VarR = new et9(new ea5(0, fa5Var), 0).r((qmc) fa5Var.d.get());
        nj4 nj4Var = fa5Var.c;
        nu9 nu9VarN = ov9VarR.n((qmc) nj4Var.get());
        da5 da5Var = new da5(fa5Var, 1);
        g95 g95Var = new g95(20);
        z26 z26Var = z3d.i;
        nu9VarN.a(new c97(da5Var, g95Var, z26Var));
        nu9 nu9VarN2 = fa5Var.i.n((qmc) nj4Var.get());
        g95 g95Var2 = new g95(21);
        gf6 gf6Var = z3d.j;
        new kt9(nu9VarN2, g95Var2, gf6Var, z26Var).f(new da5(fa5Var, 2)).a(new c97(new da5(fa5Var, 3), new g95(22), z26Var));
        l95 l95Var = (l95) this.c.getValue();
        lx7 lx7Var = new lx7(l95Var.b(), new i74(28), 3);
        t97 t97Var = l95Var.o;
        lx7Var.r((qmc) t97Var.getValue()).n((qmc) t97Var.getValue()).a(new c97(new d95(l95Var, 1), new i74(29), z26Var));
        new kt9(l95Var.Z.n((qmc) t97Var.getValue()), new g95(0), gf6Var, z26Var).f(new d95(l95Var, 2)).a(new c97(new d95(l95Var, 3), new g95(1), z26Var));
    }
}
