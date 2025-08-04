package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class ik3 extends kh0 {
    public final List X;
    public final ln3 b;
    public final int c;
    public final int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik3(int i, long j, List list) {
        super(j);
        ln3 ln3Var = ln3.BLOCKED;
        this.b = ln3Var;
        this.c = i;
        this.o = 40;
        this.X = list;
    }

    @Override // defpackage.kh0
    public final String toString() {
        return "ContactListEvent{status=" + this.b + ", from=" + this.c + ", count=" + this.o + ", contactIds=" + this.X + '}';
    }
}
