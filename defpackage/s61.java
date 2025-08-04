package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calllist.ui.page.CallHistoryPageScreen;

/* loaded from: classes.dex */
public final class s61 extends l5e implements i26 {
    public /* synthetic */ boolean X;
    public final /* synthetic */ CallHistoryPageScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s61(CallHistoryPageScreen callHistoryPageScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = callHistoryPageScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        s61 s61Var = (s61) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        s61Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        s61 s61Var = new s61(this.Y, continuation);
        s61Var.X = ((Boolean) obj).booleanValue();
        return s61Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        wx3.H(obj);
        boolean z = this.X;
        kk9 kk9Var = CallHistoryPageScreen.y0;
        grd grdVar = this.Y.n0().z0;
        do {
            value = grdVar.getValue();
            ((Boolean) value).getClass();
        } while (!grdVar.b(value, Boolean.valueOf(z)));
        return jue.a;
    }
}
