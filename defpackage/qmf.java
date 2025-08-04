package defpackage;

import kotlin.coroutines.Continuation;
import one.me.webapp.settings.WebAppSettingsScreen;

/* loaded from: classes2.dex */
public final class qmf extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ WebAppSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qmf(Continuation continuation, WebAppSettingsScreen webAppSettingsScreen) {
        super(2, continuation);
        this.Y = webAppSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qmf qmfVar = (qmf) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qmfVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qmf qmfVar = new qmf(continuation, this.Y);
        qmfVar.X = obj;
        return qmfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        wmf wmfVar = (wmf) this.X;
        WebAppSettingsScreen webAppSettingsScreen = this.Y;
        webAppSettingsScreen.Z.E(wmfVar.b);
        webAppSettingsScreen.getClass();
        ((nea) webAppSettingsScreen.X.T0(webAppSettingsScreen, WebAppSettingsScreen.w0[2])).setTitle(wmfVar.a);
        return jue.a;
    }
}
