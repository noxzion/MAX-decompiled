package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class g52 implements qf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ g52(boolean z, int i) {
        this.a = i;
        this.b = z;
    }

    @Override // defpackage.qf3
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((y52) obj).l0 = this.b;
                break;
            default:
                ((i22) obj).b.i0 = this.b;
                break;
        }
    }
}
