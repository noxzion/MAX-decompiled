package defpackage;

/* loaded from: classes.dex */
public final class bme extends ccf {
    public final /* synthetic */ int a;
    public boolean b;
    public int c;
    public final /* synthetic */ Object d;

    public bme(cme cmeVar, int i) {
        this.a = 0;
        this.d = cmeVar;
        this.c = i;
        this.b = false;
    }

    @Override // defpackage.ccf, defpackage.bcf
    public void a() {
        switch (this.a) {
            case 0:
                this.b = true;
                break;
        }
    }

    @Override // defpackage.ccf, defpackage.bcf
    public final void b() {
        switch (this.a) {
            case 0:
                ((cme) this.d).a.setVisibility(0);
                break;
            default:
                if (!this.b) {
                    this.b = true;
                    bcf bcfVar = ((acf) this.d).d;
                    if (bcfVar != null) {
                        bcfVar.b();
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.bcf
    public final void c() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    ((cme) this.d).a.setVisibility(this.c);
                    break;
                }
                break;
            default:
                int i = this.c + 1;
                this.c = i;
                acf acfVar = (acf) this.d;
                if (i == acfVar.a.size()) {
                    bcf bcfVar = acfVar.d;
                    if (bcfVar != null) {
                        bcfVar.c();
                    }
                    this.c = 0;
                    this.b = false;
                    acfVar.e = false;
                    break;
                }
                break;
        }
    }

    public bme(acf acfVar) {
        this.a = 1;
        this.d = acfVar;
        this.b = false;
        this.c = 0;
    }
}
