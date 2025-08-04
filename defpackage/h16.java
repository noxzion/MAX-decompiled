package defpackage;

import java.util.Collections;
import ru.ok.messages.views.fragments.FrgProfilePhoto;

/* loaded from: classes2.dex */
public final /* synthetic */ class h16 implements of3, dwf {
    public final /* synthetic */ FrgProfilePhoto a;

    @Override // defpackage.of3
    public void accept(Object obj) {
        FrgProfilePhoto frgProfilePhoto = this.a;
        frgProfilePhoto.getClass();
        vo8 vo8Var = ((xm8) obj).a;
        frgProfilePhoto.J1 = vo8Var;
        String str = vo8Var.f().f;
        frgProfilePhoto.J1.f().getClass();
        frgProfilePhoto.I1 = new i6(Collections.singletonList(str), frgProfilePhoto.I1.c);
        frgProfilePhoto.L1 = true;
        frgProfilePhoto.t1();
    }

    @Override // defpackage.dwf
    public void e(Throwable th) {
        FrgProfilePhoto frgProfilePhoto = this.a;
        frgProfilePhoto.G1.setVisibility(4);
        frgProfilePhoto.H1.setVisibility(0);
        frgProfilePhoto.H1.setZoomEnabled(false);
        a06.H(1, frgProfilePhoto.c0(), frgProfilePhoto.i0(cic.F));
    }
}
