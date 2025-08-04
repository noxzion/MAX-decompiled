package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yxd extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kyd Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yxd(kyd kydVar, Continuation continuation) {
        super(2, continuation);
        this.Y = kydVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yxd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yxd(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        kyd kydVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            v2c v2cVar = (v2c) kydVar.Y.getValue();
            this.X = 1;
            obj = v2cVar.a(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        jue jueVar = jue.a;
        if (!zBooleanValue) {
            return jueVar;
        }
        taf.o(kydVar.E0, new p6d(phc.x, new hge(sca.C)));
        return jueVar;
    }
}
