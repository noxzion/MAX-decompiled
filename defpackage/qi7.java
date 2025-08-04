package defpackage;

import androidx.work.WorkRequest;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import ru.ok.tamtam.android.emoji.font.LoadEmojiFontWorker;

/* loaded from: classes2.dex */
public final class qi7 {
    public static void a(mtf mtfVar, boolean z) {
        udd.q(LoadEmojiFontWorker.TAG, "start");
        bfa bfaVar = (bfa) ((bfa) ((bfa) ((bfa) new bfa(LoadEmojiFontWorker.class).setBackoffCriteria(he0.a, WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS)).setConstraints(new if3(z ? 2 : 3, false, false, false, false, -1L, -1L, o23.w0(new LinkedHashSet())))).setExpedited(vga.a)).addTag(LoadEmojiFontWorker.TAG);
        wia[] wiaVarArr = {new wia(LoadEmojiFontWorker.WAITING_FOR_WIFI, Boolean.valueOf(z))};
        x3a x3aVar = new x3a(9);
        wia wiaVar = wiaVarArr[0];
        x3aVar.H(wiaVar.b, (String) wiaVar.a);
        cfa cfaVar = (cfa) ((bfa) bfaVar.setInputData(x3aVar.k())).build();
        udd.q(LoadEmojiFontWorker.TAG, "work " + cfaVar.getId());
        mtfVar.b(LoadEmojiFontWorker.TAG, a35.b, cfaVar, false).m();
    }
}
