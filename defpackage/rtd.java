package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rtd extends l5e implements i26 {
    public int X;
    public int Y;
    public final /* synthetic */ ktd Z;
    public final /* synthetic */ ttd w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rtd(ktd ktdVar, ttd ttdVar, Continuation continuation) {
        super(2, continuation);
        this.Z = ktdVar;
        this.w0 = ttdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rtd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rtd(this.Z, this.w0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i;
        f73 f73VarE;
        int i2;
        pu3 pu3Var = pu3.a;
        int i3 = this.Y;
        ktd ktdVar = this.Z;
        ttd ttdVar = this.w0;
        if (i3 == 0) {
            wx3.H(obj);
            boolean z = !ktdVar.z0;
            fa5 fa5Var = (fa5) ttdVar.Y.getValue();
            fa5Var.getClass();
            long j = ktdVar.a;
            udd.p("fa5", "markAsFavorite: stickerId=%d, favorite=%b", Long.valueOf(j), Boolean.valueOf(z));
            nj4 nj4Var = fa5Var.a;
            w63 w63Var = new w63(z ? new w63(new phd(((a95) nj4Var.get()).a(), new i74(23), 0), 2, new da5(fa5Var, 4)) : c73.a, 0, new w63(((a95) nj4Var.get()).a(), 2, new u85(0, j, z)));
            if (z) {
                udd.p("fa5", "addToFavorites: stickerId=%d", Long.valueOf(j));
                aa5 aa5Var = (aa5) fa5Var.g.get();
                aa5Var.getClass();
                f73VarE = new w63(new jhd(new s95(aa5Var, j, 1), 0).h(new mb1(13, ft.class)), 2, new g95(19)).k(aa5Var.d);
                i = 1;
            } else {
                i = 1;
                f73VarE = fa5Var.e(new long[]{j});
            }
            j73 j73VarG = new w63(w63Var, 0, f73VarE).f(new h95(i, j, z)).g(new u85(4, j, z));
            this.X = z ? 1 : 0;
            this.Y = i;
            if (e07.c(j73VarG, this) == pu3Var) {
                return pu3Var;
            }
            i2 = z ? 1 : 0;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = this.X;
            wx3.H(obj);
            i = 1;
        }
        ttdVar.B0.m(null, ktd.k(ktdVar, i2 != 0 ? i : 0, false, 7167));
        int i4 = i2 != 0 ? i : 0;
        taf.o(ttdVar.A0, new led(i4 != 0 ? phc.n : phc.x, i4 != 0 ? nca.e : nca.f));
        return jue.a;
    }
}
