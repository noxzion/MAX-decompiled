package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hu6 extends l5e implements i26 {
    public final /* synthetic */ ArrayList X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu6(ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.X = arrayList;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hu6 hu6Var = (hu6) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hu6Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new hu6(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ArrayList arrayList = this.X;
        if (arrayList.size() > 1) {
            t23.J(arrayList, new gu6(0));
        }
        return jue.a;
    }
}
