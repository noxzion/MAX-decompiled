package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
import ru.ok.messages.media.mediabar.ActLocalMedias;
import ru.ok.messages.media.mediabar.FrgLocalMedia;
import ru.ok.messages.media.mediabar.FrgLocalVideo;
import ru.ok.messages.media.mediabar.MediaBarPreviewLayout;

/* loaded from: classes2.dex */
public final /* synthetic */ class z5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ActLocalMedias b;

    public /* synthetic */ z5(ActLocalMedias actLocalMedias, int i) {
        this.a = i;
        this.b = actLocalMedias;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tk7 tk7Var;
        FrgLocalVideo frgLocalVideo;
        xd9 xd9Var;
        ActLocalMedias actLocalMedias = this.b;
        switch (this.a) {
            case 0:
                if (actLocalMedias.o1 != null) {
                    ((o2a) ((k93) actLocalMedias.O0.b)).k().k(actLocalMedias.o1);
                }
                if (actLocalMedias.p1 != null) {
                    ((o2a) ((k93) actLocalMedias.O0.b)).k().k(actLocalMedias.p1);
                }
                if (actLocalMedias.d1 != null) {
                    ArrayList arrayList = actLocalMedias.Z0;
                    if (arrayList.size() != 0 && (tk7Var = (tk7) arrayList.get(actLocalMedias.a1)) != null) {
                        FrgLocalMedia frgLocalMediaF = actLocalMedias.d1.F(tk7Var.b);
                        if ((frgLocalMediaF instanceof FrgLocalVideo) && (xd9Var = (frgLocalVideo = (FrgLocalVideo) frgLocalMediaF).O1) != null) {
                            al7 al7Var = (al7) frgLocalVideo.M1;
                            al7Var.g = xd9Var;
                            if (al7Var.f != null) {
                                int i = al7Var.i();
                                int iG = al7Var.g();
                                int iH = al7Var.h();
                                p98 p98Var = al7Var.e;
                                if (p98Var != null) {
                                    p98Var.P(i, iG, iH);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                actLocalMedias.startPostponedEnterTransition();
                break;
            case 2:
                int i2 = ActLocalMedias.w1;
                actLocalMedias.u0(false);
                break;
            case 3:
                int i3 = ActLocalMedias.w1;
                actLocalMedias.getWindow().getDecorView().invalidate();
                break;
            case 4:
                int i4 = ActLocalMedias.w1;
                actLocalMedias.b0(actLocalMedias);
                break;
            case 5:
                MediaBarPreviewLayout mediaBarPreviewLayout = actLocalMedias.j1;
                WeakHashMap weakHashMap = eaf.a;
                r9f.c(mediaBarPreviewLayout);
                break;
            default:
                View view = actLocalMedias.i1;
                WeakHashMap weakHashMap2 = eaf.a;
                r9f.c(view);
                break;
        }
    }
}
