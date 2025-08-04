package defpackage;

/* loaded from: classes2.dex */
public final class nbe implements mbe {
    public final t97 a;
    public final r7e b;
    public final r7e c;
    public final r7e d;
    public final r7e e;
    public final t97 f;
    public final r7e g;

    public nbe(r7e r7eVar, r7e r7eVar2) {
        this.a = r7eVar;
        this.f = r7eVar2;
        this.c = new r7e(new r9c(3, r7eVar));
        this.d = new r7e(new r9c(4, r7eVar));
        this.b = new r7e(new r9c(5, r7eVar));
        this.e = new r7e(new r9c(6, r7eVar));
        this.g = new r7e(new r9c(7, r7eVar));
    }

    public final qmc a() {
        return (qmc) this.b.getValue();
    }

    public final qmc b() {
        return (qmc) this.f.getValue();
    }
}
