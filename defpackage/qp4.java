package defpackage;

import android.content.Context;
import java.util.Map;
import org.webrtc.EglBase;

/* loaded from: classes.dex */
public final /* synthetic */ class qp4 implements Runnable {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ qp4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
        this.X = obj4;
        this.Y = obj5;
        this.Z = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((ez2) this.b).a((hu1) this.c, (hu1) this.o, (o4e) this.X, (o4e) this.Y, (Map.Entry) this.Z);
                break;
            default:
                noc nocVar = (noc) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                Context context2 = (Context) this.o;
                ygd ygdVar = (ygd) this.X;
                xwb xwbVar = (xwb) this.Y;
                ufc ufcVar = (ufc) this.Z;
                nocVar.getClass();
                nocVar.o = new py5(context, context2, ygdVar, xwbVar);
                nocVar.X = new ty5(xwbVar, ufcVar);
                nocVar.Y = new hz5();
                py5 py5Var = nocVar.o;
                final ty5 ty5Var = nocVar.X;
                py5Var.Z = ty5Var;
                final hz5 hz5Var = nocVar.Y;
                ty5Var.getClass();
                final int i = 0;
                ty5Var.c.c(new Runnable() { // from class: ry5
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                ty5Var.Z = hz5Var;
                                break;
                            default:
                                ty5Var.w0 = hz5Var;
                                break;
                        }
                    }
                });
                final ty5 ty5Var2 = nocVar.X;
                final hz5 hz5Var2 = nocVar.Y;
                ty5Var2.getClass();
                final int i2 = 1;
                ty5Var2.c.c(new Runnable() { // from class: ry5
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                ty5Var2.Z = hz5Var2;
                                break;
                            default:
                                ty5Var2.w0 = hz5Var2;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
