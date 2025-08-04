package defpackage;

import android.view.View;
import java.util.List;
import ru.ok.messages.media.mediabar.ActLocalMedias;
import ru.ok.messages.media.mediabar.FrgLocalGif;
import ru.ok.messages.media.mediabar.FrgLocalMedia;
import ru.ok.messages.media.mediabar.FrgLocalPhoto;
import ru.ok.messages.media.mediabar.FrgLocalVideo;

/* loaded from: classes2.dex */
public final class d6 extends qbf {
    public final /* synthetic */ int a;
    public final /* synthetic */ ActLocalMedias b;

    public /* synthetic */ d6(ActLocalMedias actLocalMedias, int i) {
        this.a = i;
        this.b = actLocalMedias;
    }

    private final void d(int i) {
    }

    private final void e(int i, float f, int i2) {
    }

    @Override // defpackage.qbf
    public void a(int i) {
        int i2 = this.a;
    }

    @Override // defpackage.qbf
    public void b(int i, float f, int i2) {
        int i3 = this.a;
    }

    @Override // defpackage.qbf
    public final void c(int i) {
        boolean zB = false;
        ActLocalMedias actLocalMedias = this.b;
        switch (this.a) {
            case 0:
                if (actLocalMedias.d1 != null) {
                    tk7 tk7Var = (tk7) actLocalMedias.Z0.get(actLocalMedias.a1);
                    if (tk7Var != null) {
                        FrgLocalMedia frgLocalMediaF = actLocalMedias.d1.F(tk7Var.b);
                        if (frgLocalMediaF instanceof FrgLocalVideo) {
                            FrgLocalVideo frgLocalVideo = (FrgLocalVideo) frgLocalMediaF;
                            View view = (View) frgLocalVideo.N1.c;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                            frgLocalVideo.x1();
                        }
                    }
                    tk7 tk7Var2 = (tk7) actLocalMedias.Z0.get(i);
                    if (tk7Var2 != null) {
                        FrgLocalMedia frgLocalMediaF2 = actLocalMedias.d1.F(tk7Var2.b);
                        if (frgLocalMediaF2 instanceof FrgLocalVideo) {
                            ((FrgLocalVideo) frgLocalMediaF2).w1();
                        }
                    }
                }
                actLocalMedias.a1 = i;
                actLocalMedias.t0(i);
                String str = null;
                if (actLocalMedias.Z0.size() - i < 6) {
                    wk7 wk7VarL0 = actLocalMedias.l0();
                    String str2 = actLocalMedias.b1;
                    if (str2 == null) {
                        wk7VarL0.getClass();
                    } else {
                        o46 o46Var = (o46) wk7VarL0.g.get(str2);
                        if (o46Var != null) {
                            zB = ((bv6) wk7VarL0.c).b(o46Var);
                        }
                    }
                    if (zB) {
                        wk7 wk7VarL02 = actLocalMedias.l0();
                        xs7.E(wk7VarL02.e, ((n3a) wk7VarL02.d).a().plus(wk7VarL02.b), null, new vk7(wk7VarL02, actLocalMedias.b1, null), 2);
                    }
                }
                FrgLocalMedia frgLocalMediaJ0 = actLocalMedias.j0();
                if (frgLocalMediaJ0 != null) {
                    if (frgLocalMediaJ0 instanceof FrgLocalPhoto) {
                        str = "LOCAL_PHOTO";
                    } else if (frgLocalMediaJ0 instanceof FrgLocalVideo) {
                        str = "LOCAL_VIDEO";
                    } else if (frgLocalMediaJ0 instanceof FrgLocalGif) {
                        str = "LOCAL_GIF";
                    }
                    if (!r1g.p(str)) {
                        udd.q("ru.ok.messages.media.mediabar.ActLocalMedias", "sendFragmentStats: " + str);
                        ((o2a) ((k93) actLocalMedias.O0.b)).b().f(str);
                    }
                }
                actLocalMedias.m1.a2((tk7) actLocalMedias.Z0.get(actLocalMedias.a1));
                break;
            default:
                int i2 = ActLocalMedias.w1;
                List listC = actLocalMedias.l0().f.c();
                int iG = actLocalMedias.l0().f.g((tk7) actLocalMedias.Z0.get(i)) - 1;
                if (iG == -1) {
                    for (int i3 = 0; i3 < listC.size(); i3++) {
                        ((rwc) listC.get(i3)).e = false;
                    }
                    actLocalMedias.s0();
                    break;
                } else {
                    int i4 = 0;
                    while (i4 < listC.size()) {
                        ((rwc) listC.get(i4)).e = iG == i4;
                        i4++;
                    }
                    actLocalMedias.s0();
                    actLocalMedias.j1.x(i);
                    break;
                }
        }
    }
}
