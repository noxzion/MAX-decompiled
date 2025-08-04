package defpackage;

import java.util.function.Predicate;

/* loaded from: classes.dex */
public final /* synthetic */ class eq5 implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ u16 b;

    public /* synthetic */ eq5(int i, u16 u16Var) {
        this.a = i;
        this.b = u16Var;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
        }
        return ((Boolean) this.b.invoke(obj)).booleanValue();
    }
}
