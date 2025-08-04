package defpackage;

import java.io.File;
import ru.ok.messages.media.attaches.fragments.FrgAttachPhoto;

/* loaded from: classes2.dex */
public final /* synthetic */ class o06 implements of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ FrgAttachPhoto b;
    public final /* synthetic */ int c;

    public /* synthetic */ o06(FrgAttachPhoto frgAttachPhoto, int i, int i2) {
        this.a = i2;
        this.b = frgAttachPhoto;
        this.c = i;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                File file = (File) obj;
                FrgAttachPhoto frgAttachPhoto = this.b;
                frgAttachPhoto.Q1 = null;
                frgAttachPhoto.k1();
                int i = this.c;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            xie.z(frgAttachPhoto.e0(), frgAttachPhoto.G1, frgAttachPhoto.H1, frgAttachPhoto.u1.n(), ((o2a) ((k93) frgAttachPhoto.t1.b)).h());
                            break;
                        }
                    } else {
                        swb.N(frgAttachPhoto.c0(), file, ((o2a) ((k93) frgAttachPhoto.t1.b)).h());
                        break;
                    }
                } else {
                    new gqd(((o2a) ((k93) frgAttachPhoto.t1.b)).h(), ((o2a) ((k93) frgAttachPhoto.t1.b)).f(), ((o2a) ((k93) frgAttachPhoto.t1.b)).n().b).a(frgAttachPhoto, file.getAbsolutePath());
                    break;
                }
                break;
            default:
                FrgAttachPhoto frgAttachPhoto2 = this.b;
                frgAttachPhoto2.Q1 = null;
                frgAttachPhoto2.k1();
                int i2 = this.c;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            a06.E(frgAttachPhoto2.e0(), cic.t);
                            break;
                        }
                    } else {
                        a06.E(frgAttachPhoto2.e0(), cic.S2);
                        break;
                    }
                } else {
                    a06.E(frgAttachPhoto2.e0(), cic.L2);
                    break;
                }
                break;
        }
    }
}
