package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class s95 implements q3e {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s95(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }

    @Override // defpackage.q3e
    public final Object get() {
        switch (this.a) {
            case 0:
                w95 w95Var = (w95) this.c;
                w95Var.getClass();
                return w95Var.a(new r95(w95Var, this.b, 0));
            default:
                aa5 aa5Var = (aa5) this.c;
                aa5Var.getClass();
                sid sidVar = new sid();
                aa5Var.f.put(Long.valueOf(((gy9) aa5Var.a).e(4, this.b)), sidVar);
                return sidVar;
        }
    }
}
