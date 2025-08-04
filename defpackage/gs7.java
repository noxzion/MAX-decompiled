package defpackage;

import android.view.ViewGroup;
import java.util.Iterator;
import java.util.Map;
import kotlin.coroutines.Continuation;
import one.me.main.MainScreen;

/* loaded from: classes2.dex */
public final class gs7 extends l5e implements i26 {
    public final /* synthetic */ MainScreen X;
    public final /* synthetic */ fs7 Y;
    public final /* synthetic */ km4 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs7(MainScreen mainScreen, fs7 fs7Var, km4 km4Var, Continuation continuation) {
        super(2, continuation);
        this.X = mainScreen;
        this.Y = fs7Var;
        this.Z = km4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gs7 gs7Var = (gs7) n((pda) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gs7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gs7(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        km4 km4Var;
        wx3.H(obj);
        Iterator it = this.X.c.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            km4Var = this.Z;
            if (!zHasNext) {
                break;
            }
            ViewGroup viewGroup = (ViewGroup) ((Map.Entry) it.next()).getValue();
            if (!viewGroup.isAttachedToWindow()) {
                km4.d(km4Var, viewGroup);
            }
        }
        fs7 fs7Var = this.Y;
        if (!fs7Var.isAttachedToWindow()) {
            km4.d(km4Var, fs7Var);
        }
        return jue.a;
    }
}
