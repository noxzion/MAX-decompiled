package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.appearancesettings.AppearanceSettingsScreen;

/* loaded from: classes.dex */
public final class vq extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ AppearanceSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq(AppearanceSettingsScreen appearanceSettingsScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = appearanceSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vq vqVar = (vq) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vqVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vq vqVar = new vq(this.Y, continuation);
        vqVar.X = obj;
        return vqVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List<g32> list = (List) this.X;
        k77[] k77VarArr = AppearanceSettingsScreen.Z;
        AppearanceSettingsScreen appearanceSettingsScreen = this.Y;
        appearanceSettingsScreen.getClass();
        ((c32) appearanceSettingsScreen.c.T0(appearanceSettingsScreen, AppearanceSettingsScreen.Z[0])).setThemeItems(list);
        return jue.a;
    }
}
