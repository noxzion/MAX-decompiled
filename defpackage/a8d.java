package defpackage;

import kotlin.coroutines.Continuation;
import one.me.settings.SettingsListScreen;

/* loaded from: classes2.dex */
public final class a8d extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ SettingsListScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8d(SettingsListScreen settingsListScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = settingsListScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((a8d) n((h05) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        a8d a8dVar = new a8d(this.Y, continuation);
        a8dVar.X = obj;
        return a8dVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        h05 h05Var = (h05) this.X;
        v7d v7dVar = h05Var instanceof v7d ? (v7d) h05Var : null;
        boolean z = v7dVar instanceof v7d;
        jue jueVar = jue.a;
        if (z) {
            SettingsListScreen settingsListScreen = this.Y;
            hhd.q(settingsListScreen.getContext(), v7dVar.a);
            CharSequence charSequenceA = v7dVar.b.a(settingsListScreen.getContext());
            if (charSequenceA != null && hhd.y()) {
                hba hbaVar = (hba) settingsListScreen.w0.getValue();
                hbaVar.f(new vba(phc.s));
                hbaVar.i(charSequenceA);
                hbaVar.j();
            }
        }
        return jueVar;
    }
}
