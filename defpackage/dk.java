package defpackage;

import android.view.View;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes2.dex */
public final class dk implements c28, d28 {
    public Object X;
    public Object Y;
    public Object Z;
    public final /* synthetic */ int a;
    public boolean b;
    public boolean c;
    public Object o;

    public /* synthetic */ dk() {
        this.a = 3;
    }

    @Override // defpackage.d28
    public boolean I() {
        if (this.b) {
            ((zb8) this.o).getClass();
            return false;
        }
        d28 d28Var = (d28) this.Z;
        d28Var.getClass();
        return d28Var.I();
    }

    public wna a() {
        wna wnaVar = new wna();
        wnaVar.a = (CharSequence) this.o;
        wnaVar.b = (IconCompat) this.X;
        wnaVar.c = (String) this.Y;
        wnaVar.d = (String) this.Z;
        wnaVar.e = this.b;
        wnaVar.f = this.c;
        return wnaVar;
    }

    @Override // defpackage.c28
    public vxa d() {
        c28 c28Var = (c28) this.Z;
        return c28Var != null ? c28Var.d() : (vxa) ((zb8) this.o).Y;
    }

    @Override // defpackage.c28, defpackage.d28
    public long e() {
        switch (this.a) {
            case 1:
                if (this.b) {
                    return ((zb8) this.o).e();
                }
                c28 c28Var = (c28) this.Z;
                c28Var.getClass();
                return c28Var.e();
            default:
                if (this.b) {
                    return ((zb8) this.o).e();
                }
                d28 d28Var = (d28) this.Z;
                d28Var.getClass();
                return d28Var.e();
        }
    }

    @Override // defpackage.d28
    public void f(wxa wxaVar) {
        d28 d28Var = (d28) this.Z;
        if (d28Var != null) {
            d28Var.f(wxaVar);
            wxaVar = ((d28) this.Z).mo1d();
        }
        ((zb8) this.o).f(wxaVar);
    }

    @Override // defpackage.c28
    public void g(vxa vxaVar) {
        c28 c28Var = (c28) this.Z;
        if (c28Var != null) {
            c28Var.g(vxaVar);
            vxaVar = ((c28) this.Z).d();
        }
        ((zb8) this.o).g(vxaVar);
    }

    public dk(View view, bk bkVar, l lVar) {
        this.a = 0;
        this.o = view;
        this.X = bkVar;
        this.Y = lVar;
        view.addOnAttachStateChangeListener(new ck(0, this));
    }

    @Override // defpackage.d28
    /* renamed from: d, reason: collision with other method in class */
    public wxa mo1d() {
        d28 d28Var = (d28) this.Z;
        if (d28Var != null) {
            return d28Var.mo1d();
        }
        return (wxa) ((zb8) this.o).Y;
    }

    public dk(y45 y45Var, y7e y7eVar) {
        this.a = 1;
        this.X = y45Var;
        this.o = new zb8(y7eVar);
        this.b = true;
    }

    public dk(e94 e94Var, z7e z7eVar) {
        this.a = 2;
        this.X = e94Var;
        this.o = new zb8(z7eVar);
        this.b = true;
    }
}
