package defpackage;

/* loaded from: classes2.dex */
public final class e9f extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ f9f o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9f(f9f f9fVar, int i) {
        super(9, (Object) null);
        this.c = i;
        switch (i) {
            case 1:
                c9f c9fVar = c9f.a;
                this.o = f9fVar;
                super(9, c9fVar);
                break;
            default:
                this.o = f9fVar;
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (!hhd.f(obj, obj2)) {
                    this.o.requestLayout();
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    this.o.requestLayout();
                    break;
                }
                break;
        }
    }
}
