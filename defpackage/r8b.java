package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class r8b implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ u16 b;

    public /* synthetic */ r8b(int i, u16 u16Var) {
        this.a = i;
        this.b = u16Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                this.b.invoke(s8b.c);
                break;
            case 1:
                this.b.invoke(toc.a);
                break;
            case 2:
                this.b.invoke(toc.b);
                break;
            case 3:
                this.b.invoke(toc.c);
                break;
            default:
                this.b.invoke(mpd.c);
                break;
        }
        return jue.a;
    }
}
