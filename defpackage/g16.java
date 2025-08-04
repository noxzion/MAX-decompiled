package defpackage;

import android.content.res.Resources;
import kotlin.coroutines.Continuation;
import ru.ok.messages.settings.FrgMessagesSettings;

/* loaded from: classes2.dex */
public final class g16 extends l5e implements i26 {
    public final /* synthetic */ FrgMessagesSettings X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g16(FrgMessagesSettings frgMessagesSettings, Continuation continuation) {
        super(2, continuation);
        this.X = frgMessagesSettings;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        g16 g16Var = (g16) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        g16Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new g16(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Resources.NotFoundException {
        wx3.H(obj);
        FrgMessagesSettings frgMessagesSettings = this.X;
        ((n1b) frgMessagesSettings.u1.getAccessor().c(n1b.class)).d();
        frgMessagesSettings.u1.f().O();
        return jue.a;
    }
}
