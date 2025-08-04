package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g7b extends l5e implements i26 {
    public int X;
    public final /* synthetic */ q7b Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7b(q7b q7bVar, long j, int i, Continuation continuation) {
        super(2, continuation);
        this.Y = q7bVar;
        this.Z = j;
        this.w0 = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((g7b) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new g7b(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        mge hgeVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        boolean z = true;
        q7b q7bVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ia iaVar = (ia) q7bVar.A0.getValue();
            this.X = 1;
            obj = iaVar.a(this.w0, this.Z, q7bVar.c, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        uae uaeVar = (uae) obj;
        if (uaeVar != null) {
            k77[] k77VarArr = q7b.J0;
            q7bVar.getClass();
            String str = uaeVar.o;
            if (str == null || str.length() == 0) {
                String str2 = uaeVar.b;
                hgeVar = (iu7.F(str2) && hhd.f(str2, "io.exception")) ? new hge(cic.F) : (!iu7.F(str2) || hhd.f(str2, "io.exception")) ? new hge(cic.E) : new hge(cic.H);
                z = false;
            } else {
                hgeVar = new lge(str);
            }
            taf.o(q7bVar.F0, new u6b(hgeVar, null));
            if (z) {
                b7b b7bVar = b7b.c;
                b7b b7bVar2 = q7bVar.o;
                l05 l05Var = q7bVar.E0;
                if (b7bVar2 == b7bVar) {
                    s8b.c.getClass();
                    taf.o(l05Var, new a34(":profile/members?id=" + q7bVar.b + "&type=ADMIN"));
                } else {
                    taf.o(l05Var, v03.b);
                }
            }
        } else {
            k77[] k77VarArr2 = q7b.J0;
            q7bVar.getClass();
            b7b b7bVar3 = b7b.c;
            b7b b7bVar4 = q7bVar.o;
            l05 l05Var2 = q7bVar.E0;
            if (b7bVar4 == b7bVar3) {
                if (q7bVar.X) {
                    taf.o(q7bVar.F0, new u6b(new hge(i8a.J0), Integer.valueOf(phc.A)));
                }
                s8b.c.getClass();
                taf.o(l05Var2, new a34(":profile/members?id=" + q7bVar.b + "&type=ADMIN"));
            } else {
                taf.o(l05Var2, v03.b);
            }
        }
        return jue.a;
    }
}
