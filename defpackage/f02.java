package defpackage;

import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class f02 extends c0d implements tna {
    public final d10 X;
    public final long Y;
    public final String Z;
    public final long b;
    public final String c;
    public final long o;
    public c97 w0;

    public f02(long j, String str, long j2, d10 d10Var, long j3) {
        this.b = j;
        this.c = str;
        this.o = j2;
        this.X = d10Var;
        this.Y = j3;
        this.Z = f02.class.getName();
    }

    @Override // defpackage.tna
    public final int e() {
        return 1;
    }

    @Override // defpackage.tna
    public final void f() {
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChangeProfileOrChatPhoto changeProfileOrChatPhoto = new Tasks.ChangeProfileOrChatPhoto();
        changeProfileOrChatPhoto.requestId = this.b;
        String str = this.c;
        if (str == null) {
            str = "";
        }
        changeProfileOrChatPhoto.file = str;
        changeProfileOrChatPhoto.chatId = this.o;
        d10 d10Var = this.X;
        if (d10Var != null) {
            Tasks.Rect rect = new Tasks.Rect();
            rect.left = d10Var.b;
            rect.top = d10Var.c;
            rect.right = d10Var.d;
            rect.bottom = d10Var.e;
            changeProfileOrChatPhoto.crop = rect;
        }
        changeProfileOrChatPhoto.lastModified = this.Y;
        return gr8.toByteArray(changeProfileOrChatPhoto);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.b;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.T0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1;
    }

    @Override // defpackage.c0d
    public final void w() {
        c97 c97Var = this.w0;
        if (c97Var != null) {
            bj4.a(c97Var);
        }
        this.w0 = null;
    }

    @Override // defpackage.c0d
    public final void x() {
        af8 af8Var = new af8();
        af8Var.c = this.c;
        af8Var.a = this.Y;
        af8Var.b = 4;
        fwe fweVar = new fwe(af8Var);
        c97 c97Var = this.w0;
        if (c97Var != null) {
            bj4.a(c97Var);
        }
        d0d d0dVar = this.a;
        if (d0dVar == null) {
            d0dVar = null;
        }
        ms9 ms9VarE = ((ewe) d0dVar.u.getValue()).e(fweVar);
        mbe mbeVarQ = q();
        mbeVarQ.getClass();
        nu9 nu9VarN = ms9VarE.n(((nbe) mbeVarQ).a());
        c97 c97Var2 = new c97(new c9(6, this), new u5g(8, this), z3d.i);
        nu9VarN.a(c97Var2);
        this.w0 = c97Var2;
    }

    public /* synthetic */ f02(long j, String str, long j2, d10 d10Var) {
        this(j, str, j2, d10Var, lp.x(str));
    }
}
