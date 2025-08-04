package defpackage;

import java.util.function.BinaryOperator;

/* loaded from: classes2.dex */
public final /* synthetic */ class lu3 implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        g37 g37Var = (g37) obj;
        g37 g37Var2 = (g37) obj2;
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        return g37Var2;
    }
}
