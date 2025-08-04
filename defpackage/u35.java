package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class u35 implements kh7, lh7, nf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;

    public /* synthetic */ u35(int i, float f) {
        this.a = i;
        this.b = f;
    }

    @Override // defpackage.nf3, defpackage.of3
    public void accept(Object obj) {
        qza qzaVar = (qza) obj;
        switch (this.a) {
            case 3:
                qzaVar.setPlaybackSpeed(this.b);
                break;
            default:
                qzaVar.g(this.b);
                break;
        }
    }

    @Override // defpackage.kh7
    public void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((gya) obj).f(this.b);
                break;
            case 1:
                ((hya) obj).f(this.b);
                break;
            default:
                ((hya) obj).f(this.b);
                break;
        }
    }
}
