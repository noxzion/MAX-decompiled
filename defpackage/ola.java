package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class ola implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ zla b;

    public /* synthetic */ ola(zla zlaVar, int i) {
        this.a = i;
        this.b = zlaVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        switch (this.a) {
            case 0:
                zla zlaVar = this.b;
                zlaVar.n1 = false;
                yla ylaVar = zlaVar.d1;
                if (ylaVar != null) {
                    ylaVar.d(zlaVar);
                    break;
                }
                break;
            case 1:
                yla ylaVar2 = this.b.d1;
                if (ylaVar2 != null) {
                    ylaVar2.e();
                    break;
                }
                break;
            case 2:
                zla zlaVar2 = this.b;
                zlaVar2.getClass();
                zlaVar2.O0.log("PCRTCClient", "createPeerConnectionFactoryInternal, " + zlaVar2);
                zlaVar2.a1 = false;
                break;
            case 3:
                yla ylaVar3 = this.b.d1;
                if (ylaVar3 != null) {
                    ylaVar3.g();
                    break;
                }
                break;
            case 4:
                zla zlaVar3 = this.b;
                yla ylaVar4 = zlaVar3.d1;
                if (ylaVar4 != null) {
                    ylaVar4.c(zlaVar3);
                    break;
                }
                break;
            case 5:
                zla zlaVar4 = this.b;
                yla ylaVar5 = zlaVar4.d1;
                if (ylaVar5 != null) {
                    ylaVar5.r(zlaVar4);
                    break;
                }
                break;
            case 6:
                this.b.a1 = true;
                break;
            case 7:
                zla zlaVar5 = this.b;
                zlaVar5.q();
                kj kjVar = zlaVar5.x0;
                if (kjVar != null) {
                    kjVar.b();
                    kjVar.a.getClass();
                }
                ni niVar = zlaVar5.z0;
                if (niVar != null) {
                    az3 az3Var = niVar.c;
                    if (az3Var != null) {
                        az3Var.c(niVar);
                    }
                    niVar.c = null;
                }
                zlaVar5.O0.log("PCRTCClient", zlaVar5 + ": " + d59.c(zlaVar5) + " was released");
                break;
            default:
                this.b.q();
                break;
        }
    }

    public /* synthetic */ ola(zla zlaVar, String str, int i) {
        this.a = i;
        this.b = zlaVar;
    }
}
