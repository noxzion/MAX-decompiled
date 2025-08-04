package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class nza implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ oza b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int o;

    public /* synthetic */ nza(oza ozaVar, int i, int i2, int i3) {
        this.a = i3;
        this.b = ozaVar;
        this.c = i;
        this.o = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qza qzaVar = this.b.g;
                if (qzaVar.t1(25) || qzaVar.t1(33)) {
                    boolean zT1 = qzaVar.t1(33);
                    int i = this.c;
                    if (!zT1) {
                        qzaVar.I0(i);
                        break;
                    } else {
                        qzaVar.L(i, this.o);
                        break;
                    }
                }
                break;
            default:
                qza qzaVar2 = this.b.g;
                if (qzaVar2.t1(26) || qzaVar2.t1(34)) {
                    int i2 = this.c;
                    int i3 = this.o;
                    if (i2 == -100) {
                        if (!qzaVar2.t1(34)) {
                            qzaVar2.q0(true);
                            break;
                        } else {
                            qzaVar2.H(i3, true);
                            break;
                        }
                    } else if (i2 == -1) {
                        if (!qzaVar2.t1(34)) {
                            qzaVar2.J();
                            break;
                        } else {
                            qzaVar2.g0(i3);
                            break;
                        }
                    } else if (i2 == 1) {
                        if (!qzaVar2.t1(34)) {
                            qzaVar2.D0();
                            break;
                        } else {
                            qzaVar2.N(i3);
                            break;
                        }
                    } else if (i2 == 100) {
                        if (!qzaVar2.t1(34)) {
                            qzaVar2.q0(false);
                            break;
                        } else {
                            qzaVar2.H(i3, false);
                            break;
                        }
                    } else if (i2 == 101) {
                        if (!qzaVar2.t1(34)) {
                            qzaVar2.q0(!qzaVar2.T0());
                            break;
                        } else {
                            qzaVar2.H(i3, !qzaVar2.T0());
                            break;
                        }
                    } else {
                        us8.l(i2, "onAdjustVolume: Ignoring unknown direction: ");
                        break;
                    }
                }
                break;
        }
    }
}
