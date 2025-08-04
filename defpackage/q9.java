package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class q9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ OneMeButton Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(OneMeButton oneMeButton, Continuation continuation) {
        super(2, continuation);
        this.Y = oneMeButton;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        q9 q9Var = (q9) n((Set) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        q9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        q9 q9Var = new q9(this.Y, continuation);
        q9Var.X = obj;
        return q9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int size = ((Set) this.X).size();
        OneMeButton oneMeButton = this.Y;
        if (size == 0) {
            oneMeButton.setVisibility(8);
        } else {
            oneMeButton.setVisibility(0);
            oneMeButton.c(new Integer(size), true);
        }
        return jue.a;
    }
}
