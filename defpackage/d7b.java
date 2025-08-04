package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d7b extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ q7b Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7b(q7b q7bVar, Continuation continuation) {
        super(2, continuation);
        this.Z = q7bVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((d7b) n((wia) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        d7b d7bVar = new d7b(this.Z, continuation);
        d7bVar.Y = obj;
        return d7bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        mc9 mc9Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            wia wiaVar = (wia) this.Y;
            i22 i22Var = (i22) wiaVar.a;
            tf3 tf3Var = (tf3) wiaVar.b;
            q7b q7bVar = this.Z;
            if (!q7bVar.D0) {
                grd grdVar = q7bVar.B0;
                this.Y = grdVar;
                this.X = 1;
                obj = q7b.q(q7bVar, i22Var, tf3Var, false, this);
                if (obj == pu3Var) {
                    return pu3Var;
                }
                mc9Var = grdVar;
            }
            return jue.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mc9Var = (mc9) this.Y;
        wx3.H(obj);
        mc9Var.setValue(obj);
        return jue.a;
    }
}
