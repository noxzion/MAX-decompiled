package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.addmembers.AddChatMembersScreen;

/* loaded from: classes2.dex */
public final class p9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ AddChatMembersScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9(Continuation continuation, AddChatMembersScreen addChatMembersScreen) {
        super(2, continuation);
        this.Y = addChatMembersScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        p9 p9Var = (p9) n((Set) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        p9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        p9 p9Var = new p9(continuation, this.Y);
        p9Var.X = obj;
        return p9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        long[] jArrT0 = o23.t0((Set) this.X);
        k77[] k77VarArr = AddChatMembersScreen.B0;
        AddChatMembersScreen addChatMembersScreen = this.Y;
        addChatMembersScreen.getClass();
        k77 k77Var = AddChatMembersScreen.B0[1];
        addChatMembersScreen.y0.b(addChatMembersScreen, jArrT0);
        return jue.a;
    }
}
