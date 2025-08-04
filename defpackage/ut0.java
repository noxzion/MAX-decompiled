package defpackage;

/* loaded from: classes.dex */
public final class ut0 extends kw1 {
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ut0(int i, lhd lhdVar, Float f, int i2) {
        super(i, lhdVar, f);
        this.o = i2;
    }

    @Override // defpackage.kw1
    public final String toString() {
        switch (this.o) {
            case 0:
                return "[ButtCap]";
            case 1:
                return "[RoundCap]";
            default:
                return "[SquareCap]";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut0() {
        super(0, null, null);
        this.o = 0;
    }
}
