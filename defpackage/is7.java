package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.main.MainScreen;

/* loaded from: classes2.dex */
public final class is7 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MainScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is7(MainScreen mainScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = mainScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        is7 is7Var = (is7) n((dv3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        is7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        is7 is7Var = new is7(this.Y, continuation);
        is7Var.X = obj;
        return is7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        dv3 dv3Var = (dv3) this.X;
        j06 j06Var = MainScreen.Z;
        n0a n0aVarN0 = this.Y.n0();
        int i = k6a.e;
        int i2 = dv3Var.a;
        n0aVarN0.getClass();
        int i3 = 0;
        while (true) {
            if (!(i3 < n0aVarN0.getChildCount())) {
                return jue.a;
            }
            int i4 = i3 + 1;
            View childAt = n0aVarN0.getChildAt(i3);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            Object objE = hhd.E(childAt, wqb.tag_tab_item);
            m0a m0aVar = objE instanceof m0a ? (m0a) objE : null;
            if (m0aVar != null && m0aVar.c == i) {
                ((sp0) childAt).setCounter(i2);
            }
            i3 = i4;
        }
    }
}
