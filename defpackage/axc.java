package defpackage;

import java.util.Set;
import java.util.function.UnaryOperator;

/* loaded from: classes.dex */
public final /* synthetic */ class axc implements UnaryOperator {
    public final /* synthetic */ long a;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Set setV0 = o23.v0((Set) obj);
        setV0.removeIf(new eq5(3, new je2(this.a, 6)));
        return setV0;
    }
}
