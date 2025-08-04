package defpackage;

import java.util.LinkedHashSet;
import java.util.function.UnaryOperator;

/* loaded from: classes.dex */
public final /* synthetic */ class pb2 implements UnaryOperator {
    public final /* synthetic */ int a;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                ob2 ob2Var = (ob2) obj;
                if (ob2Var == null) {
                    return null;
                }
                return new ob2(ob2Var.a, ob2Var.b, ob2Var.c, ob2Var.d, true);
            case 2:
                return new LinkedHashSet();
            case 3:
                return new LinkedHashSet();
            case 4:
                return tq7.a();
            case 5:
                return new LinkedHashSet();
            case 6:
                return tq7.a();
            case 7:
                return String.valueOf(System.currentTimeMillis());
            case 8:
                return qw4.a;
            case 9:
                return new xvd((String) null, 3);
            default:
                u1d u1dVar = (u1d) obj;
                if (u1dVar == null) {
                    return null;
                }
                u1dVar.d(true);
                return null;
        }
    }
}
