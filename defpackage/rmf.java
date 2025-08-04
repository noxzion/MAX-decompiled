package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.webapp.settings.WebAppSettingsScreen;

/* loaded from: classes2.dex */
public final class rmf extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ WebAppSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rmf(Continuation continuation, WebAppSettingsScreen webAppSettingsScreen) {
        super(2, continuation);
        this.Y = webAppSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        rmf rmfVar = (rmf) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        rmfVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        rmf rmfVar = new rmf(continuation, this.Y);
        rmfVar.X = obj;
        return rmfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        umf umfVar = (umf) this.X;
        k77[] k77VarArr = WebAppSettingsScreen.w0;
        WebAppSettingsScreen webAppSettingsScreen = this.Y;
        webAppSettingsScreen.getClass();
        if (!(umfVar instanceof umf)) {
            throw new NoWhenBranchMatchedException();
        }
        mif mifVar = webAppSettingsScreen.Y;
        if (mifVar != null) {
            mifVar.c(umfVar.b, umfVar.a, null);
        }
        return jue.a;
    }
}
