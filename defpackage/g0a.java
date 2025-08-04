package defpackage;

import android.app.Activity;
import kotlin.coroutines.Continuation;
import one.me.android.MainActivity;
import one.me.android.root.RootController;
import one.me.appupdate.forceupdate.ForceUpdateScreen;

/* loaded from: classes.dex */
public final class g0a extends l5e implements i26 {
    public final /* synthetic */ h0a X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0a(h0a h0aVar, Continuation continuation) {
        super(2, continuation);
        this.X = h0aVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((g0a) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new g0a(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        Activity activityD = ((y3a) this.X.f.getValue()).f().C().d();
        MainActivity mainActivity = activityD instanceof MainActivity ? (MainActivity) activityD : null;
        jue jueVar = jue.a;
        if (mainActivity == null) {
            return jueVar;
        }
        RootController rootControllerT = a06.t(mainActivity);
        vgc vgcVar = (vgc) o23.f0(rootControllerT.C().e());
        if ((vgcVar != null ? vgcVar.a : null) instanceof ForceUpdateScreen) {
            return jueVar;
        }
        wj6 wj6Var = rootControllerT.C().e().isEmpty() ^ true ? new wj6(0) : null;
        rootControllerT.C().R(n06.f(new ForceUpdateScreen(), wj6Var, wj6Var));
        return jueVar;
    }
}
