package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class std extends l5e implements i26 {
    public int X;
    public int Y;
    public final /* synthetic */ hud Z;
    public final /* synthetic */ ttd w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public std(hud hudVar, ttd ttdVar, Continuation continuation) {
        super(2, continuation);
        this.Z = hudVar;
        this.w0 = ttdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((std) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new std(this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i;
        pu3 pu3Var = pu3.a;
        int i2 = this.Y;
        ttd ttdVar = this.w0;
        if (i2 == 0) {
            wx3.H(obj);
            hud hudVar = this.Z;
            int i3 = hudVar.Y != 2 ? 1 : 0;
            k77[] k77VarArr = ttd.L0;
            j73 j73VarD = ((l95) ttdVar.Z.getValue()).d(hudVar.a, hudVar.Y != 2);
            this.X = i3;
            this.Y = 1;
            if (e07.c(j73VarD, this) == pu3Var) {
                return pu3Var;
            }
            i = i3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.X;
            wx3.H(obj);
        }
        l05 l05Var = ttdVar.A0;
        boolean z = i != 0;
        taf.o(l05Var, new led(z ? phc.n : phc.x, z ? iaa.c : iaa.d));
        return jue.a;
    }
}
