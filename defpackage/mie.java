package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class mie extends taf {
    public static final /* synthetic */ k77[] X;
    public final grd b = hrd.a(hw4.a);
    public final e3 c;
    public final List o;

    static {
        hc9 hc9Var = new hc9(mie.class, "loadJob", "getLoadJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        X = new k77[]{hc9Var};
    }

    public mie(x4a x4aVar) {
        e3 e3VarT = hwf.t();
        this.c = e3VarT;
        wia wiaVar = new wia("single", x4aVar.c());
        k77[] k77VarArr = x4a.p;
        k77 k77Var = k77VarArr[5];
        wia wiaVar2 = new wia("trnsmt", x4aVar.d(x4aVar.k));
        k77 k77Var2 = k77VarArr[4];
        wia wiaVar3 = new wia("net", x4aVar.d(x4aVar.j));
        k77 k77Var3 = k77VarArr[3];
        this.o = p23.B(wiaVar, wiaVar2, wiaVar3, new wia("single-low", x4aVar.d(x4aVar.i)));
        e3VarT.o1(this, X[0], taf.n(this, null, ru3.b, new lie(this, null), 1));
    }
}
