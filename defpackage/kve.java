package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kve extends l5e implements i26 {
    public int X;
    public final /* synthetic */ lve Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kve(lve lveVar, int i, Continuation continuation) {
        super(2, continuation);
        this.Y = lveVar;
        this.Z = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((kve) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kve(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        lve lveVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            pk pkVar = (pk) lveVar.a.getValue();
            eze ezeVar = new eze();
            ezeVar.v = this.Z;
            pn2 pn2Var = new pn2(null, 0L, new ra3(new gze(ezeVar)), false);
            this.X = 1;
            obj = ((gy9) pkVar).K(pn2Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        gze gzeVar = ((la3) obj).o;
        if (gzeVar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        ((kp) ((ip) lveVar.b.getValue())).w(gzeVar);
        return jue.a;
    }
}
