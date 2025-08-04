package defpackage;

/* loaded from: classes2.dex */
public final class u7a extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ v7a o;

    /* JADX WARN: Illegal instructions before constructor call */
    public u7a(v7a v7aVar, int i) {
        this.c = i;
        switch (i) {
            case 1:
                s7a s7aVar = s7a.a;
                this.o = v7aVar;
                super(9, s7aVar);
                break;
            default:
                t7a t7aVar = t7a.a;
                this.o = v7aVar;
                super(9, t7aVar);
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (!hhd.f(obj, obj2)) {
                    this.o.c();
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    this.o.b();
                    break;
                }
                break;
        }
    }
}
