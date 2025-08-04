package defpackage;

/* loaded from: classes.dex */
public final class o05 extends q05 {
    public final yv1 c;
    public final /* synthetic */ s05 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o05(s05 s05Var, long j, yv1 yv1Var) {
        super(j);
        this.o = s05Var;
        this.c = yv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.c(this.o);
    }

    @Override // defpackage.q05
    public final String toString() {
        return super.toString() + this.c;
    }
}
