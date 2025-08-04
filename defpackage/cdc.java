package defpackage;

/* loaded from: classes.dex */
public final class cdc extends q1 {
    public final /* synthetic */ ddc X;
    public int c;
    public int o;

    public cdc(ddc ddcVar) {
        this.X = ddcVar;
        this.c = ddcVar.getSize();
        this.o = ddcVar.c;
    }

    @Override // defpackage.q1
    public final void a() {
        int i = this.c;
        if (i == 0) {
            this.a = 2;
            return;
        }
        ddc ddcVar = this.X;
        Object[] objArr = ddcVar.a;
        int i2 = this.o;
        this.b = objArr[i2];
        this.a = 1;
        this.o = (i2 + 1) % ddcVar.b;
        this.c = i - 1;
    }
}
