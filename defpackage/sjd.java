package defpackage;

/* loaded from: classes2.dex */
public final class sjd extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ tjd o;

    /* JADX WARN: Illegal instructions before constructor call */
    public sjd(tjd tjdVar, int i) {
        this.c = i;
        switch (i) {
            case 1:
                Float fValueOf = Float.valueOf(1.0f);
                this.o = tjdVar;
                super(9, fValueOf);
                break;
            case 2:
                Float fValueOf2 = Float.valueOf(1.0f);
                this.o = tjdVar;
                super(9, fValueOf2);
                break;
            default:
                Float fValueOf3 = Float.valueOf(0.0f);
                this.o = tjdVar;
                super(9, fValueOf3);
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (!hhd.f(obj, obj2)) {
                    tjd tjdVar = this.o;
                    tjdVar.c(tjdVar.d);
                    tjdVar.e = tjdVar.a();
                    break;
                }
                break;
            case 1:
                if (!hhd.f(obj, obj2)) {
                    tjd tjdVar2 = this.o;
                    tjdVar2.c(tjdVar2.d);
                    tjdVar2.e = tjdVar2.a();
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    tjd tjdVar3 = this.o;
                    tjdVar3.e = tjdVar3.a();
                    break;
                }
                break;
        }
    }
}
