package defpackage;

/* loaded from: classes2.dex */
public final class g0d extends e1d {
    public final /* synthetic */ int l;
    public final Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0d(long j, Object obj, int i) {
        super(j);
        this.l = i;
        this.m = obj;
    }

    @Override // defpackage.e1d
    public final f1d a() {
        switch (this.l) {
            case 0:
                return new h0d(this);
            case 1:
                return new h0d(this, (byte) 0);
            default:
                return new g1d(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0d(xm8 xm8Var) {
        super(0L);
        this.l = 0;
        this.m = xm8Var;
    }
}
