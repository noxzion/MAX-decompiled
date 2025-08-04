package defpackage;

import androidx.fragment.app.b;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.messages.media.attaches.fragments.FrgAttachPhoto;

/* loaded from: classes2.dex */
public final /* synthetic */ class p06 implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ FrgAttachPhoto b;

    public /* synthetic */ p06(FrgAttachPhoto frgAttachPhoto, int i) {
        this.a = i;
        this.b = frgAttachPhoto;
    }

    @Override // defpackage.j6
    public final void run() {
        switch (this.a) {
            case 0:
                FrgAttachPhoto frgAttachPhoto = this.b;
                frgAttachPhoto.N1.r(frgAttachPhoto.H1, frgAttachPhoto.G1);
                b bVarC0 = frgAttachPhoto.c0();
                if (bVarC0 instanceof im) {
                    bVarC0.invalidateOptionsMenu();
                    break;
                }
                break;
            default:
                v06 v06VarS1 = this.b.s1();
                if (v06VarS1 != null) {
                    ((ActAttachesView) v06VarS1).e();
                    break;
                }
                break;
        }
    }
}
