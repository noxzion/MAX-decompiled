package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class b25 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ b25(Runnable runnable, int i) {
        this.a = i;
        this.b = runnable;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                this.b.run();
                break;
            case 1:
                this.b.run();
                break;
            case 2:
                this.b.run();
                break;
            default:
                this.b.run();
                break;
        }
        return jue.a;
    }
}
