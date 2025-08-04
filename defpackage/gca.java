package defpackage;

/* loaded from: classes2.dex */
public final class gca extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ hca o;

    /* JADX WARN: Illegal instructions before constructor call */
    public gca(hca hcaVar, int i) {
        this.c = i;
        switch (i) {
            case 1:
                cca ccaVar = cca.a;
                this.o = hcaVar;
                super(9, ccaVar);
                break;
            default:
                wba wbaVar = wba.a;
                this.o = hcaVar;
                super(9, wbaVar);
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                zba zbaVar = (zba) obj2;
                if (!hhd.f((zba) obj, zbaVar)) {
                    hca hcaVar = this.o;
                    hcaVar.setLeft(zbaVar);
                    hcaVar.y();
                    break;
                }
                break;
            default:
                eca ecaVar = (eca) obj2;
                if (!hhd.f((eca) obj, ecaVar)) {
                    hca hcaVar2 = this.o;
                    hcaVar2.setRight(ecaVar);
                    hcaVar2.y();
                    break;
                }
                break;
        }
    }
}
