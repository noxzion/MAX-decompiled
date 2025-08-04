package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class rg4 implements fhc {
    public final /* synthetic */ int a;
    public final /* synthetic */ sg4 b;

    public /* synthetic */ rg4(sg4 sg4Var, int i) {
        this.a = i;
        this.b = sg4Var;
    }

    @Override // defpackage.fhc
    public void a(ahc ahcVar, khc khcVar) {
        int i = this.a;
        ive iveVar = (ive) khcVar;
        sg4 sg4Var = this.b;
        sg4Var.getClass();
        switch (i) {
            case 0:
                if (!iveVar.a.isEmpty()) {
                    sg4Var.a.log("DisplayLayouts", "Resend next time after response with errors");
                    sg4Var.e = true;
                    break;
                }
                break;
            default:
                sg4Var.a.log("DisplayLayouts", "Stop stream on participant removed response: " + iveVar);
                break;
        }
    }

    public void b(ahc ahcVar, Throwable th) {
        switch (this.a) {
            case 1:
                sg4 sg4Var = this.b;
                sg4Var.a.log("DisplayLayouts", "Resend next time after error");
                sg4Var.e = true;
                break;
            default:
                sg4 sg4Var2 = this.b;
                sg4Var2.getClass();
                sg4Var2.a.log("DisplayLayouts", "Stop stream on participant removed error: " + th.getMessage());
                break;
        }
    }
}
