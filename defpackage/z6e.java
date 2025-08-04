package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class z6e implements i26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b7e b;

    public /* synthetic */ z6e(b7e b7eVar, int i) {
        this.a = i;
        this.b = b7eVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        float fFloatValue = ((Float) obj).floatValue();
        Float f = (Float) obj2;
        switch (i) {
            case 0:
                f.getClass();
                b7e.a(this.b, fFloatValue);
                break;
            default:
                b7e.b(this.b, fFloatValue, f.floatValue());
                break;
        }
        return jue.a;
    }
}
