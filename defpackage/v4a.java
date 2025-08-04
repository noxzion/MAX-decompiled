package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class v4a implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ x4a b;

    public /* synthetic */ v4a(x4a x4aVar, int i) {
        this.a = i;
        this.b = x4aVar;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return this.b.b;
            case 1:
                x4a x4aVar = this.b;
                return new t4a(new duf(x4aVar.c, new v4a(x4aVar, 0)));
            default:
                return this.b.b();
        }
    }
}
