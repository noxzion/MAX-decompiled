package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.list.ChatsListWidget;

/* loaded from: classes.dex */
public final class pu2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatsListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu2(Continuation continuation, ChatsListWidget chatsListWidget) {
        super(2, continuation);
        this.Y = chatsListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pu2 pu2Var = (pu2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pu2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pu2 pu2Var = new pu2(continuation, this.Y);
        pu2Var.X = obj;
        return pu2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof a34) {
            qo3.c.R1((a34) sg9Var);
        } else if (sg9Var instanceof apd) {
            k77[] k77VarArr = ChatsListWidget.O0;
            apd apdVar = (apd) sg9Var;
            ((we1) this.Y.L0.getValue()).l(apdVar.b, apdVar.c, new uu2(sg9Var, 0));
        } else {
            boolean z = sg9Var instanceof hfa;
        }
        return jue.a;
    }
}
