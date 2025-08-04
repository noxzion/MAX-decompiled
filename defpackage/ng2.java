package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ng2 extends l5e implements i26 {
    public final /* synthetic */ ah2 X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng2(ah2 ah2Var, int i, Continuation continuation) {
        super(2, continuation);
        this.X = ah2Var;
        this.Y = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ng2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ng2(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = ah2.h1;
        ah2 ah2Var = this.X;
        k68 k68VarX = ah2Var.x();
        jue jueVar = jue.a;
        if (k68VarX == null) {
            return jueVar;
        }
        int i = a2a.l;
        l05 l05Var = ah2Var.R0;
        int i2 = this.Y;
        if (i2 == i) {
            boolean z = k68VarX instanceof b68;
            taf.o(l05Var, new g05(k68VarX.j(), k68VarX.h(), k68VarX.x(), (z && ((b68) k68VarX).X) ? ak4.Z : z ? ak4.X : ak4.c));
        } else if (i2 == a2a.m) {
            boolean z2 = k68VarX instanceof b68;
            taf.o(l05Var, new g05(k68VarX.j(), k68VarX.h(), k68VarX.x(), (z2 && ((b68) k68VarX).X) ? ak4.Y : z2 ? ak4.o : ak4.b));
        } else {
            int i3 = a2a.j;
            l05 l05Var2 = ah2Var.S0;
            if (i2 == i3) {
                hf2 hf2Var = hf2.c;
                long j = k68VarX.j();
                Long l = new Long(k68VarX.h());
                hf2Var.getClass();
                taf.o(l05Var2, hf2.Z1(j, l));
            } else if (i2 == a2a.k) {
                hf2 hf2Var2 = hf2.c;
                long j2 = k68VarX.j();
                hf2Var2.getClass();
                rf0.j(":chats?id=" + ah2Var.b + "&type=local&message_id=" + j2, l05Var2);
            } else if (i2 == a2a.c) {
                hf2 hf2Var3 = hf2.c;
                long j3 = k68VarX.j();
                hf2Var3.getClass();
                taf.o(l05Var2, hf2.Z1(j3, null));
            }
        }
        return jueVar;
    }
}
