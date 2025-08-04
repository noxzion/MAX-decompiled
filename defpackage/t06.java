package defpackage;

import androidx.fragment.app.b;
import androidx.viewpager.widget.ViewPager;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.messages.media.attaches.fragments.FrgAttachVideo;

/* loaded from: classes2.dex */
public final /* synthetic */ class t06 implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ FrgAttachVideo b;

    public /* synthetic */ t06(FrgAttachVideo frgAttachVideo, int i) {
        this.a = i;
        this.b = frgAttachVideo;
    }

    @Override // defpackage.j6
    public final void run() {
        ViewPager viewPager;
        yia yiaVarL;
        o10 o10Var;
        switch (this.a) {
            case 0:
                FrgAttachVideo frgAttachVideo = this.b;
                if (frgAttachVideo.s1) {
                    frgAttachVideo.M1();
                    b bVarC0 = frgAttachVideo.c0();
                    if (bVarC0 instanceof im) {
                        bVarC0.invalidateOptionsMenu();
                    }
                    v06 v06VarS1 = frgAttachVideo.s1();
                    if (v06VarS1 != null) {
                        String str = frgAttachVideo.H1.q;
                        ActAttachesView actAttachesView = (ActAttachesView) v06VarS1;
                        v10 v10Var = actAttachesView.a1;
                        boolean zC = false;
                        if (v10Var != null && (viewPager = actAttachesView.j1) != null && (yiaVarL = v10Var.l(viewPager.getCurrentItem())) != null && (o10Var = (o10) yiaVarL.a) != null) {
                            zC = r1g.c(o10Var.q, str);
                        }
                        if (zC && frgAttachVideo.R1 == null) {
                            frgAttachVideo.G1();
                            break;
                        }
                    }
                    frgAttachVideo.K1();
                    break;
                }
                break;
            case 1:
                v06 v06VarS12 = this.b.s1();
                if (v06VarS12 != null) {
                    ((ActAttachesView) v06VarS12).e();
                    break;
                }
                break;
            default:
                FrgAttachVideo frgAttachVideo2 = this.b;
                if (frgAttachVideo2.H1.d.a != 0) {
                    frgAttachVideo2.K1();
                    break;
                } else {
                    to8 to8VarN = frgAttachVideo2.u1.n();
                    xm8 xm8Var = frgAttachVideo2.G1;
                    String str2 = frgAttachVideo2.H1.q;
                    zs8 zs8Var = (zs8) frgAttachVideo2.u1.getAccessor().c(zs8.class);
                    to8VarN.getClass();
                    tic.a(new oo8(to8VarN, xm8Var, str2, zs8Var), to8VarN.h, null, new be8(13), null);
                    break;
                }
        }
    }
}
