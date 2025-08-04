package defpackage;

import kotlin.coroutines.Continuation;
import one.me.settings.SettingsListScreen;

/* loaded from: classes2.dex */
public final class y7d extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ SettingsListScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7d(SettingsListScreen settingsListScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = settingsListScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        y7d y7dVar = (y7d) n((u9d) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        y7dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        y7d y7dVar = new y7d(this.Y, continuation);
        y7dVar.X = obj;
        return y7dVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        u9d u9dVar = (u9d) this.X;
        k77[] k77VarArr = SettingsListScreen.D0;
        SettingsListScreen settingsListScreen = this.Y;
        settingsListScreen.o0().setTopBarContent(u9dVar);
        ((nea) settingsListScreen.Z.T0(settingsListScreen, SettingsListScreen.D0[1])).setTitle(u9dVar.c);
        return jue.a;
    }
}
