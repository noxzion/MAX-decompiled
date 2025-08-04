package defpackage;

import android.content.Context;
import java.io.File;

/* loaded from: classes2.dex */
public final /* synthetic */ class cp implements s16 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ cp(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = 4;
        this.b = t97Var;
        this.c = t97Var2;
        this.o = t97Var3;
        this.X = t97Var4;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                fp fpVar = (fp) this.o;
                return new rm4((Context) this.c, (j2b) fpVar.l.getValue(), fpVar.a(), (o54) this.X, (t52) ((t97) this.b).getValue());
            case 1:
                Context context = (Context) i6b.a.getAccessor().c(Context.class);
                j2b j2bVar = (j2b) ((g2b) this.c);
                return new r78(context, j2bVar.a, (hb2) this.o, (t97) this.b, (t97) this.X, j2bVar.e);
            case 2:
                return new ue5((File) this.c, (ve5) this.o, (we5) this.X, (e3) this.b);
            case 3:
                ym8 ym8Var = (ym8) this.o;
                long j = ym8Var.a;
                to8 to8Var = (to8) this.c;
                to8Var.A(j, ym8Var.c);
                bp8 bp8Var = bp8.Y;
                vo8 vo8Var = (vo8) this.X;
                to8Var.x(vo8Var, bp8Var);
                pl plVar = ((p89) this.b).c;
                if (plVar == null) {
                    plVar = null;
                }
                to8Var.w(vo8Var, fu7.g(ym8Var.w0, (zpc) plVar.E.getValue()));
                return jue.a;
            default:
                return new s49((t97) this.b, (t97) this.c, (t97) this.o, (t97) this.X);
        }
    }

    public /* synthetic */ cp(g2b g2bVar, hb2 hb2Var, t97 t97Var, t97 t97Var2) {
        this.a = 1;
        this.c = g2bVar;
        this.o = hb2Var;
        this.b = t97Var;
        this.X = t97Var2;
    }

    public /* synthetic */ cp(Context context, fp fpVar, o54 o54Var, mtf mtfVar, t97 t97Var) {
        this.a = 0;
        this.c = context;
        this.o = fpVar;
        this.X = o54Var;
        this.b = t97Var;
    }

    public /* synthetic */ cp(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.c = obj;
        this.o = obj2;
        this.X = obj3;
        this.b = obj4;
    }
}
