package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.forward.ForwardPickerScreen;

/* loaded from: classes.dex */
public final class ew5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ForwardPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew5(Continuation continuation, ForwardPickerScreen forwardPickerScreen) {
        super(2, continuation);
        this.Y = forwardPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ew5 ew5Var = (ew5) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ew5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ew5 ew5Var = new ew5(continuation, this.Y);
        ew5Var.X = obj;
        return ew5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ((Boolean) this.X).getClass();
        k77[] k77VarArr = ForwardPickerScreen.M0;
        ForwardPickerScreen forwardPickerScreen = this.Y;
        forwardPickerScreen.y0().setStartIconDrawable(((pv5) forwardPickerScreen.u0().c).g());
        return jue.a;
    }
}
