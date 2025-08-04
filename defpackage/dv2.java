package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class dv2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pae b;

    public /* synthetic */ dv2(pae paeVar, int i) {
        this.a = i;
        this.b = paeVar;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return n1g.a(((n3a) this.b).b());
            default:
                return new ja6(n1g.a(((n3a) this.b).a()));
        }
    }
}
