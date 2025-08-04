package defpackage;

import java.util.Comparator;

/* loaded from: classes2.dex */
public final class yu7 implements Comparator {
    public final /* synthetic */ int a;
    public final long b;

    public /* synthetic */ yu7(long j, int i) {
        this.a = i;
        this.b = j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((av7) obj).c == this.b ? -1 : 0;
            default:
                long j = this.b;
                return gp0.f(new zp4(((pef) obj2).b(j)), new zp4(((pef) obj).b(j)));
        }
    }
}
