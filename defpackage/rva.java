package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rva extends l5e implements i26 {
    public final /* synthetic */ tva X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ i22 Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ long x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rva(tva tvaVar, int i, i22 i22Var, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.X = tvaVar;
        this.Y = i;
        this.Z = i22Var;
        this.w0 = j;
        this.x0 = j2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        rva rvaVar = (rva) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        rvaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rva(this.X, this.Y, this.Z, this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        hba hbaVar = (hba) this.X.e.getValue();
        hbaVar.c(new pba(0, this.Y, 3));
        hbaVar.h(new hge(b8a.d));
        hbaVar.f(yba.a);
        hbaVar.g(new dca(new hge(b8a.e)));
        hbaVar.d(new u42(this.X, this.Z, this.w0, this.x0));
        hbaVar.j();
        return jue.a;
    }
}
