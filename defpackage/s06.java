package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.b;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.messages.media.attaches.fragments.FrgAttachVideo;

/* loaded from: classes2.dex */
public final /* synthetic */ class s06 implements uw9, of3, igb {
    public final /* synthetic */ int a;
    public final /* synthetic */ FrgAttachVideo b;

    public /* synthetic */ s06(FrgAttachVideo frgAttachVideo, int i) {
        this.a = i;
        this.b = frgAttachVideo;
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        FrgAttachVideo frgAttachVideo = this.b;
        b bVarC0 = frgAttachVideo.c0();
        int measuredHeight = 0;
        if (bVarC0 != null) {
            int iA = dh4.a(frgAttachVideo.V0());
            if (bVarC0 instanceof ActAttachesView) {
                ActAttachesView actAttachesView = (ActAttachesView) bVarC0;
                View view2 = actAttachesView.b1;
                if (view2 != null) {
                    measuredHeight = (view2.getMeasuredHeight() - actAttachesView.p1.getMeasuredHeight()) + dh4.a(actAttachesView);
                }
            } else {
                measuredHeight = iA;
            }
        }
        Rect rect = new Rect(nsfVar.b(), nsfVar.d(), nsfVar.c(), nsfVar.a() + measuredHeight);
        se9 se9Var = frgAttachVideo.Q1;
        if (se9Var != null) {
            se9Var.A(rect);
        }
        return nsfVar;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 1:
                FrgAttachVideo frgAttachVideo = this.b;
                frgAttachVideo.T1 = null;
                frgAttachVideo.k1();
                swb.P(frgAttachVideo.e0(), (File) obj, ((o2a) ((k93) frgAttachVideo.t1.b)).h());
                break;
            default:
                FrgAttachVideo frgAttachVideo2 = this.b;
                frgAttachVideo2.T1 = null;
                frgAttachVideo2.k1();
                a06.E(frgAttachVideo2.e0(), cic.T2);
                break;
        }
    }

    @Override // defpackage.igb
    public void b() {
        j8e j8eVar = this.b.T1;
        if (j8eVar != null) {
            tic.b((c97) j8eVar.o);
            Iterator it = ((List) j8eVar.b).iterator();
            while (it.hasNext()) {
                ((oy) it.next()).a();
            }
        }
    }
}
