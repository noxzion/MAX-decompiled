package defpackage;

import kotlin.coroutines.Continuation;
import one.me.folders.list.FoldersListScreen;

/* loaded from: classes.dex */
public final class gs5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ FoldersListScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs5(Continuation continuation, FoldersListScreen foldersListScreen) {
        super(2, continuation);
        this.Y = foldersListScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gs5 gs5Var = (gs5) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gs5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gs5 gs5Var = new gs5(continuation, this.Y);
        gs5Var.X = obj;
        return gs5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof a34) {
            er5.c.R1((a34) sg9Var);
        }
        return jue.a;
    }
}
