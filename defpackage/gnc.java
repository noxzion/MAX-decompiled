package defpackage;

/* loaded from: classes2.dex */
public final class gnc extends b97 implements s16 {
    public final /* synthetic */ hnc a;
    public final /* synthetic */ Class b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gnc(hnc hncVar, Class cls, boolean z) {
        super(0);
        this.a = hncVar;
        this.b = cls;
        this.c = z;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        return this.a.d(this.b, this.c);
    }
}
