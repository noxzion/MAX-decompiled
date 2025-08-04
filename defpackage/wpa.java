package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class wpa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ OneMeButton Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wpa(OneMeButton oneMeButton, Continuation continuation) {
        super(2, continuation);
        this.Y = oneMeButton;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wpa wpaVar = (wpa) n((Set) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wpaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wpa wpaVar = new wpa(this.Y, continuation);
        wpaVar.X = obj;
        return wpaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int size = ((Set) this.X).size();
        OneMeButton oneMeButton = this.Y;
        if (size == 0) {
            oneMeButton.setText(lca.v);
            oneMeButton.c(null, true);
        } else {
            oneMeButton.setText(lca.u);
            oneMeButton.c(new Integer(size), true);
        }
        return jue.a;
    }
}
