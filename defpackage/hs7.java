package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.main.MainScreen;

/* loaded from: classes2.dex */
public final class hs7 extends l5e implements i26 {
    public /* synthetic */ boolean X;
    public final /* synthetic */ MainScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs7(MainScreen mainScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = mainScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        hs7 hs7Var = (hs7) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        hs7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hs7 hs7Var = new hs7(this.Y, continuation);
        hs7Var.X = ((Boolean) obj).booleanValue();
        return hs7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean z = this.X;
        j06 j06Var = MainScreen.Z;
        n0a n0aVarN0 = this.Y.n0();
        int i = k6a.c;
        n0aVarN0.getClass();
        int i2 = 0;
        while (true) {
            if (!(i2 < n0aVarN0.getChildCount())) {
                break;
            }
            int i3 = i2 + 1;
            View childAt = n0aVarN0.getChildAt(i2);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            Object objE = hhd.E(childAt, wqb.tag_tab_item);
            m0a m0aVar = objE instanceof m0a ? (m0a) objE : null;
            if (m0aVar != null && m0aVar.c == i) {
                if ((childAt.getVisibility() == 0) == z) {
                    break;
                }
                childAt.setVisibility(z ? 0 : 8);
                float weightSum = n0aVarN0.getWeightSum();
                float f = 1;
                n0aVarN0.setWeightSum(z ? weightSum + f : weightSum - f);
            }
            i2 = i3;
        }
        return jue.a;
    }
}
