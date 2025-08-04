package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.changeowner.ChangeOwnerScreen;

/* loaded from: classes2.dex */
public final class a02 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChangeOwnerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a02(Continuation continuation, ChangeOwnerScreen changeOwnerScreen) {
        super(2, continuation);
        this.Y = changeOwnerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        a02 a02Var = (a02) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        a02Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        a02 a02Var = new a02(continuation, this.Y);
        a02Var.X = obj;
        return a02Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        b02 b02Var = (b02) this.X;
        if (!(b02Var instanceof b02)) {
            throw new NoWhenBranchMatchedException();
        }
        hba hbaVar = new hba(this.Y);
        hbaVar.h(b02Var.a);
        Integer num = b02Var.b;
        if (num != null) {
            hbaVar.f(new vba(num.intValue()));
        }
        hbaVar.j();
        return jue.a;
    }
}
