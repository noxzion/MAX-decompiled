package defpackage;

/* loaded from: classes2.dex */
public final class t0d extends e1d {
    public final /* synthetic */ int l;
    public final long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t0d(long j, long j2, int i) {
        super(j);
        this.l = i;
        this.m = j2;
    }

    @Override // defpackage.e1d
    public final f1d a() {
        switch (this.l) {
            case 0:
                return new u0d(this.a, this.m);
            default:
                return new u0d(this);
        }
    }
}
