package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.webapp.settings.WebAppsSettingScreen;

/* loaded from: classes2.dex */
public final class dpf extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ WebAppsSettingScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpf(Continuation continuation, WebAppsSettingScreen webAppsSettingScreen) {
        super(2, continuation);
        this.Y = webAppsSettingScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        dpf dpfVar = (dpf) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        dpfVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        dpf dpfVar = new dpf(continuation, this.Y);
        dpfVar.X = obj;
        return dpfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.o.E((List) this.X);
        return jue.a;
    }
}
