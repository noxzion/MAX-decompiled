package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class av extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ fw Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ z63 w0;
    public final /* synthetic */ z63 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av(fw fwVar, long j, a73 a73Var, a73 a73Var2, Continuation continuation) {
        super(2, continuation);
        this.Y = fwVar;
        this.Z = j;
        this.w0 = a73Var;
        this.x0 = a73Var2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((av) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        av avVar = new av(this.Y, this.Z, (a73) this.w0, (a73) this.x0, continuation);
        avVar.X = obj;
        return avVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        fw fwVar = this.Y;
        hu3 hu3Var = fwVar.t;
        pae paeVar = fwVar.b;
        xs7.E(ou3Var, hu3Var.plus(((n3a) paeVar).b()), null, new yu(this.Y, this.Z, this.w0, null), 2);
        return xs7.E(ou3Var, fwVar.t.plus(((n3a) paeVar).b()), null, new zu(this.Y, this.Z, this.x0, null), 2);
    }
}
