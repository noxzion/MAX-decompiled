package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class c44 implements kh7 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ q8f b;

    public /* synthetic */ c44(fd fdVar, q8f q8fVar) {
        this.b = q8fVar;
    }

    @Override // defpackage.kh7
    public final void invoke(Object obj) {
        q8f q8fVar = this.b;
        switch (this.a) {
            case 0:
                n35 n35Var = (n35) obj;
                n35Var.getClass();
                udd.p("n35", "videoDebugListener.onVideoSizeChanged: %s", q8fVar);
                int i = q8fVar.c;
                int i2 = q8fVar.b;
                int i3 = q8fVar.a;
                if (i == 90 || i == 270) {
                    n35Var.y0 = i2;
                    n35Var.z0 = i3;
                } else {
                    n35Var.y0 = i3;
                    n35Var.z0 = i2;
                }
                n35Var.A0 = i;
                if (n35Var.Z != null) {
                    if (n35Var.w0 - (1.0f / (i3 / i2)) == 0.0f || Math.abs(r7) <= 1.0E-4d) {
                        n35Var.y0 = i2;
                        n35Var.z0 = i3;
                    }
                }
                al7 al7Var = n35Var.Y;
                if (al7Var != null) {
                    int i4 = n35Var.y0;
                    int i5 = n35Var.z0;
                    int i6 = n35Var.A0;
                    p98 p98Var = al7Var.e;
                    if (p98Var != null) {
                        p98Var.P(i4, i5, i6);
                        break;
                    }
                }
                break;
            default:
                ((gya) obj).z(q8fVar);
                break;
        }
    }

    public /* synthetic */ c44(q8f q8fVar) {
        this.b = q8fVar;
    }
}
