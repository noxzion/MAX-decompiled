package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hdb extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ jdb w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hdb(edb edbVar, Continuation continuation, jdb jdbVar) {
        super(2, continuation);
        this.Z = edbVar;
        this.w0 = jdbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hdb) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hdb hdbVar = new hdb((edb) this.Z, continuation, this.w0);
        hdbVar.Y = obj;
        return hdbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            h42 h42Var = new h42((rj5) this.Y, this.w0, 9);
            this.X = 1;
            if (this.Z.c(h42Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
