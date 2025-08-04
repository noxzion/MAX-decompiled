package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class l2c implements j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ n2c b;

    public /* synthetic */ l2c(n2c n2cVar, int i) {
        this.a = i;
        this.b = n2cVar;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public final Object mo45apply(Object obj) {
        switch (this.a) {
            case 0:
                f2c f2cVar = (f2c) obj;
                n2c n2cVar = this.b;
                return new w63(new o73(new jx7(n2cVar.b(), 2, new w48(n2cVar, 23, f2cVar)), 2, j2c.a(f2cVar, 0L)), 2, new l2c(n2cVar, 1));
            default:
                c2c c2cVar = (c2c) obj;
                n2c n2cVar2 = this.b;
                c2cVar.c = ((lqc) n2cVar2.b).m();
                return new w63(n2cVar2.b(), 2, new ss8(26, c2cVar));
        }
    }
}
