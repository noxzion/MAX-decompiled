package defpackage;

import ru.ok.messages.media.mediabar.ActLocalMedias;
import ru.ok.messages.media.mediabar.FrgLocalVideo;

/* loaded from: classes2.dex */
public final /* synthetic */ class wd9 implements of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xd9 b;

    public /* synthetic */ wd9(xd9 xd9Var, int i) {
        this.a = i;
        this.b = xd9Var;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        i16 i16VarS1;
        switch (this.a) {
            case 0:
                xd9 xd9Var = this.b;
                u2f u2fVar = (u2f) obj;
                ((al7) xd9Var.c).r(u2fVar, xd9Var);
                o7f o7fVarA = xd9Var.x0.a();
                o7fVarA.j = ((jj0) u2fVar).a;
                o7fVarA.n = u2fVar;
                p7f p7fVar = new p7f(o7fVarA);
                xd9Var.x0 = p7fVar;
                lf9 lf9Var = (lf9) ((ge9) xd9Var.b);
                lf9Var.d(p7fVar);
                lf9Var.b(xd9Var);
                break;
            case 1:
                Throwable th = (Throwable) obj;
                FrgLocalVideo frgLocalVideo = this.b.Z;
                if (frgLocalVideo != null) {
                    frgLocalVideo.Y(th);
                    break;
                }
                break;
            case 2:
                xd9 xd9Var2 = this.b;
                ty7 ty7Var = xd9Var2.B0;
                if (ty7Var != null) {
                    ActLocalMedias actLocalMedias = (ActLocalMedias) ty7Var;
                    if (actLocalMedias.j1.U0.isFocused() && actLocalMedias.k1.b.X) {
                    }
                }
                o7f o7fVarA2 = xd9Var2.x0.a();
                o7fVarA2.a = false;
                p7f p7fVar2 = new p7f(o7fVarA2);
                xd9Var2.x0 = p7fVar2;
                ((lf9) ((ge9) xd9Var2.b)).d(p7fVar2);
                FrgLocalVideo frgLocalVideo2 = xd9Var2.Z;
                if (frgLocalVideo2 != null && (i16VarS1 = frgLocalVideo2.s1()) != null) {
                    i16VarS1.c(false, true, false);
                    break;
                }
                break;
            default:
                xd9 xd9Var3 = this.b;
                o7f o7fVarA3 = xd9Var3.x0.a();
                al7 al7Var = (al7) xd9Var3.c;
                o7fVarA3.k = al7Var.e();
                o7fVarA3.l = al7Var.c();
                p7f p7fVar3 = new p7f(o7fVarA3);
                xd9Var3.x0 = p7fVar3;
                ((lf9) ((ge9) xd9Var3.b)).d(p7fVar3);
                break;
        }
    }
}
