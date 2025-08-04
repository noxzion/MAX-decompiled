package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l05 implements dcd {
    public final /* synthetic */ int a;
    public final lc9 b;

    public l05(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = icd.b(1, 0, 0, 6);
                break;
            default:
                this.b = icd.b(0, Integer.MAX_VALUE, 0, 4);
                break;
        }
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        switch (this.a) {
        }
        return this.b.c(rj5Var, continuation);
    }

    public Object e(long j, Continuation continuation) {
        Object objA = this.b.a(new xue(j), continuation);
        return objA == pu3.a ? objA : jue.a;
    }
}
