package defpackage;

import java.util.Map;
import kotlin.coroutines.Continuation;
import one.me.settings.privacy.ui.blacklist.SettingsBlacklistScreen;

/* loaded from: classes2.dex */
public final class d6d extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ SettingsBlacklistScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6d(Continuation continuation, SettingsBlacklistScreen settingsBlacklistScreen) {
        super(2, continuation);
        this.Y = settingsBlacklistScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        d6d d6dVar = (d6d) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        d6dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        d6d d6dVar = new d6d(continuation, this.Y);
        d6dVar.X = obj;
        return d6dVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        Map map = (Map) this.X;
        k77[] k77VarArr = SettingsBlacklistScreen.Z;
        SettingsBlacklistScreen settingsBlacklistScreen = this.Y;
        settingsBlacklistScreen.getClass();
        ((p4a) settingsBlacklistScreen.X.T0(settingsBlacklistScreen, SettingsBlacklistScreen.Z[1])).setVisibility(map.values().isEmpty() ? 0 : 8);
        settingsBlacklistScreen.Y.E(o23.s0(map.values()));
        return jue.a;
    }
}
