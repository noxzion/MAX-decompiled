package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class lbd extends l5e implements i26 {
    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((lbd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new lbd(2, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        hba hbaVar = (hba) ff4.a.getAccessor().c(hba.class);
        hbaVar.i("Скачивание логов началось");
        hbaVar.b("Для успешного скачивания логов не покидайте экран");
        return hbaVar.j();
    }
}
