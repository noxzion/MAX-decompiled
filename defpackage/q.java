package defpackage;

import kotlin.coroutines.Continuation;
import one.me.aboutappsettings.AboutAppSettingsScreen;

/* loaded from: classes.dex */
public final class q extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ AboutAppSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Continuation continuation, AboutAppSettingsScreen aboutAppSettingsScreen) {
        super(2, continuation);
        this.Y = aboutAppSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        q qVar = (q) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        q qVar = new q(continuation, this.Y);
        qVar.X = obj;
        return qVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        boolean zF = hhd.f(sg9Var, v03.b);
        AboutAppSettingsScreen aboutAppSettingsScreen = this.Y;
        if (zF) {
            aboutAppSettingsScreen.getRouter().C();
        } else if (sg9Var instanceof u) {
            hhd.q(aboutAppSettingsScreen.getContext(), ((u) sg9Var).b);
        }
        return jue.a;
    }
}
