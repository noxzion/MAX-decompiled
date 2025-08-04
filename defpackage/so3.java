package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class so3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ OneMeButton Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so3(OneMeButton oneMeButton, Continuation continuation) {
        super(2, continuation);
        this.Y = oneMeButton;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        so3 so3Var = (so3) n((Set) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        so3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        so3 so3Var = new so3(this.Y, continuation);
        so3Var.X = obj;
        return so3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int size = ((Set) this.X).size();
        OneMeButton oneMeButton = this.Y;
        if (size == 0) {
            oneMeButton.setVisibility(8);
            oneMeButton.c(null, true);
        } else {
            oneMeButton.setVisibility(0);
            oneMeButton.setText(h2a.I);
            oneMeButton.c(new Integer(size), true);
        }
        return jue.a;
    }
}
