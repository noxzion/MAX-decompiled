package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.startconversation.chat.PickChatMembers;

/* loaded from: classes2.dex */
public final class vpa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickChatMembers Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vpa(Continuation continuation, PickChatMembers pickChatMembers) {
        super(2, continuation);
        this.Y = pickChatMembers;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vpa vpaVar = (vpa) n((Set) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vpaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vpa vpaVar = new vpa(continuation, this.Y);
        vpaVar.X = obj;
        return vpaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        long[] jArrT0 = o23.t0((Set) this.X);
        k77[] k77VarArr = PickChatMembers.B0;
        PickChatMembers pickChatMembers = this.Y;
        pickChatMembers.getClass();
        k77 k77Var = PickChatMembers.B0[0];
        pickChatMembers.x0.b(pickChatMembers, jArrT0);
        return jue.a;
    }
}
