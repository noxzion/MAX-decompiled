package defpackage;

import kotlin.coroutines.Continuation;
import me.leolin.shortcutbadger.ShortcutBadger;

/* loaded from: classes.dex */
public final class te0 extends l5e implements i26 {
    public /* synthetic */ int X;
    public final /* synthetic */ ue0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te0(ue0 ue0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ue0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        te0 te0Var = (te0) n(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2);
        jue jueVar = jue.a;
        te0Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        te0 te0Var = new te0(this.Y, continuation);
        te0Var.X = ((Number) obj).intValue();
        return te0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int i = this.X;
        if (i >= 0) {
            ShortcutBadger.applyCount(this.Y.a, i);
        }
        return jue.a;
    }
}
