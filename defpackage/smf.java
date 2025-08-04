package defpackage;

import kotlin.coroutines.Continuation;
import one.me.webapp.settings.WebAppSettingsScreen;

/* loaded from: classes2.dex */
public final class smf extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ WebAppSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public smf(Continuation continuation, WebAppSettingsScreen webAppSettingsScreen) {
        super(2, continuation);
        this.Y = webAppSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        smf smfVar = (smf) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        smfVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        smf smfVar = new smf(continuation, this.Y);
        smfVar.X = obj;
        return smfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        k77[] k77VarArr = WebAppSettingsScreen.w0;
        WebAppSettingsScreen webAppSettingsScreen = this.Y;
        webAppSettingsScreen.getClass();
        if (sg9Var instanceof v03) {
            webAppSettingsScreen.getRouter().C();
        } else if (sg9Var instanceof a34) {
            lkf.c.R1((a34) sg9Var);
        } else if (sg9Var instanceof vmf) {
            webAppSettingsScreen.getRouter().C();
            lkf.c.R1(((vmf) sg9Var).b);
        }
        return jue.a;
    }
}
