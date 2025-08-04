package defpackage;

/* loaded from: classes.dex */
public final class iv7 extends ax5 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public iv7(vje vjeVar, Object obj, Object obj2) {
        super(vjeVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // defpackage.ax5, defpackage.vje
    public final int b(Object obj) {
        Object obj2;
        if (h.equals(obj) && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // defpackage.ax5, defpackage.vje
    public final qje g(int i, qje qjeVar, boolean z) {
        this.e.g(i, qjeVar, z);
        if (oze.a(qjeVar.b, this.g) && z) {
            qjeVar.b = h;
        }
        return qjeVar;
    }

    @Override // defpackage.ax5, defpackage.vje
    public final Object m(int i) {
        Object objM = this.e.m(i);
        return oze.a(objM, this.g) ? h : objM;
    }

    @Override // defpackage.ax5, defpackage.vje
    public final tje n(int i, tje tjeVar, long j) {
        this.e.n(i, tjeVar, j);
        if (oze.a(tjeVar.a, this.f)) {
            tjeVar.a = tje.q;
        }
        return tjeVar;
    }
}
