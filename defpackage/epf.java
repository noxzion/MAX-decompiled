package defpackage;

import kotlin.coroutines.Continuation;
import one.me.webapp.settings.WebAppsSettingScreen;

/* loaded from: classes2.dex */
public final class epf extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ WebAppsSettingScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public epf(Continuation continuation, WebAppsSettingScreen webAppsSettingScreen) {
        super(2, continuation);
        this.Y = webAppsSettingScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        epf epfVar = (epf) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        epfVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        epf epfVar = new epf(continuation, this.Y);
        epfVar.X = obj;
        return epfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        k77[] k77VarArr = WebAppsSettingScreen.X;
        WebAppsSettingScreen webAppsSettingScreen = this.Y;
        webAppsSettingScreen.getClass();
        if (sg9Var instanceof v03) {
            webAppsSettingScreen.getRouter().C();
        } else if (sg9Var instanceof a34) {
            lkf.c.R1((a34) sg9Var);
        }
        return jue.a;
    }
}
