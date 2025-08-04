package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.startconversation.channel.PickSubscribersScreen;

/* loaded from: classes2.dex */
public final class pqa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickSubscribersScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pqa(PickSubscribersScreen pickSubscribersScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = pickSubscribersScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pqa pqaVar = (pqa) n((Set) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pqaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pqa pqaVar = new pqa(this.Y, continuation);
        pqaVar.X = obj;
        return pqaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        long[] jArrT0 = o23.t0((Set) this.X);
        k77[] k77VarArr = PickSubscribersScreen.D0;
        PickSubscribersScreen pickSubscribersScreen = this.Y;
        pickSubscribersScreen.getClass();
        k77 k77Var = PickSubscribersScreen.D0[0];
        pickSubscribersScreen.x0.b(pickSubscribersScreen, jArrT0);
        return jue.a;
    }
}
