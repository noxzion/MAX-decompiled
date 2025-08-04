package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final /* synthetic */ class hc0 implements of3, au, lh7, kh7, y48, q96, v4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hc0(int i, int i2, Object obj) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // defpackage.q96
    public void a(r96 r96Var, p96 p96Var, long j) {
        pqe pqeVar = (pqe) this.c;
        int i = this.b;
        pqeVar.getClass();
        b24.a();
        jc4 jc4Var = pqeVar.E0;
        jc4Var.getClass();
        z23 z23Var = pqeVar.b;
        synchronized (jc4Var) {
            try {
                oyb.k(oze.l(jc4Var.g, i));
                ic4 ic4Var = (ic4) jc4Var.g.get(i);
                oyb.k(!ic4Var.b);
                z23 z23Var2 = z23.h;
                if (jc4Var.l == null) {
                    jc4Var.l = z23Var;
                }
                oyb.j("Mixing different ColorInfos is not supported.", jc4Var.l.equals(z23Var));
                jc4Var.d.getClass();
                Float fValueOf = Float.valueOf(1.0f);
                Float fValueOf2 = Float.valueOf(0.0f);
                ic4Var.a.add(new hc4(r96Var, p96Var, j, new jj7(Pair.create(fValueOf2, fValueOf2), Pair.create(fValueOf2, fValueOf2), Pair.create(fValueOf, fValueOf))));
                if (i == jc4Var.o) {
                    jc4Var.c();
                } else {
                    jc4Var.e(ic4Var);
                }
                jc4Var.f.v(new ec4(jc4Var, 2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 0:
                Drawable drawable = (Drawable) obj;
                int i = this.b;
                drawable.setBounds(0, 0, i, i);
                drawable.draw((Canvas) this.c);
                break;
            case 1:
                ut7 ut7Var = (ut7) obj;
                nt7 nt7Var = (nt7) this.c;
                nt7Var.c.put(Integer.valueOf(this.b), ut7Var);
                qe4 qe4Var = (qe4) nt7Var.d.b;
                if (ut7Var != null) {
                    qe4Var.G(ut7Var.a);
                    break;
                } else {
                    qe4Var.G(null);
                    break;
                }
            default:
                y52 y52Var = (y52) obj;
                ((t52) this.c).getClass();
                int i2 = this.b;
                y52Var.m = i2;
                if (i2 == 0) {
                    y52Var.N = false;
                    y52Var.O = false;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.au
    public ch7 apply(Object obj) {
        TotalCaptureResult totalCaptureResult = (TotalCaptureResult) obj;
        yr1 yr1Var = (yr1) this.c;
        yr1Var.getClass();
        if (w30.g(this.b, totalCaptureResult)) {
            yr1Var.g = yr1.k;
        }
        return yr1Var.i.a(totalCaptureResult);
    }

    @Override // defpackage.y48
    public void c(o48 o48Var) {
        if (o48Var.isConnected()) {
            e8c e8cVar = o48Var.p;
            List list = (List) this.c;
            o48Var.o = ws6.j(list);
            e8c e8cVarA = t33.a(list, o48Var.q, o48Var.t);
            o48Var.p = e8cVarA;
            boolean z = !Objects.equals(e8cVarA, e8cVar);
            r38 r38Var = o48Var.a;
            r38Var.getClass();
            oyb.k(Looper.myLooper() == r38Var.X.getLooper());
            p38 p38Var = r38Var.o;
            p38Var.getClass();
            bs6 bs6VarR = p38.r();
            if (z) {
                p38Var.g();
            }
            o48Var.c1(this.b, bs6VarR);
        }
    }

    @Override // defpackage.v4
    public boolean d(View view) {
        int i = SideSheetBehavior.x;
        ((SideSheetBehavior) this.c).x(this.b);
        return true;
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        switch (this.a) {
            case 4:
                ((hya) obj).f0(((uxa) this.c).a, this.b);
                break;
            case 5:
                ((gya) obj).B((j68) this.c, this.b);
                break;
            default:
                ((hya) obj).H(this.b, (l68) this.c);
                break;
        }
    }

    public /* synthetic */ hc0(int i, e8c e8cVar) {
        this.a = 7;
        this.b = i;
        this.c = e8cVar;
    }
}
