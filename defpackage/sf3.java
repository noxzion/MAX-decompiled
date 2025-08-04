package defpackage;

import java.util.function.IntPredicate;

/* loaded from: classes2.dex */
public final /* synthetic */ class sf3 implements IntPredicate {
    public final /* synthetic */ int a;

    public /* synthetic */ sf3(int i) {
        this.a = i;
    }

    @Override // java.util.function.IntPredicate
    public final boolean test(int i) {
        switch (this.a) {
            case 0:
                if (i == 1) {
                }
                break;
            default:
                if (a24.R(i) || i == 8205 || i == 8419) {
                }
                break;
        }
        return true;
    }
}
