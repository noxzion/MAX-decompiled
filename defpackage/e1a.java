package defpackage;

/* loaded from: classes2.dex */
public final class e1a extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ f1a o;

    /* JADX WARN: Illegal instructions before constructor call */
    public e1a(f1a f1aVar, int i) {
        this.c = i;
        switch (i) {
            case 1:
                x0a x0aVar = x0a.a;
                this.o = f1aVar;
                super(9, x0aVar);
                break;
            case 2:
                this.o = f1aVar;
                super(9, (Object) null);
                break;
            default:
                y0a y0aVar = y0a.b;
                this.o = f1aVar;
                super(9, y0aVar);
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (!hhd.f(obj, obj2)) {
                    this.o.invalidate();
                    break;
                }
                break;
            case 1:
                if (!hhd.f(obj, obj2)) {
                    this.o.invalidate();
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    this.o.invalidate();
                    break;
                }
                break;
        }
    }
}
