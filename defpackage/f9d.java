package defpackage;

import kotlin.coroutines.Continuation;
import one.me.settings.privacy.ui.SettingsPrivacyScreen;

/* loaded from: classes2.dex */
public final class f9d extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ SettingsPrivacyScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9d(Continuation continuation, SettingsPrivacyScreen settingsPrivacyScreen) {
        super(2, continuation);
        this.Y = settingsPrivacyScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        f9d f9dVar = (f9d) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        f9dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        f9d f9dVar = new f9d(continuation, this.Y);
        f9dVar.X = obj;
        return f9dVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        String str = (String) this.X;
        hba hbaVar = new hba(this.Y);
        hbaVar.i(str);
        hbaVar.j();
        return jue.a;
    }
}
