package defpackage;

/* loaded from: classes2.dex */
public final class uyb extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ vyb o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uyb(ryb rybVar, vyb vybVar) {
        super(9, rybVar);
        this.c = 1;
        this.o = vybVar;
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (!hhd.f(obj, obj2)) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                    vyb vybVar = this.o;
                    if (!zBooleanValue && zBooleanValue2) {
                        vybVar.a(true);
                        break;
                    } else {
                        vybVar.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                if (!hhd.f(obj, obj2)) {
                    this.o.A0.setText(((ryb) obj2).a);
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    int iIntValue = ((Number) obj2).intValue();
                    ((Number) obj).intValue();
                    this.o.B0.g(iIntValue, true);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public uyb(vyb vybVar, int i) {
        this.c = i;
        switch (i) {
            case 2:
                this.o = vybVar;
                super(9, (Object) 0);
                break;
            default:
                Boolean bool = Boolean.FALSE;
                this.o = vybVar;
                super(9, bool);
                break;
        }
    }
}
