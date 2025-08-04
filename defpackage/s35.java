package defpackage;

import androidx.media3.common.PlaybackException;
import androidx.media3.transformer.ExportException;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public final class s35 implements hya {
    public final zs a;
    public final /* synthetic */ ci9 b;

    public s35(ci9 ci9Var, zs zsVar) {
        this.b = ci9Var;
        this.a = zsVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    @Override // defpackage.hya
    public final void X(spe speVar) {
        zs zsVar = this.a;
        try {
            ?? B = speVar.b(1);
            int i = B;
            if (speVar.b(2)) {
                i = B + 1;
            }
            if (i <= 0) {
                zsVar.d(ExportException.a(new IllegalStateException("The asset loader has no track to output."), MultiFileUploader.MSG_TRY_UPLOAD_NEXT));
            } else {
                zsVar.b(i);
                ((n45) this.b.c).play();
            }
        } catch (RuntimeException e) {
            zsVar.d(ExportException.a(e, 1000));
        }
    }

    @Override // defpackage.hya
    public final void f0(vje vjeVar, int i) {
        zs zsVar = this.a;
        ci9 ci9Var = this.b;
        try {
            if (ci9Var.b != 1) {
                return;
            }
            tje tjeVar = new tje();
            vjeVar.o(0, tjeVar);
            if (tjeVar.k) {
                return;
            }
            long j = tjeVar.m;
            ci9Var.b = (j <= 0 || j == -9223372036854775807L) ? 3 : 2;
            zsVar.f(j);
        } catch (RuntimeException e) {
            zsVar.d(ExportException.a(e, 1000));
        }
    }

    @Override // defpackage.hya
    public final void x0(PlaybackException playbackException) {
        Object obj = ExportException.b.get(playbackException.b());
        this.a.d(ExportException.a(playbackException, ((Integer) (obj != null ? obj : 1000)).intValue()));
    }
}
