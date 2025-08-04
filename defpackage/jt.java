package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class jt extends kh0 {
    public final int b;
    public final List c;

    public jt(int i, long j, List list) {
        super(j);
        this.b = i;
        this.c = list;
    }

    @Override // defpackage.kh0
    public final String toString() {
        return "AssetsGetByIdsEvent{type=" + hr1.u(this.b) + ", ids=" + this.c + '}';
    }
}
