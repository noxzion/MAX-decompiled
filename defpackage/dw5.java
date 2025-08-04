package defpackage;

import android.view.View;
import android.view.ViewGroup;
import kotlin.coroutines.Continuation;
import one.me.chats.forward.ForwardPickerScreen;

/* loaded from: classes.dex */
public final class dw5 extends l5e implements i26 {
    public final /* synthetic */ View X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw5(ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.X = viewGroup;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        dw5 dw5Var = (dw5) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        dw5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dw5((ViewGroup) this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ek8.g(this.X, ForwardPickerScreen.N0, null);
        return jue.a;
    }
}
