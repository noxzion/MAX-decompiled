package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cw extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ fw w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw(grd grdVar, Continuation continuation, fw fwVar) {
        super(2, continuation);
        this.Z = grdVar;
        this.w0 = fwVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((cw) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        cw cwVar = new cw((grd) this.Z, continuation, this.w0);
        cwVar.Y = obj;
        return cwVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            bw bwVar = new bw((rj5) this.Y, this.w0);
            this.X = 1;
            if (this.Z.c(bwVar, this) == pu3Var) {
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
