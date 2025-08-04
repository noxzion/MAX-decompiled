package defpackage;

import ru.ok.messages.media.mediabar.ActLocalMedias;
import ru.ok.messages.media.mediabar.FrgLocalMedia;
import ru.ok.messages.media.mediabar.FrgLocalVideo;

/* loaded from: classes2.dex */
public final /* synthetic */ class od9 implements t26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vd9 b;

    public /* synthetic */ od9(vd9 vd9Var, int i) {
        this.a = i;
        this.b = vd9Var;
    }

    @Override // defpackage.t26
    public final Object apply(Object obj) {
        nl7 nl7Var = (nl7) obj;
        switch (this.a) {
            case 0:
                kpa kpaVar = this.b.y0;
                nl7Var.o = (kpaVar == null || kpaVar.o == null) ? false : true;
                break;
            case 1:
                kpa kpaVar2 = this.b.y0;
                nl7Var.n = (kpaVar2 == null || kpaVar2.Y == null) ? false : true;
                break;
            case 2:
                vd9 vd9Var = this.b;
                boolean z = vd9Var.F0;
                nl7Var.e = z;
                nl7Var.a();
                nl7Var.a = z;
                FrgLocalMedia frgLocalMediaJ0 = ((ActLocalMedias) vd9Var.c).j0();
                nl7Var.f = frgLocalMediaJ0 == null ? false : frgLocalMediaJ0 instanceof FrgLocalVideo;
                break;
            case 3:
                boolean z2 = this.b.F0;
                nl7Var.g = z2;
                nl7Var.i = z2;
                nl7Var.h = z2;
                nl7Var.e = false;
                break;
            case 4:
                vd9 vd9Var2 = this.b;
                tk7 tk7Var = vd9Var2.X;
                pwc pwcVar = vd9Var2.A0;
                int iG = pwcVar.g(tk7Var);
                nl7Var.k = iG > 0 || pwcVar.c().size() < 100;
                nl7Var.l = iG;
                break;
            default:
                kpa kpaVar3 = this.b.y0;
                nl7Var.m = (kpaVar3 == null || kpaVar3.b == null) ? false : true;
                break;
        }
        return nl7Var;
    }
}
