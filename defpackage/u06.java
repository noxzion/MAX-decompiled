package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;
import ru.ok.messages.media.attaches.fragments.FrgAttachVideo;

/* loaded from: classes2.dex */
public final class u06 implements qf3 {
    public final /* synthetic */ Map a;
    public final /* synthetic */ FrgAttachVideo b;

    public u06(FrgAttachVideo frgAttachVideo, HashMap map) {
        this.b = frgAttachVideo;
        this.a = map;
    }

    @Override // defpackage.qf3
    public final void accept(Object obj) {
        int iIntValue;
        qjb qjbVar = (qjb) obj;
        udd.p("ru.ok.messages.media.attaches.fragments.FrgAttachVideo", "onQualitySelected %s", qjbVar);
        for (Map.Entry entry : this.a.entrySet()) {
            if (((rjb) entry.getValue()).a == qjbVar) {
                poe poeVar = (poe) entry.getKey();
                fd9 fd9Var = this.b.R1;
                if (fd9Var != null) {
                    udd.p("fd9", "selectTrackContainer %s", poeVar);
                    if (fd9Var.b2()) {
                        al7 al7Var = (al7) fd9Var.c;
                        if (al7Var.f != null) {
                            n35 n35Var = al7Var.b;
                            n35Var.getClass();
                            udd.p("n35", "selectTrackContainer: %s", poeVar);
                            n35.u();
                            kv2 kv2Var = n35Var.b;
                            kv2Var.getClass();
                            ((i03) kv2Var.X).j(poeVar.a.X, "app.video.play.quality");
                            if (poeVar == poe.c) {
                                ac4 ac4Var = (ac4) kv2Var.a;
                                bu7 bu7Var = ac4Var.c;
                                if (bu7Var != null && (iIntValue = ((Integer) kv2Var.k(bu7Var).first).intValue()) >= 0) {
                                    ob4 ob4VarB = ac4Var.b();
                                    SparseArray sparseArray = ob4VarB.M;
                                    Map map = (Map) sparseArray.get(iIntValue);
                                    if (map != null && !map.isEmpty()) {
                                        sparseArray.remove(iIntValue);
                                    }
                                    ac4Var.h(ob4VarB);
                                }
                            } else {
                                kv2Var.q(poeVar.a.X);
                            }
                        }
                        oa7 oa7Var = fd9Var.Y;
                        if (oa7Var.get() != null) {
                            ((bd) oa7Var.get()).d(poeVar.a.X, "VIDEO_QUALITY_SELECTED");
                        }
                    }
                }
            }
        }
    }
}
