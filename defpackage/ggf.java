package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ggf extends l5e implements i26 {
    public ahf X;
    public int Y;
    public final /* synthetic */ zgf Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ggf(zgf zgfVar, Continuation continuation) {
        super(2, continuation);
        this.Z = zgfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ggf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ggf(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        zgf zgfVar = this.Z;
        if (i == 0) {
            wx3.H(obj);
            xff xffVarA = zgf.a(zgfVar);
            this.Y = 1;
            obj = xffVarA.a(zgfVar.a, zgfVar.b, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ahf ahfVar = this.X;
                wx3.H(obj);
                return ahfVar;
            }
            wx3.H(obj);
        }
        ahf ahfVar2 = (ahf) obj;
        ahf ahfVarA = ahfVar2 != null ? ahf.a(ahfVar2, true, false, 15) : new ahf(zgfVar.a, zgfVar.b, false);
        xff xffVarA2 = zgf.a(zgfVar);
        this.X = ahfVarA;
        this.Y = 2;
        xffVarA2.getClass();
        return r1g.h(xffVarA2.a, new wff(xffVarA2, ahfVarA, 0), this) == pu3Var ? pu3Var : ahfVarA;
    }
}
