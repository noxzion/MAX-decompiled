package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u32 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ o42 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u32(o42 o42Var, Continuation continuation) {
        super(2, continuation);
        this.Y = o42Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        u32 u32Var = (u32) n((sz1) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        u32Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        u32 u32Var = new u32(this.Y, continuation);
        u32Var.X = obj;
        return u32Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sz1 sz1Var = (sz1) this.X;
        o42 o42Var = this.Y;
        sz1 sz1Var2 = (sz1) o42Var.i.getValue();
        if ((sz1Var2 != null ? sz1Var2.b : null) == rz1.c) {
            o42Var.i.setValue(sz1Var);
        }
        k77[] k77VarArr = o42.x;
        o42Var.d(o42Var.s());
        return jue.a;
    }
}
