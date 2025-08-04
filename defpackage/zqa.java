package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class zqa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ OneMeButton Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqa(OneMeButton oneMeButton, Continuation continuation) {
        super(2, continuation);
        this.Y = oneMeButton;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zqa zqaVar = (zqa) n((Set) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zqaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zqa zqaVar = new zqa(this.Y, continuation);
        zqaVar.X = obj;
        return zqaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int size = ((Set) this.X).size();
        Integer num = new Integer(size);
        OneMeButton oneMeButton = this.Y;
        oneMeButton.c(num, true);
        oneMeButton.setEnabled(size > 0);
        return jue.a;
    }
}
