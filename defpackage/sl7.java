package defpackage;

import android.content.ContentResolver;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import org.webrtc.MediaStreamTrack;

/* loaded from: classes.dex */
public final class sl7 implements y4b {
    public final /* synthetic */ int a;
    public final Executor b;
    public final ContentResolver c;

    public /* synthetic */ sl7(Executor executor, ContentResolver contentResolver, int i) {
        this.a = i;
        this.b = executor;
        this.c = contentResolver;
    }

    @Override // defpackage.y4b
    public final void a(ah0 ah0Var, z4b z4bVar) {
        switch (this.a) {
            case 0:
                ji0 ji0Var = (ji0) z4bVar;
                c5b c5bVar = ji0Var.c;
                ji0Var.h("local", "thumbnail_bitmap");
                rl7 rl7Var = new rl7(this, ah0Var, c5bVar, z4bVar, c5bVar, z4bVar, ji0Var.a, new CancellationSignal());
                ji0Var.a(new fk7(rl7Var, 2));
                this.b.execute(rl7Var);
                break;
            default:
                ji0 ji0Var2 = (ji0) z4bVar;
                c5b c5bVar2 = ji0Var2.c;
                ji0Var2.h("local", MediaStreamTrack.VIDEO_TRACK_KIND);
                ik7 ik7Var = new ik7(this, ah0Var, c5bVar2, z4bVar, c5bVar2, z4bVar, ji0Var2.a);
                ji0Var2.a(new fk7(ik7Var, 3));
                this.b.execute(ik7Var);
                break;
        }
    }
}
