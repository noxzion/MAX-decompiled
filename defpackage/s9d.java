package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s9d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ t9d Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9d(t9d t9dVar, int i, Continuation continuation) {
        super(2, continuation);
        this.Y = t9dVar;
        this.Z = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((s9d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new s9d(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        t9d t9dVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            lve lveVar = (lve) t9dVar.A0.getValue();
            this.X = 1;
            Object objU = xs7.U(((n3a) ((pae) lveVar.c.getValue())).b(), new kve(lveVar, this.Z, null), this);
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        this.X = 2;
        return t9d.q(t9dVar, this) == pu3Var ? pu3Var : jueVar;
    }
}
