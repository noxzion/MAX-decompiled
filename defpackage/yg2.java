package defpackage;

import java.util.function.UnaryOperator;

/* loaded from: classes.dex */
public final class yg2 implements UnaryOperator {
    public final /* synthetic */ tw8 a;

    public yg2(tw8 tw8Var) {
        this.a = tw8Var;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        tw8 tw8Var = this.a;
        return new zf2(tw8Var.c, tw8Var.b);
    }
}
