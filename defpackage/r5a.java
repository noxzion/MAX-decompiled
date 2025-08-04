package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r5a extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ s5a Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5a(s5a s5aVar, Continuation continuation) {
        super(2, continuation);
        this.Z = s5aVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((r5a) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        r5a r5aVar = new r5a(this.Z, continuation);
        r5aVar.Y = obj;
        return r5aVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            s5a s5aVar = this.Z;
            yc4[] yc4VarArr = {xs7.d(ou3Var, ((n3a) ((pae) s5aVar.a.getValue())).a(), new p5a(s5aVar, null), 2), xs7.d(ou3Var, ((n3a) ((pae) s5aVar.a.getValue())).a(), new q5a(s5aVar, null), 2)};
            this.X = 1;
            obj = new dd0(yc4VarArr).a(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
