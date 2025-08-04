package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class s0b implements i26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ z0b b;

    public /* synthetic */ s0b(z0b z0bVar, int i) {
        this.a = i;
        this.b = z0bVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        float fFloatValue = ((Float) obj).floatValue();
        Float f = (Float) obj2;
        switch (i) {
            case 0:
                f.getClass();
                z0b.b(this.b, fFloatValue);
                break;
            case 1:
                z0b.c(this.b, fFloatValue, f.floatValue());
                break;
            default:
                f.getClass();
                z0b.a(this.b, fFloatValue);
                break;
        }
        return jue.a;
    }
}
