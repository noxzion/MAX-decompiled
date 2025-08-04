package defpackage;

import androidx.fragment.app.a;
import ru.ok.messages.contacts.profile.ActContactAvatars;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.messages.media.attaches.fragments.FrgAttachPhoto;
import ru.ok.messages.media.attaches.fragments.FrgAttachUnknown;
import ru.ok.messages.media.attaches.fragments.FrgAttachVideo;
import ru.ok.messages.media.attaches.fragments.FrgAttachView;

/* loaded from: classes2.dex */
public final class j5 implements kbf {
    public final /* synthetic */ int a;
    public final /* synthetic */ s5 b;

    public /* synthetic */ j5(s5 s5Var, int i) {
        this.a = i;
        this.b = s5Var;
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    private final void c(int i, float f) {
    }

    private final void d(int i, float f) {
    }

    @Override // defpackage.kbf
    public final void k(int i) {
        int i2 = this.a;
    }

    @Override // defpackage.kbf
    public final void m(int i) {
        switch (this.a) {
            case 0:
                ActAttachesView actAttachesView = (ActAttachesView) this.b;
                v10 v10Var = actAttachesView.a1;
                if (v10Var != null) {
                    if (v10Var.j.indexOf(actAttachesView.k1) != i) {
                        FrgAttachView frgAttachViewK = actAttachesView.a1.k(actAttachesView.k1);
                        if (frgAttachViewK instanceof FrgAttachVideo) {
                            ((FrgAttachVideo) frgAttachViewK).H1();
                        }
                        v10 v10Var2 = actAttachesView.a1;
                        a aVar = (a) v10Var2.g.get(v10Var2.h(i));
                        if (aVar instanceof FrgAttachVideo) {
                            ((FrgAttachVideo) aVar).G1();
                        }
                        yia yiaVarL = actAttachesView.a1.l(i);
                        if (yiaVarL != null) {
                            actAttachesView.k1 = ((o10) yiaVarL.a).q;
                            actAttachesView.i1 = false;
                            actAttachesView.q0();
                            actAttachesView.r0();
                            FrgAttachView frgAttachViewK2 = actAttachesView.a1.k(actAttachesView.k1);
                            String str = frgAttachViewK2 instanceof FrgAttachPhoto ? "ATTACH_PHOTO" : frgAttachViewK2 instanceof FrgAttachVideo ? "ATTACH_VIDEO" : frgAttachViewK2 instanceof FrgAttachUnknown ? "ATTACH_UNKNOWN" : null;
                            if (!r1g.p(str)) {
                                udd.q("ru.ok.messages.media.attaches.ActAttachesView", "sendFragmentStats: " + str);
                                ((o2a) vl.b()).b().f(str);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                ((ActContactAvatars) this.b).m(i);
                break;
        }
    }

    @Override // defpackage.kbf
    public final void q(int i, float f) {
        int i2 = this.a;
    }
}
