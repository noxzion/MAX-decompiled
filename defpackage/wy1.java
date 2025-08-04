package defpackage;

import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class wy1 extends c0d implements tna {
    public final d10 X;
    public final long Y;
    public final String Z = wy1.class.getName();
    public final long b;
    public final String c;
    public final long o;
    public n83 w0;

    public wy1(long j, String str, long j2, d10 d10Var, long j3) {
        this.b = j;
        this.c = str;
        this.o = j2;
        this.X = d10Var;
        this.Y = j3;
    }

    @Override // defpackage.tna
    public final int e() {
        return 1;
    }

    @Override // defpackage.tna
    public final void f() {
        s().d(this.b);
        y();
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChangeChatPhoto changeChatPhoto = new Tasks.ChangeChatPhoto();
        changeChatPhoto.requestId = this.b;
        String str = this.c;
        if (str == null) {
            str = "";
        }
        changeChatPhoto.file = str;
        changeChatPhoto.chatId = this.o;
        d10 d10Var = this.X;
        if (d10Var != null) {
            Tasks.Rect rect = new Tasks.Rect();
            rect.left = d10Var.b;
            rect.top = d10Var.c;
            rect.right = d10Var.d;
            rect.bottom = d10Var.e;
            changeChatPhoto.crop = rect;
        }
        changeChatPhoto.lastModified = this.Y;
        return gr8.toByteArray(changeChatPhoto);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.b;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.g1;
    }

    @Override // defpackage.c0d
    public final void w() {
        y();
    }

    @Override // defpackage.c0d
    public final void x() {
        af8 af8Var = new af8();
        af8Var.c = this.c;
        af8Var.a = this.Y;
        af8Var.b = 4;
        fwe fweVar = new fwe(af8Var);
        y();
        this.w0 = new n83();
        d0d d0dVar = this.a;
        if (d0dVar == null) {
            d0dVar = null;
        }
        ms9 ms9VarE = ((ewe) d0dVar.u.getValue()).e(fweVar);
        mbe mbeVarQ = q();
        mbeVarQ.getClass();
        nu9 nu9VarN = ms9VarE.n(((nbe) mbeVarQ).a());
        c97 c97Var = new c97(new wwc(7, this), new lhd(8, this), z3d.i);
        nu9VarN.a(c97Var);
        n83 n83Var = this.w0;
        if (n83Var != null) {
            n83Var.a(c97Var);
        }
    }

    public final void y() {
        n83 n83Var = this.w0;
        if (n83Var != null) {
            n83Var.f();
        }
        this.w0 = null;
    }

    public final void z() {
        t52 t52VarB = b();
        long j = this.o;
        i22 i22VarB = t52VarB.B(j);
        if (i22VarB != null) {
            b().W(j, z52.b);
            ((gy9) a()).j(i22VarB.b.a);
        }
    }
}
