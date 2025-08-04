package defpackage;

/* loaded from: classes.dex */
public final class x6f implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ k3b b;

    public /* synthetic */ x6f(k3b k3bVar, int i) {
        this.a = i;
        this.b = k3bVar;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                this.b.setVisibility(8);
                break;
            default:
                this.b.setVisibility(0);
                break;
        }
        return jue.a;
    }
}
