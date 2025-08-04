package defpackage;

import android.content.Context;
import org.webrtc.EglBase;

/* loaded from: classes2.dex */
public final class noc implements ml7 {
    public ty5 X;
    public volatile hz5 Y;
    public final xwb a;
    public final jr3 b;
    public volatile boolean c;
    public py5 o;
    public volatile boolean Z = false;
    public final moc w0 = new moc(this, 2);

    public noc(EglBase.Context context, Context context2, xwb xwbVar, ygd ygdVar, ufc ufcVar) {
        jr3 jr3Var = new jr3("SSSendControl");
        this.b = jr3Var;
        this.a = xwbVar;
        jr3Var.c(new qp4(this, context, context2, ygdVar, xwbVar, ufcVar, 1));
    }

    @Override // defpackage.ml7
    public final void a(int i, int i2) {
        this.b.c(new as0(this, i, i2, 3));
    }
}
