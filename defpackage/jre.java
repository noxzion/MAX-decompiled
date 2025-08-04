package defpackage;

/* loaded from: classes.dex */
public final class jre extends fre {
    public final /* synthetic */ int a = 1;
    public kre b;

    public /* synthetic */ jre() {
    }

    @Override // defpackage.fre, defpackage.zqe
    public void a(cre creVar) {
        switch (this.a) {
            case 1:
                kre kreVar = this.b;
                if (!kreVar.Y0) {
                    kreVar.P();
                    kreVar.Y0 = true;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.fre, defpackage.zqe
    public void c(cre creVar) {
        switch (this.a) {
            case 1:
                kre kreVar = this.b;
                int i = kreVar.X0 - 1;
                kreVar.X0 = i;
                if (i == 0) {
                    kreVar.Y0 = false;
                    kreVar.o();
                }
                creVar.E(this);
                break;
        }
    }

    @Override // defpackage.fre, defpackage.zqe
    public void g(cre creVar) {
        switch (this.a) {
            case 0:
                kre kreVar = this.b;
                kreVar.V0.remove(creVar);
                if (!kreVar.x()) {
                    kreVar.B(kreVar, bre.h0, false);
                    kreVar.I0 = true;
                    kreVar.B(kreVar, bre.g0, false);
                    break;
                }
                break;
        }
    }

    public jre(kre kreVar) {
        this.b = kreVar;
    }
}
