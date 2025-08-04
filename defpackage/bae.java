package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CountDownLatch;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.upload.workers.UploadFileAttachWorker;

/* loaded from: classes2.dex */
public final class bae implements of3, hx9 {
    public final /* synthetic */ int a;
    public Object b;

    public void a(EventItemsMap eventItemsMap) {
        int i = cne.$EnumSwitchMapping$0[((ane) ((s16) this.b).invoke()).ordinal()];
        eventItemsMap.set("call_topology", i != 1 ? i != 2 ? "?" : "D" : "S");
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 2:
                ((UploadFileAttachWorker) this.b).g((bt8) obj);
                break;
            default:
                udd.q("mtf", "initialized!");
                ((mtf) this.b).h = true;
                ((mtf) this.b).i((ftf) obj);
                ftf ftfVarH = ((mtf) this.b).h();
                vqc vqcVar = (vqc) ((mtf) this.b).c;
                vqcVar.getClass();
                int iO = (int) vqcVar.o(PmsKey.f128wmbacklogworkerbackoffdelaysec, 10);
                gp0.G(ftfVarH, Integer.valueOf(iO >= 1 ? iO : 1), null);
                break;
        }
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        ((CountDownLatch) this.b).countDown();
    }

    public /* synthetic */ bae(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
