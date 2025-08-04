package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.upload.workers.UploadFileAttachWorker;

/* loaded from: classes2.dex */
public final class ywe extends l5e implements i26 {
    public final /* synthetic */ UploadFileAttachWorker X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ywe(UploadFileAttachWorker uploadFileAttachWorker, Continuation continuation) {
        super(2, continuation);
        this.X = uploadFileAttachWorker;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ywe) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ywe(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        long length;
        wx3.H(obj);
        try {
            length = new File(this.X.c().b).length() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        } catch (Throwable th) {
            udd.s("UploadFileAttachWorker", "fileSize fail!", th);
            length = 0;
        }
        return new Long(length);
    }
}
