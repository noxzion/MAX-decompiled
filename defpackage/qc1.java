package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class qc1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ u16 b;
    public final /* synthetic */ rc1 c;

    public /* synthetic */ qc1(u16 u16Var, rc1 rc1Var, int i) {
        this.a = i;
        this.b = u16Var;
        this.c = rc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.invoke(this.c);
                break;
            default:
                this.b.invoke(this.c);
                break;
        }
    }
}
