package defpackage;

/* loaded from: classes2.dex */
public final class gc3 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ hc3 b;
    public final /* synthetic */ ec3 c;

    public /* synthetic */ gc3(hc3 hc3Var, ec3 ec3Var, int i) {
        this.a = i;
        this.b = hc3Var;
        this.c = ec3Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                u16 onAnimationEnded = this.b.getOnAnimationEnded();
                if (onAnimationEnded != null) {
                    onAnimationEnded.invoke(this.c);
                }
                break;
            case 1:
                u16 onAnimationEnded2 = this.b.getOnAnimationEnded();
                if (onAnimationEnded2 != null) {
                    onAnimationEnded2.invoke(this.c);
                }
                break;
            default:
                hc3 hc3Var = this.b;
                hc3Var.L0();
                u16 onAnimationEnded3 = hc3Var.getOnAnimationEnded();
                if (onAnimationEnded3 != null) {
                    onAnimationEnded3.invoke(this.c);
                }
                break;
        }
        return jue.a;
    }
}
