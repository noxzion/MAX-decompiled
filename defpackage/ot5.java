package defpackage;

/* loaded from: classes.dex */
public final class ot5 implements zp {
    public final /* synthetic */ k7c a;
    public final /* synthetic */ d5b b;

    public ot5(k7c k7cVar, d5b d5bVar) {
        this.a = k7cVar;
        this.b = d5bVar;
    }

    @Override // defpackage.zp
    public final void a() {
        at7.Y(this.b, Boolean.FALSE);
    }

    @Override // defpackage.zp
    public final void c() {
        this.a.a = System.currentTimeMillis();
        at7.Y(this.b, Boolean.TRUE);
    }
}
